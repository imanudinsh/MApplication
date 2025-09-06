package com.im.myapplication.ui.home

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.style.TextAlign
import com.im.myapplication.data.model.User
import com.im.myapplication.utils.Resource
import com.im.myapplication.viewmodel.HomeViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(navController: NavController, viewModel: HomeViewModel = viewModel()) {
    val usersState by viewModel.users.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.fetchUsers()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Users List") }
            )
        }
    ) {
        paddingValues ->
        Box(Modifier.padding(paddingValues)) {
            when (usersState) {
                is Resource.Loading -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
                is Resource.Success -> {
                    val users = (usersState as Resource.Success).data ?: emptyList()
                    UserList(users) { user ->
                        navController.navigate("detail/${user.id}")
                    }
                }
                is Resource.Error -> Box(
                    Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("${(usersState as Resource.Error).message}", textAlign = TextAlign.Center)
                        Spacer(modifier = Modifier.height(12.dp))
                        Button(onClick = { viewModel.fetchUsers() }) {
                            Text("Retry")
                        }
                    }
                }
            }
        }
    }


}

@Composable
fun UserList(users: List<User>, onClick: (User) -> Unit) {
    LazyColumn {
        items(users) { user ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onClick(user) }
                    .padding(8.dp)
            ) {
                Spacer(modifier = Modifier.width(8.dp))
                Column {
                    Text(user.name, style = MaterialTheme.typography.titleMedium)
                    Text(
                        user.email,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
            HorizontalDivider()
        }
    }
}
