package dev.stefano.storanew.core.printer

import android.annotation.SuppressLint
import android.bluetooth.BluetoothAdapter
import android.bluetooth.BluetoothDevice
import android.bluetooth.BluetoothSocket
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.IOException
import java.io.OutputStream
import java.util.UUID

@SuppressLint("MissingPermission")
class BluetoothPrinterManager(private val context: Context) {

    private val bluetoothAdapter: BluetoothAdapter? = BluetoothAdapter.getDefaultAdapter()
    private var socket: BluetoothSocket? = null
    private var outputStream: OutputStream? = null
    private var discoveryReceiver: BroadcastReceiver? = null

    companion object {
        private val SPP_UUID = UUID.fromString("00001101-0000-1000-8000-00805F9B34FB")
    }

    fun isBluetoothSupported(): Boolean = bluetoothAdapter != null

    fun isBluetoothEnabled(): Boolean = bluetoothAdapter?.isEnabled ?: false

    fun getPairedDevices(): List<BluetoothDevice> {
        if (bluetoothAdapter == null || !bluetoothAdapter.isEnabled) return emptyList()
        return bluetoothAdapter.bondedDevices.toList()
    }

    fun startDiscovery(
        context: Context,
        onDeviceFound: (BluetoothDevice) -> Unit,
        onFinished: () -> Unit
    ) {
        if (bluetoothAdapter == null || !bluetoothAdapter.isEnabled) {
            onFinished()
            return
        }
        
        stopDiscovery(context)
        
        discoveryReceiver = object : BroadcastReceiver() {
            override fun onReceive(c: Context?, intent: Intent?) {
                val action = intent?.action
                if (BluetoothDevice.ACTION_FOUND == action) {
                    val device: BluetoothDevice? = intent.getParcelableExtra(BluetoothDevice.EXTRA_DEVICE)
                    if (device != null) {
                        onDeviceFound(device)
                    }
                } else if (BluetoothAdapter.ACTION_DISCOVERY_FINISHED == action) {
                    onFinished()
                    stopDiscovery(context)
                }
            }
        }
        
        val filter = IntentFilter().apply {
            addAction(BluetoothDevice.ACTION_FOUND)
            addAction(BluetoothAdapter.ACTION_DISCOVERY_FINISHED)
        }
        context.registerReceiver(discoveryReceiver, filter)
        bluetoothAdapter.startDiscovery()
    }

    fun stopDiscovery(context: Context) {
        if (bluetoothAdapter?.isDiscovering == true) {
            bluetoothAdapter.cancelDiscovery()
        }
        discoveryReceiver?.let {
            try {
                context.unregisterReceiver(it)
            } catch (e: IllegalArgumentException) {
                // Already unregistered
            }
            discoveryReceiver = null
        }
    }

    suspend fun connect(address: String): Boolean = withContext(Dispatchers.IO) {
        if (bluetoothAdapter == null) return@withContext false
        try {
            disconnect()
            val device = bluetoothAdapter.getRemoteDevice(address)
            socket = device.createRfcommSocketToServiceRecord(SPP_UUID)
            socket?.connect()
            outputStream = socket?.outputStream
            true
        } catch (e: IOException) {
            e.printStackTrace()
            disconnect()
            false
        }
    }

    suspend fun printReceipt(content: String): Boolean = withContext(Dispatchers.IO) {
        val out = outputStream ?: return@withContext false
        try {
            val init = byteArrayOf(0x1B, 0x40) 
            val center = byteArrayOf(0x1B, 0x61, 0x01) 
            val left = byteArrayOf(0x1B, 0x61, 0x00) 
            val feed = byteArrayOf(0x1B, 0x64, 0x04) 

            out.write(init)
            
            val lines = content.split("\n")
            for (line in lines) {
                if (line.trim().startsWith("===") || line.trim().startsWith("---")) {
                    out.write(center)
                } else if (line.contains("TOTAL") || line.contains("CASH") || line.contains("CHANGE")) {
                    out.write(left)
                }
                out.write((line + "\n").toByteArray(charset("GBK"))) 
            }
            out.write(feed)
            out.flush()
            true
        } catch (e: IOException) {
            e.printStackTrace()
            false
        }
    }

    fun disconnect() {
        try {
            outputStream?.close()
            socket?.close()
        } catch (e: IOException) {
            e.printStackTrace()
        } finally {
            outputStream = null
            socket = null
        }
    }
}
