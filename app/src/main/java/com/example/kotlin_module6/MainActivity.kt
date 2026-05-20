package com.example.kotlin_module6

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.kotlin_module6.data.remote.KtorClient
import com.example.kotlin_module6.data.remote.api.NobelApi
import com.example.kotlin_module6.domain.repository.NobelRepositoryImpl
import com.example.kotlin_module6.domain.usecase.GetNobelPrizesUseCase
import com.example.kotlin_module6.navigation.AppNavGraph
import com.example.kotlin_module6.ui.theme.Kotlin_module6Theme


class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Kotlin_module6Theme() {
                AppNavGraph(
                    getNobelPrizesUseCase = GetNobelPrizesUseCase(
                        NobelRepositoryImpl(
                            NobelApi(KtorClient.httpClient)
                        )
                    )
                )
            }
        }
    }
}