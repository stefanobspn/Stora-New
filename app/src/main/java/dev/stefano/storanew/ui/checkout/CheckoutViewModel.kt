package dev.stefano.storanew.ui.checkout

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject
import dev.stefano.storanew.domain.model.CartItem
import dev.stefano.storanew.domain.model.Item
import dev.stefano.storanew.domain.model.Transaction
import dev.stefano.storanew.domain.repository.ItemRepository
import dev.stefano.storanew.domain.repository.TransactionRepository
import dev.stefano.storanew.core.util.formatRupiah
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@HiltViewModel
class CheckoutViewModel @Inject constructor(
    private val itemRepository: ItemRepository,
    private val transactionRepository: TransactionRepository
) : ViewModel() {

    val libraryItems: StateFlow<List<Item>> = itemRepository.getAllItems()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    private val _cartItems = MutableStateFlow<List<CartItem>>(emptyList())
    val cartItems: StateFlow<List<CartItem>> = _cartItems.asStateFlow()

    private val _transactionNote = MutableStateFlow("")
    val transactionNote: StateFlow<String> = _transactionNote.asStateFlow()

    fun setTransactionNote(note: String) {
        _transactionNote.value = note
    }

    fun addCustomAmount(amountText: String) {
        val parsed = amountText.toLongOrNull() ?: 0L
        if (parsed > 0L) {
            val existingIndex = _cartItems.value.indexOfFirst { it.name == "Custom amount" && it.priceInCents == parsed }
            if (existingIndex != -1) {
                _cartItems.value = _cartItems.value.mapIndexed { idx, item ->
                    if (idx == existingIndex) item.copy(quantity = item.quantity + 1) else item
                }
            } else {
                _cartItems.value = _cartItems.value + CartItem(
                    name = "Custom amount",
                    priceInCents = parsed,
                    quantity = 1
                )
            }
        }
    }

    fun addProductToCart(item: Item) {
        val priceInCents = item.price * 100L
        val existingIndex = _cartItems.value.indexOfFirst { it.name == item.name && it.priceInCents == priceInCents }
        if (existingIndex != -1) {
            _cartItems.value = _cartItems.value.mapIndexed { idx, cartItem ->
                if (idx == existingIndex) cartItem.copy(quantity = cartItem.quantity + 1) else cartItem
            }
        } else {
            _cartItems.value = _cartItems.value + CartItem(
                name = item.name,
                priceInCents = priceInCents,
                quantity = 1
            )
        }
    }

    fun saveTransaction(totalAmountFormatted: String) {
        viewModelScope.launch {
            val sb = StringBuilder()
            if (_cartItems.value.isEmpty()) {
                sb.append("1x Custom amount @ $totalAmountFormatted = $totalAmountFormatted")
            } else {
                _cartItems.value.forEachIndexed { index, item ->
                    val unitPrice = formatRupiah(item.priceInCents)
                    val lineTotal = formatRupiah(item.priceInCents * item.quantity)
                    sb.append("${item.quantity}x ${item.name} @ $unitPrice = $lineTotal")
                    if (index < _cartItems.value.size - 1) {
                        sb.append("\n")
                    }
                }
            }
            val note = _transactionNote.value
            if (note.isNotBlank()) {
                sb.append("\nNote: $note")
            }
            val description = sb.toString()
            val currentTime = SimpleDateFormat("h:mm a", Locale.US).format(Date())
            val newTx = Transaction(
                amountFormatted = totalAmountFormatted,
                description = description,
                timeFormatted = currentTime,
                timestamp = System.currentTimeMillis()
            )
            transactionRepository.insertTransaction(newTx)
            _transactionNote.value = ""
        }
    }

    fun clearCart() {
        _cartItems.value = emptyList()
        _transactionNote.value = ""
    }
}
