package dev.stefano.storanew.ui.auth

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dev.stefano.storanew.ui.components.StoraButton
import dev.stefano.storanew.ui.components.StoraScreenWrapper
import dev.stefano.storanew.ui.theme.StoraNewTheme

@Composable
fun DeviceSettingsScreen(
    onStartUsingApp: () -> Unit
) {
    var nearbyDevicesEnabled by remember { mutableStateOf(false) }
    val isAllPermissionsGranted = nearbyDevicesEnabled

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
            enabled = isAllPermissionsGranted,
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

@Preview(name = "Dark ")
@Composable
fun DeviceSettingsScreenDarkPreview() {
    StoraNewTheme(darkTheme = true) {
        DeviceSettingsScreen(
            onStartUsingApp = {}
        )
    }
}
