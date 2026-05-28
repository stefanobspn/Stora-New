package dev.stefano.storanew.ui.printer

import android.annotation.SuppressLint
import android.bluetooth.BluetoothDevice
import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject
import dev.stefano.storanew.core.printer.BluetoothPrinterManager
import dev.stefano.storanew.domain.model.Transaction
import dev.stefano.storanew.domain.repository.TransactionRepository

@SuppressLint("MissingPermission")
@HiltViewModel
class PrinterViewModel @Inject constructor(
    private val printerManager: BluetoothPrinterManager,
    private val transactionRepository: TransactionRepository
) : ViewModel() {

    private val _pairedDevices = MutableStateFlow<List<BluetoothDevice>>(emptyList())
    private val _discoveredDevices = MutableStateFlow<List<BluetoothDevice>>(emptyList())

    val devices: StateFlow<List<BluetoothDevice>> = combine(_pairedDevices, _discoveredDevices) { paired, discovered ->
        (paired + discovered).distinctBy { it.address }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    private val _isConnected = MutableStateFlow(false)
    val isConnected: StateFlow<Boolean> = _isConnected.asStateFlow()

    private val _isScanning = MutableStateFlow(false)
    val isScanning: StateFlow<Boolean> = _isScanning.asStateFlow()

    private val _isConnecting = MutableStateFlow(false)
    val isConnecting: StateFlow<Boolean> = _isConnecting.asStateFlow()

    private val _isPrinting = MutableStateFlow(false)
    val isPrinting: StateFlow<Boolean> = _isPrinting.asStateFlow()

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage.asStateFlow()

    val latestTransaction: StateFlow<Transaction?> = transactionRepository.getAllTransactions()
        .map { it.firstOrNull() }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = null
        )

    init {
        loadPairedDevices()
    }

    fun loadPairedDevices() {
        if (printerManager.isBluetoothSupported() && printerManager.isBluetoothEnabled()) {
            _pairedDevices.value = printerManager.getPairedDevices()
        }
    }

    fun startDiscovery(context: Context) {
        if (!printerManager.isBluetoothSupported()) {
            _errorMessage.value = "Bluetooth is not supported on this device."
            return
        }
        if (!printerManager.isBluetoothEnabled()) {
            _errorMessage.value = "Please turn on Bluetooth in settings."
            return
        }

        _isScanning.value = true
        _discoveredDevices.value = emptyList()
        _errorMessage.value = null

        try {
            printerManager.startDiscovery(
                context = context,
                onDeviceFound = { device ->
                    val currentList = _discoveredDevices.value
                    if (!currentList.contains(device)) {
                        _discoveredDevices.value = currentList + device
                    }
                },
                onFinished = {
                    _isScanning.value = false
                }
            )
        } catch (e: SecurityException) {
            _isScanning.value = false
            _errorMessage.value = "Scanning requires Bluetooth Scan permission. Please grant it in app settings."
            e.printStackTrace()
        }
    }

    fun connectToPrinter(address: String, onSuccess: () -> Unit) {
        viewModelScope.launch {
            _isConnecting.value = true
            _errorMessage.value = null
            val success = printerManager.connect(address)
            _isConnecting.value = false
            _isConnected.value = success
            if (success) {
                onSuccess()
            } else {
                _errorMessage.value = "Failed to connect. Ensure printer is on."
            }
        }
    }

    fun printLatestReceipt(customContent: String? = null, onSuccess: () -> Unit) {
        viewModelScope.launch {
            _isPrinting.value = true
            _errorMessage.value = null
            val contentToPrint = customContent ?: generateReceiptText()
            val success = printerManager.printReceipt(contentToPrint)
            _isPrinting.value = false
            if (success) {
                onSuccess()
            } else {
                _errorMessage.value = "Printing failed. Check connection."
            }
        }
    }

    fun generateReceiptText(): String {
        val tx = latestTransaction.value
        val amount = tx?.amountFormatted ?: "Rp0,00"
        val desc = tx?.description ?: "Custom amount"
        val time = tx?.timeFormatted ?: "17:10 PM"

        return """
================================
         STEFANO STORE          
================================
Time: $time
Cashier: Stefano
--------------------------------
$desc
--------------------------------
TOTAL            $amount
CASH             $amount
CHANGE           Rp0,00
================================
       THANK YOU FOR SHOPPING   
================================
""".trimIndent()
    }

    fun stopDiscovery(context: Context) {
        try {
            printerManager.stopDiscovery(context)
        } catch (e: SecurityException) {
            e.printStackTrace()
        }
        _isScanning.value = false
    }

    override fun onCleared() {
        super.onCleared()
        printerManager.disconnect()
    }
}