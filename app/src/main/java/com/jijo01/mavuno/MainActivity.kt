package com.jijo01.mavuno

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.navigation.compose.rememberNavController
import com.jijo01.mavuno.ui.theme.MavunoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MavunoTheme {
                MavunoApp()
            }
        }
    }
}

@Composable
fun MavunoApp() {
    val navController = rememberNavController()

    MaterialTheme {
        AppNavHost(navController = navController)
    }
}
