package com.im.myapplication.ui.detail;

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AccountBox
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.im.myapplication.data.model.User
import com.im.myapplication.utils.Resource
import com.im.myapplication.viewmodel.DetailViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(
    navController: NavController,
    userId: Int,
    viewModel: DetailViewModel = viewModel()
) {
    val detailState by viewModel.userDetail.collectAsState()

    LaunchedEffect(userId) {
        viewModel.fetchUserDetail(userId)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("User Detail") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                }
            )
        }
    ) { paddingValues ->
        Box(Modifier.padding(paddingValues)) {
            when (detailState) {
                is Resource.Loading -> Box(
                    Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }

                is Resource.Success -> {
                    val user = (detailState as Resource.Success<User>).data!!

                    UserDetailContent(
                        userDetail = user,
                        modifier = Modifier
                            .padding(paddingValues)
                            .padding(16.dp)
                    )
                }

                is Resource.Error -> Box(
                    Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text("${(detailState as Resource.Error).message}", textAlign = TextAlign.Center)
                }
            }
        }
    }
}

@Composable
fun UserDetailContent(userDetail: User, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()), // Agar konten bisa di-scroll
        horizontalAlignment = Alignment.Start
    ) {

        SectionTitle("User Information")
        DetailItem(icon = Icons.Filled.Person, label = "Name", value = userDetail.name)
        DetailItem(icon = Icons.Filled.Person, label = "Username", value = userDetail.username)
        DetailItem(icon = Icons.Filled.Email, label = "Email", value = userDetail.email)
        DetailItem(icon = Icons.Filled.Phone, label = "Phone", value = userDetail.phone)
        DetailItem(icon = Icons.Filled.Info, label = "Website", value = userDetail.website)

        Spacer(modifier = Modifier.height(24.dp))

        SectionTitle("Address")
        DetailItem(
            icon = Icons.Filled.LocationOn,
            label = "Street",
            value = userDetail.address.street
        )
        DetailItem(
            icon = Icons.Filled.LocationOn,
            label = "Suite",
            value = userDetail.address.suite
        )
        DetailItem(icon = Icons.Filled.LocationOn, label = "City", value = userDetail.address.city)
        DetailItem(
            icon = Icons.Filled.LocationOn,
            label = "Zipcode",
            value = userDetail.address.zipcode
        )
        DetailItem(
            icon = Icons.Filled.LocationOn,
            label = "Geo (Lat, Lng)",
            value = "${userDetail.address.geo.lat}, ${userDetail.address.geo.lng}"
        )

        Spacer(modifier = Modifier.height(24.dp))

        SectionTitle("Company")
        DetailItem(
            icon = Icons.Filled.AccountBox,
            label = "Company Name",
            value = userDetail.company.name
        )
        DetailItem(
            icon = Icons.Filled.AccountBox,
            label = "Catch Phrase",
            value = userDetail.company.catchPhrase,
            isSingleLineValue = false
        )
        DetailItem(
            icon = Icons.Filled.AccountBox,
            label = "BS",
            value = userDetail.company.bs,
            isSingleLineValue = false
        )

        Spacer(modifier = Modifier.height(16.dp))
    }
}

@Composable
fun SectionTitle(title: String) {
    Text(
        text = title,
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.Bold,
        modifier = Modifier.padding(bottom = 8.dp, top = 16.dp)
    )
}

@Composable
fun DetailItem(
    icon: ImageVector,
    label: String,
    value: String,
    isSingleLineValue: Boolean = true
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = if (isSingleLineValue) Alignment.CenterVertically else Alignment.Top
    ) {
        Icon(
            imageVector = icon,
            contentDescription = label,
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(24.dp)
        )
        Spacer(modifier = Modifier.width(16.dp))
        Column {
            Text(
                text = label,
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Medium
            )
            Text(
                text = value,
                style = MaterialTheme.typography.bodyMedium,
                maxLines = if (isSingleLineValue) 1 else Int.MAX_VALUE
            )
        }
    }
    HorizontalDivider(modifier = Modifier.padding(top = 8.dp))
}
