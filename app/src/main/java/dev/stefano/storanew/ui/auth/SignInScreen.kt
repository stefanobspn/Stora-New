package dev.stefano.storanew.ui.auth

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dev.stefano.storanew.R
import dev.stefano.storanew.ui.components.StoraButton
import dev.stefano.storanew.ui.components.StoraScreenWrapper
import dev.stefano.storanew.ui.components.StoraTextField
import dev.stefano.storanew.ui.theme.StoraNewTheme

@Composable
fun SignInScreen(
    onNavigateBack: () -> Unit,
    onContinueClicked: (String) -> Unit,
    onGoogleSignInClicked: () -> Unit
) {
    var inputUsername by remember { mutableStateOf("") }
    val isButtonEnabled = inputUsername.isNotBlank()

    StoraScreenWrapper {
        IconButton(onClick = onNavigateBack) {
            Icon (
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "Back",
                tint = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.size(28.dp)
            )
        }

        Spacer(modifier = Modifier.height(32.dp))

        Text(
            text = "Sign In",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground
        )

        Spacer(modifier = Modifier.height(32.dp))

        StoraTextField(
            value = inputUsername,
            onValueChange = { inputUsername = it },
            placeholderText = "Email or phone number",
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email)
        )

        Spacer(modifier = Modifier.height(24.dp))

        StoraButton(
            onClick = { onContinueClicked(inputUsername) },
            enabled = isButtonEnabled,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "Continue",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(32.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            HorizontalDivider(
                modifier = Modifier.weight(1f),
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.1f)
            )

            Text(
                text = "or",
                modifier = Modifier.padding(horizontal = 16.dp),
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                fontSize = 16.sp
            )

            HorizontalDivider(
                modifier = Modifier.weight(1f),
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.1f)
            )
        }


        Spacer(modifier = Modifier.height(32.dp))

        StoraButton(
            onClick = onGoogleSignInClicked,
            modifier = Modifier.fillMaxWidth(),
            isPrimary = false
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_google),
                    contentDescription = "Google Icon",
                    modifier = Modifier
                        .padding(end = 12.dp)
                        .size(24.dp),
                    tint = Color.Unspecified
                )

                Text(
                    text = "Sign in with Google",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Preview(name = "Light Mode")
@Composable
fun SignInScreenPreview() {
    StoraNewTheme(darkTheme = false) {
        SignInScreen(
            onNavigateBack = {},
            onContinueClicked = {},
            onGoogleSignInClicked = {}
        )
    }
}

@Preview(name = "Dark Mode")
@Composable
fun SignInScreenDarkPreview() {
    StoraNewTheme(darkTheme = true) {
        SignInScreen(
            onNavigateBack = {},
            onContinueClicked = {},
            onGoogleSignInClicked = {}
        )
    }
}