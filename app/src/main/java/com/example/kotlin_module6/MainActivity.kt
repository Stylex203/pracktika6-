package com.example.kotlin_module6

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.kotlin_module6.data.remote.RetrofitClient
import com.example.kotlin_module6.domain.repository.PhotoRepositoryImpl
import com.example.kotlin_module6.domain.usecase.GetPhotosUseCase
import com.example.kotlin_module6.navigation.AppNavGraph
import com.example.kotlin_module6.ui.theme.Kotlin_module6Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Kotlin_module6Theme() {
                AppNavGraph(
                    getPhotosUseCase = GetPhotosUseCase(
                        PhotoRepositoryImpl(RetrofitClient.picsumApi)
                    )
                )
            }
        }
    }
}