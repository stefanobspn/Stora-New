package dev.stefano.storanew.ui.auth

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import dev.stefano.storanew.ui.components.StoraButton
import dev.stefano.storanew.ui.components.StoraScreenWrapper
import dev.stefano.storanew.ui.theme.StoraNewTheme

@Composable
fun DeviceSettingsScreen(
    onStartUsingApp: () -> Unit
) {
    val context = LocalContext.current
    val isApi31Plus = remember { Build.VERSION.SDK_INT >= Build.VERSION_CODES.S }

    val connectPermission = remember {
        if (isApi31Plus) Manifest.permission.BLUETOOTH_CONNECT else Manifest.permission.ACCESS_FINE_LOCATION
    }

    val scanPermission = remember {
        if (isApi31Plus) Manifest.permission.BLUETOOTH_SCAN else Manifest.permission.ACCESS_FINE_LOCATION
    }

    var isConnectGranted by remember {
        mutableStateOf(
            ContextCompat.checkSelfPermission(context, connectPermission) == PackageManager.PERMISSION_GRANTED
        )
    }

    var isScanGranted by remember {
        mutableStateOf(
            ContextCompat.checkSelfPermission(context, scanPermission) == PackageManager.PERMISSION_GRANTED
        )
    }

    val connectLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        isConnectGranted = granted
        if (!isApi31Plus) {
            isScanGranted = granted
        }
    }

    val scanLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        isScanGranted = granted
        if (!isApi31Plus) {
            isConnectGranted = granted
        }
    }

    // Dynamic state refresher
    LaunchedEffect(Unit) {
        isConnectGranted = ContextCompat.checkSelfPermission(context, connectPermission) == PackageManager.PERMISSION_GRANTED
        isScanGranted = ContextCompat.checkSelfPermission(context, scanPermission) == PackageManager.PERMISSION_GRANTED
    }

    StoraScreenWrapper {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
        ) {
            Text(
                text = "Device Settings",
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground
            )

            Spacer(modifier = Modifier.height(32.dp))

            PermissionSettingItem(
                title = "Enable nearby devices",
                description = "Stora uses Bluetooth to connect and communicate with compatible accessories.",
                checked = isConnectGranted,
                onCheckedChange = {
                    if (!isConnectGranted) {
                        connectLauncher.launch(connectPermission)
                    }
                }
            )

            PermissionSettingItem(
                title = "Scan nearby printers",
                description = "Stora uses Bluetooth scanning to discover available nearby receipt printers.",
                checked = isScanGranted,
                onCheckedChange = {
                    if (!isScanGranted) {
                        scanLauncher.launch(scanPermission)
                    }
                }
            )

            Spacer(modifier = Modifier.height(40.dp))

            StoraButton(
                onClick = onStartUsingApp,
                enabled = isConnectGranted && isScanGranted,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "Start using Stora",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
fun PermissionSettingItem(
    title: String,
    description: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onCheckedChange(!checked) }
            .padding(vertical = 16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(end = 16.dp)
            ) {
                Text(
                    text = title,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = description,
                    fontSize = 15.sp,
                    lineHeight = 22.sp,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                )
            }

            Checkbox(
                checked = checked,
                onCheckedChange = onCheckedChange,
                colors = CheckboxDefaults.colors(
                    checkedColor = MaterialTheme.colorScheme.primary,
                    uncheckedColor = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.3f)
                )
            )
        }
    }

    HorizontalDivider(
        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.08f),
        thickness = 1.dp
    )
}

@Preview(name = "Light")
@Composable
fun DeviceSettingsScreenPreview() {
    StoraNewTheme(darkTheme = false) {
        DeviceSettingsScreen(
            onStartUsingApp = {}
        )
    }
}
