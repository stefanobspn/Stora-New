package dev.stefano.storanew.ui.auth

import android.content.res.Configuration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dev.stefano.storanew.ui.components.StoraButton
import dev.stefano.storanew.ui.components.StoraScreenWrapper
import dev.stefano.storanew.ui.theme.MontserratFontFamily
import dev.stefano.storanew.ui.theme.StoraNewTheme

@Composable
fun LoginScreen(
    onNavigateToSignUp: () -> Unit,
    onNavigateToSignIn: () -> Unit
) {
    val configuration = LocalConfiguration.current
    val isLandscape = configuration.orientation == Configuration.ORIENTATION_LANDSCAPE

    StoraScreenWrapper {
        if (isLandscape) {
            Row(
                modifier = Modifier.fillMaxSize(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Left Column: Logo & Tagline
                Column(
                    modifier = Modifier
                        .weight(1.2f)
                        .padding(end = 24.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.ShoppingBag,
                            contentDescription = "Stora Logo",
                            modifier = Modifier
                                .size(36.dp)
                                .padding(end = 8.dp),
                            tint = MaterialTheme.colorScheme.onBackground
                        )

                        Text(
                            text = "Stora",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = MaterialTheme.colorScheme.onBackground,
                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = "One point of sale, wherever you grow.",
                        fontSize = 32.sp,
                        lineHeight = 44.sp,
                        fontWeight = FontWeight.Normal,
                        fontFamily = MontserratFontFamily,
                        color = MaterialTheme.colorScheme.onBackground,
                        modifier = Modifier.fillMaxWidth()
                    )
                }

                // Right Column: Action Buttons
                Column(
                    modifier = Modifier.weight(0.8f),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    StoraButton(
                        onClick = onNavigateToSignUp,
                        modifier = Modifier.fillMaxWidth(),
                        height = 56.dp
                    ) {
                        Text(
                            text = "Create account",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    StoraButton(
                        onClick = onNavigateToSignIn,
                        modifier = Modifier.fillMaxWidth(),
                        isPrimary = false,
                        height = 56.dp
                    ) {
                        Text(
                            text = "Sign in",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        } else {
            // Portrait Mode
            Row(
                modifier = Modifier
                    .padding(top = 20.dp)
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Icon(
                    imageVector = Icons.Default.ShoppingBag,
                    contentDescription = "Stora Logo",
                    modifier = Modifier
                        .size(48.dp)
                        .padding(end = 8.dp),
                    tint = MaterialTheme.colorScheme.onBackground
                )

                Text(
                    text = "Stora",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = MaterialTheme.colorScheme.onBackground,
                )
            }

            Spacer(modifier = Modifier.weight(1f))

            Text(
                text = "One point of sale, wherever you grow.",
                fontSize = 56.sp,
                lineHeight = 80.sp,
                fontWeight = FontWeight.Normal,
                fontFamily = MontserratFontFamily,
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.weight(1f))

            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                StoraButton(
                    onClick = onNavigateToSignUp,
                    modifier = Modifier.fillMaxWidth(),
                    height = 64.dp
                ) {
                    Text(
                        text = "Create account",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                StoraButton(
                    onClick = onNavigateToSignIn,
                    modifier = Modifier.fillMaxWidth(),
                    isPrimary = false,
                    height = 64.dp
                ) {
                    Text(
                        text = "Sign in",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Spacer(modifier = Modifier.navigationBarsPadding())
            }
        }
    }
}

@Preview(name = "Light Mode")
@Composable
fun LoginScreenPreview() {
    StoraNewTheme(darkTheme = false) {
        LoginScreen(
            onNavigateToSignUp = {},
            onNavigateToSignIn = {}
        )
    }
}

@Preview(name = "Dark Mode")
@Composable
fun LoginScreenDarkPreview() {
    StoraNewTheme(darkTheme = true) {
        LoginScreen(
            onNavigateToSignUp = {},
            onNavigateToSignIn = {}
        )
    }
}