package dev.stefano.storanew

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import dagger.hilt.android.AndroidEntryPoint
import dev.stefano.storanew.ui.navigation.AppNavigation
import dev.stefano.storanew.ui.theme.StoraNewTheme

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            StoraNewTheme {
                AppNavigation()
            }
        }
    }
}