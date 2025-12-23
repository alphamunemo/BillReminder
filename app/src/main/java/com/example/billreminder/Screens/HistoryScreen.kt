package com.example.billreminder.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.billreminder.BillViewModel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun HistoryScreen(navController: NavController, viewModel: BillViewModel) {
    val state = viewModel.state.collectAsState().value
    val df = remember { SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.US) }

    LaunchedEffect(Unit) { viewModel.loadHistory() }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Transaction History", style = MaterialTheme.typography.headlineSmall)
        Spacer(Modifier.height(12.dp))

        if (state.transactions.isEmpty()) {
            Text("No transactions yet.")
        } else {
            LazyColumn {
                items(state.transactions) { tx ->
                    Card(modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp)) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(tx.nameSnapshot, style = MaterialTheme.typography.titleMedium)
                            Text("Amount: $${tx.amount}")
                            Text("Type: ${tx.type}")
                            Text("When: ${df.format(Date(tx.occurredAtMillis))}")
                        }
                    }
                }
            }
        }

        Spacer(Modifier.height(16.dp))
        Button(onClick = { navController.popBackStack() }) { Text("Back") }
    }
}
