package dev.stefano.storanew.ui.auth

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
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
import dev.stefano.storanew.ui.theme.StoraNewTheme

@Composable
fun DeviceSettingsScreen(
    onStartUsingApp: () -> Unit
) {
    var locationEnabled by remember { mutableStateOf(false) }
    var phoneManagementEnabled by remember { mutableStateOf(false) }
    var nearbyDevicesEnabled by remember { mutableStateOf(false) }
    var pushNotificationsEnabled by remember { mutableStateOf(false) }

    val isAllPermissionsGranted = locationEnabled && phoneManagementEnabled && nearbyDevicesEnabled
            && pushNotificationsEnabled
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(horizontal = 24.dp, vertical = 20.dp),
        horizontalAlignment = Alignment.Start
    ) {
        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Device settings",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground
        )

        Spacer(modifier = Modifier.height(32.dp))

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
        ) {
            PermissionSettingItem(
                title = "Enable location services",
                description = "To protect buyers and sellers, Stora requires location information for every payment.",
                checked = locationEnabled,
                onCheckedChange = { locationEnabled = it }
            )

            PermissionSettingItem(
                title = "Enable phone management",
                description = "Prevents unauthorized access from other devices.",
                checked = phoneManagementEnabled,
                onCheckedChange = { phoneManagementEnabled = it }
            )

            PermissionSettingItem(
                title = "Enable nearby devices",
                description = "Stora uses Bluetooth to connect and communicate with Stora Readers and compatible accessories.",
                checked = nearbyDevicesEnabled,
                onCheckedChange = { nearbyDevicesEnabled = it }
            )

            PermissionSettingItem(
                title = "Enable push notifications",
                description = "Stora will notify you about important updates regarding your account.",
                checked = pushNotificationsEnabled,
                onCheckedChange = { pushNotificationsEnabled = it }
            )

            Spacer(modifier = Modifier.height(16.dp))
        }

        Button(
            onClick = onStartUsingApp,
            enabled = isAllPermissionsGranted,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary,
                disabledContainerColor = MaterialTheme.colorScheme.background.copy(alpha = 0.08f),
                disabledContentColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.3f)
            ),
            shape = CircleShape
        ) {
            Text(
                text = "Start using Stora",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.navigationBarsPadding())
        Spacer(modifier = Modifier.height(70.dp))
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

    Spacer(modifier = Modifier.height(16.dp))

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
