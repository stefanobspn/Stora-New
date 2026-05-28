package dev.stefano.storanew.ui.checkout

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject
import dev.stefano.storanew.domain.model.CartItem
import dev.stefano.storanew.domain.model.Item
import dev.stefano.storanew.domain.repository.ItemRepository

@HiltViewModel
class CheckoutViewModel @Inject constructor(
    private val itemRepository: ItemRepository
) : ViewModel() {

    val libraryItems: StateFlow<List<Item>> = itemRepository.getAllItems()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    private val _cartItems = MutableStateFlow<List<CartItem>>(emptyList())
    val cartItems: StateFlow<List<CartItem>> = _cartItems.asStateFlow()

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

    fun clearCart() {
        _cartItems.value = emptyList()
    }
}
