package com.example.ekasistudentsmarkethub.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Build
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.ekasistudentsmarkethub.domain.model.Tool

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RentAToolScreen(navController: NavController) {
    // Sample data for demonstration
    val tools = listOf(
        Tool("1", "Scientific Calculator", "Casio FX-991ES Plus", 15.0, category = "Academic"),
        Tool("2", "Lab Coat", "White, Size Medium", 20.0, category = "Lab Equipment"),
        Tool("3", "Portable Projector", "HD Projector for presentations", 50.0, category = "Electronics"),
        Tool("4", "Engineering T-Square", "120cm, Wooden", 10.0, category = "Drafting"),
        Tool("5", "Drill Machine", "Impact Drill for projects", 40.0, category = "Workshop")
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Rent-a-Tool") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            items(tools) { tool ->
                ToolItem(tool)
            }
        }
    }
}

@Composable
fun ToolItem(tool: Tool) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                modifier = Modifier.size(50.dp),
                shape = MaterialTheme.shapes.medium,
                color = MaterialTheme.colorScheme.primaryContainer
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.Default.Build,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(text = tool.name, style = MaterialTheme.typography.titleLarge)
                Text(
                    text = tool.description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Column(horizontalAlignment = Alignment.End) {
                Text(
                    text = "R ${tool.rentalPricePerDay}",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(text = "/day", style = MaterialTheme.typography.labelSmall)
                Button(
                    onClick = { /* TODO: Rent flow */ },
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp),
                    modifier = Modifier.height(32.dp)
                ) {
                    Text("Rent", style = MaterialTheme.typography.labelMedium)
                }
            }
        }
    }
}
