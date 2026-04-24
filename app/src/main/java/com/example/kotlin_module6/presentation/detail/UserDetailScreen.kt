package com.example.kotlin_module6.presentation.detail

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.kotlin_module6.presentation.users.UsersListScreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UserDetailScreen(
    viewModel: UserDetailViewModel,
    userId: Int,
    onBackClick: () -> Unit = { } // колбэк для навигации назад
) {

    val user by viewModel.user.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.loadUser(userId)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(text = "Детали пользователя")
                },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Назад"
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        user?.let {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding) // отступ, чтобы не заезжать под TopAppBar
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                AsyncImage(
                    model = it.image,
                    contentDescription = null,
                    modifier = Modifier.size(150.dp)
                )

                Spacer(Modifier.height(16.dp))

                Text("${it.firstName} ${it.lastName}")
                Text(it.email)
                Spacer(Modifier.height(16.dp))
                Text("ID: ${it.id}")
            }
        }
    }
}