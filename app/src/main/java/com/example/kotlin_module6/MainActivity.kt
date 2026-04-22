package com.example.kotlin_module6

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.kotlin_module6.data.api.NobelApi
import com.example.kotlin_module6.data.repository.NobelRepositoryImpl
import com.example.kotlin_module6.domain.model.NobelPrize
import com.example.kotlin_module6.domain.usecase.GetLaureatesUseCase
import com.example.kotlin_module6.presentation.detail.NobelDetailScreen
import com.example.kotlin_module6.presentation.list.CategoryMapping
import com.example.kotlin_module6.presentation.list.NobelListScreen
import com.example.kotlin_module6.presentation.list.NobelListViewModel
import com.example.kotlin_module6.ui.theme.Kotlin_module6Theme
import io.ktor.client.HttpClient
import io.ktor.client.engine.cio.CIO
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json


class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val client = HttpClient(CIO) {
            install(ContentNegotiation) {
                json(
                    Json {
                        ignoreUnknownKeys = true
                    }
                )
            }
        }

        val api = NobelApi(client)
        val repository = NobelRepositoryImpl(api)
        val useCase = GetLaureatesUseCase(repository)
        val viewModel = NobelListViewModel(useCase)

        setContent {
            Kotlin_module6Theme {
                val navController = rememberNavController()
                var selectedPrize by remember { mutableStateOf<NobelPrize?>(null) }

                var year by remember { mutableStateOf("") }
                var categoryDisplay by remember { mutableStateOf("") }

                NavHost(navController, "list") {
                    composable("list") {
                        val state by viewModel.state.collectAsState()

                        NobelListScreen(
                            state = state,
                            year = year,
                            category = categoryDisplay,
                            onYearChange = { year = it },
                            onCategoryChange = { categoryDisplay = it },
                            onFilterClick = {
                                val categoryCode = CategoryMapping.getCode(categoryDisplay)
                                viewModel.load(
                                    year.takeIf { it.isNotBlank() },
                                    categoryCode
                                )
                            },
                            onItemClick = { prize ->
                                selectedPrize = prize
                                navController.navigate("detail")
                            },
                            onRetry = {
                                year = ""
                                categoryDisplay = ""
                                viewModel.load(null, null)
                            }
                        )
                    }

                    composable("detail") {
                        selectedPrize?.let {
                            NobelDetailScreen(prize = it)
                        }
                    }
                }
            }
        }
    }
}