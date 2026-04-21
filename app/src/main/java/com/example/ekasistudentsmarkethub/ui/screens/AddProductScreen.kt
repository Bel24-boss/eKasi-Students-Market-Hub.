package com.example.ekasistudentsmarkethub.ui.screens

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.ekasistudentsmarkethub.domain.model.Product
import com.example.ekasistudentsmarkethub.ui.viewmodel.AuthViewModel
import com.example.ekasistudentsmarkethub.ui.viewmodel.MarketplaceViewModel
import com.example.ekasistudentsmarkethub.util.NotificationHelper
import com.example.ekasistudentsmarkethub.util.Resource
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddProductScreen(
    navController: NavController,
    viewModel: MarketplaceViewModel = hiltViewModel(),
    authViewModel: AuthViewModel = hiltViewModel()
) {
    var name by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var price by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("General") }
    
    val context = LocalContext.current
    val notificationHelper = remember { NotificationHelper(context) }
    val addProductState by viewModel.addProductState.collectAsState()
    val currentUser = authViewModel.currentUser

    LaunchedEffect(addProductState) {
        when (addProductState) {
            is Resource.Success -> {
                notificationHelper.showNotification("Success", "Product '$name' has been listed!")
                Toast.makeText(context, "Product added successfully", Toast.LENGTH_SHORT).show()
                viewModel.resetAddProductState()
                navController.popBackStack()
            }
            is Resource.Error -> {
                Toast.makeText(context, (addProductState as Resource.Error).message, Toast.LENGTH_LONG).show()
                viewModel.resetAddProductState()
            }
            else -> {}
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("List Your Product") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Product Name") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = description,
                onValueChange = { description = it },
                label = { Text("Description") },
                modifier = Modifier.fillMaxWidth(),
                minLines = 3
            )

            OutlinedTextField(
                value = price,
                onValueChange = { price = it },
                label = { Text("Price (R)") },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)
            )

            OutlinedTextField(
                value = category,
                onValueChange = { category = it },
                label = { Text("Category") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(24.dp))

            if (addProductState is Resource.Loading) {
                CircularProgressIndicator()
            } else {
                Button(
                    onClick = {
                        val productPrice = price.toDoubleOrNull() ?: 0.0
                        if (name.isBlank()) {
                            Toast.makeText(context, "Please enter a name", Toast.LENGTH_SHORT).show()
                        } else if (productPrice <= 0) {
                            Toast.makeText(context, "Please enter a valid price", Toast.LENGTH_SHORT).show()
                        } else {
                            val newProduct = Product(
                                id = UUID.randomUUID().toString(),
                                name = name,
                                description = description,
                                price = productPrice,
                                category = category,
                                sellerId = currentUser?.uid ?: "anonymous",
                                timestamp = System.currentTimeMillis()
                            )
                            viewModel.addProduct(newProduct)
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Post Product")
                }
            }
        }
    }
}
