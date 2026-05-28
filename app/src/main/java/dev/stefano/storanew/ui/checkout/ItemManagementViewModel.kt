package dev.stefano.storanew.ui.checkout

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject
import dev.stefano.storanew.domain.model.Item
import dev.stefano.storanew.domain.repository.ItemRepository

@HiltViewModel
class ItemManagementViewModel @Inject constructor(
    private val itemRepository: ItemRepository
) : ViewModel() {

    val items: StateFlow<List<Item>> = itemRepository.getAllItems()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun deleteItem(item: Item) {
        viewModelScope.launch {
            itemRepository.deleteItem(item)
        }
    }
}
