package dev.stefano.storanew.ui.components

import android.content.res.Configuration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import dev.stefano.storanew.ui.theme.StoraNewTheme

@Composable
fun StoraButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    isPrimary: Boolean = true,
    height: Dp = 56.dp,
    shape: Shape = CircleShape,
    content: @Composable RowScope.() -> Unit
) {
    Button(
        onClick = onClick,
        enabled = enabled,
        modifier = modifier.height(height),
        colors = ButtonDefaults.buttonColors(
            containerColor = if (isPrimary) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surface,
            contentColor = if (isPrimary) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onBackground,
            disabledContainerColor = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.08f),
            disabledContentColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.3f)
        ),
        shape = shape
    ) {
        content()
    }
}

@Preview(name = "Light Mode", showBackground = true)
@Preview(
    name = "Dark Mode",
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    showBackground = true,
    backgroundColor = 0xFF121212
)
@Composable
fun StoraButtonPreview() {
    StoraNewTheme {
        Surface(
            modifier = Modifier.padding(16.dp),
            color = MaterialTheme.colorScheme.background
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    StoraButton(
                        onClick = {},
                        isPrimary = true,
                        enabled = true
                    ) {
                        Text("Primary Enabled")
                    }

                    StoraButton(
                        onClick = {},
                        isPrimary = true,
                        enabled = false
                    ) {
                        Text("Primary Disabled")
                    }
                }

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    StoraButton(
                        onClick = {},
                        isPrimary = false,
                        enabled = true
                    ) {
                        Text("Secondary Enabled")
                    }

                    StoraButton(
                        onClick = {},
                        isPrimary = false,
                        enabled = false
                    ) {
                        Text("Secondary Disabled")
                    }
                }
            }
        }
    }
}
