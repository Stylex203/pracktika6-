package com.example.kotlin_module6

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.remember
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import com.example.kotlin_module6.data.api.UserApi
import com.example.kotlin_module6.data.datastore.TokenDataStore
import com.example.kotlin_module6.data.repository.UserRepositoryImpl
import com.example.kotlin_module6.domain.usecase.GetUserDetailUseCase
import com.example.kotlin_module6.domain.usecase.GetUsersUseCase
import com.example.kotlin_module6.domain.usecase.LoginUseCase
import com.example.kotlin_module6.domain.usecase.LogoutUseCase
import com.example.kotlin_module6.presentation.detail.UserDetailScreen
import com.example.kotlin_module6.presentation.detail.UserDetailViewModel
import com.example.kotlin_module6.presentation.login.LoginScreen
import com.example.kotlin_module6.presentation.login.LoginViewModel
import com.example.kotlin_module6.presentation.users.UsersListScreen
import com.example.kotlin_module6.presentation.users.UsersViewModel
import io.ktor.client.HttpClient
import io.ktor.client.engine.cio.CIO
import io.ktor.client.plugins.auth.Auth
import io.ktor.client.plugins.auth.providers.BearerTokens
import io.ktor.client.plugins.auth.providers.bearer
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.plugins.logging.DEFAULT
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logging
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.request.header

class MainActivity : ComponentActivity() {

    @SuppressLint("ViewModelConstructorInComposable")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val tokenStore = TokenDataStore(this)

        val client = HttpClient(CIO) {
            install(ContentNegotiation) {
                json(Json {
                    ignoreUnknownKeys = true
                    isLenient = true
                })
            }

            install(Logging) {
                logger = Logger.DEFAULT
                level = LogLevel.ALL
            }

            defaultRequest {
                url("https://dummyjson.com")
                header("Content-Type", "application/json")
            }

            install(Auth) {
                bearer {
                    loadTokens {
                        val token = tokenStore.getToken()
                        if (token != null) {
                            BearerTokens(token, "")
                        } else {
                            null
                        }
                    }
                }
            }
        }

        val api = UserApi(client)
        val repository = UserRepositoryImpl(api, tokenStore)

        val loginUseCase = LoginUseCase(repository)
        val getUsersUseCase = GetUsersUseCase(repository)
        val getUserDetailUseCase = GetUserDetailUseCase(repository)
        val logoutUseCase = LogoutUseCase(repository)

        setContent {
            val navController = rememberNavController()
            NavHost(navController, "login") {

                composable("login") {
                    val loginViewModel = LoginViewModel(loginUseCase)

                    LoginScreen(
                        viewModel = loginViewModel,
                        onLoginSuccess = {
                            navController.navigate("users") {
                                popUpTo("login") { inclusive = true }
                            }
                        }
                    )
                }

                composable("users") {
                    val usersViewModel = UsersViewModel(
                        getUsersUseCase,
                        logoutUseCase
                    )

                    UsersListScreen(
                        viewModel = usersViewModel,
                        onUserClick = { user ->
                            navController.navigate("detail/${user.id}")
                        },
                        onLogout = {
                            navController.navigate("login") {
                                popUpTo("users") { inclusive = true }
                            }
                        }
                    )
                }

                composable(
                    route = "detail/{id}",
                    arguments = listOf(navArgument("id") { type = NavType.IntType })
                ) { backStackEntry ->
                    val id = backStackEntry.arguments?.getInt("id") ?: 0
                    val detailViewModel = remember(id) {
                        UserDetailViewModel(getUserDetailUseCase, logoutUseCase)
                    }

                    UserDetailScreen(
                        viewModel = detailViewModel,
                        userId = id,
                        onBackClick = {
                            navController.popBackStack()
                        }
                    )
                }
            }
        }
    }
}