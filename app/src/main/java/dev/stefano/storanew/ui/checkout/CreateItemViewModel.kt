package dev.stefano.storanew.ui.checkout

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch
import javax.inject.Inject
import dev.stefano.storanew.domain.model.Item
import dev.stefano.storanew.domain.repository.ItemRepository

@HiltViewModel
class CreateItemViewModel @Inject constructor(
    private val itemRepository: ItemRepository
) : ViewModel() {

    private val _saveSuccessEvent = MutableSharedFlow<Unit>()
    val saveSuccessEvent: SharedFlow<Unit> = _saveSuccessEvent.asSharedFlow()

    fun getItem(id: Long, onResult: (Item?) -> Unit) {
        viewModelScope.launch {
            onResult(itemRepository.getItemById(id))
        }
    }

    fun saveItem(
        id: Long = 0L,
        name: String,
        description: String,
        priceText: String,
        unit: String,
        stockText: String
    ) {
        viewModelScope.launch {
            val price = priceText.toLongOrNull() ?: 0L
            val stock = stockText.toIntOrNull() ?: 0
            val newItem = Item(
                id = id,
                name = name,
                description = description,
                price = price,
                unit = unit,
                stock = stock
            )
            itemRepository.insertItem(newItem)
            _saveSuccessEvent.emit(Unit)
        }
    }
}
