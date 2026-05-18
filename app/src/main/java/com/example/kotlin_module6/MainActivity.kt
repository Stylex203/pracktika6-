package com.example.kotlin_module6

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.kotlin_module6.navigation.AppNavGraph
import com.example.kotlin_module6.ui.theme.Kotlin_module6Theme
import kotlinx.coroutines.runBlocking

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val app = application as NobelApp
        val startRoute = runBlocking {
            if (app.tokenDataStore.getToken() != null) "prizes" else "login"
        }

        enableEdgeToEdge()
        setContent {
            Kotlin_module6Theme {
                AppNavGraph(app, startRoute)
            }
        }
    }
}
