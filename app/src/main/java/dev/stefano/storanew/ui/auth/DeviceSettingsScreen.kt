package dev.stefano.storanew.ui.auth

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dev.stefano.storanew.ui.components.PermissionSettingItem
import dev.stefano.storanew.ui.components.StoraButton
import dev.stefano.storanew.ui.components.StoraScreenWrapper
import dev.stefano.storanew.ui.theme.StoraNewTheme

@Composable
fun DeviceSettingsScreen(
    onStartUsingApp: () -> Unit
) {
    var nearbyDevicesEnabled by remember { mutableStateOf(false) }

    StoraScreenWrapper {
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
            checked = nearbyDevicesEnabled,
            onCheckedChange = { nearbyDevicesEnabled = it }
        )

        Spacer(modifier = Modifier.height(40.dp))

        StoraButton(
            onClick = onStartUsingApp,
            enabled = nearbyDevicesEnabled,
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

@Preview(name = "Light")
@Composable
fun DeviceSettingsScreenPreview() {
    StoraNewTheme(darkTheme = false) {
        DeviceSettingsScreen(onStartUsingApp = {})
    }
}

@Preview(name = "Dark")
@Composable
fun DeviceSettingsScreenDarkPreview() {
    StoraNewTheme(darkTheme = true) {
        DeviceSettingsScreen(onStartUsingApp = {})
    }
}
