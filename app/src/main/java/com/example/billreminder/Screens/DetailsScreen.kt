package com.example.billreminder.Screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.billreminder.BillViewModel

@Composable
fun DetailsScreen(navController: NavController, viewModel: BillViewModel) {
    val state = viewModel.state.collectAsState().value
    val selectedBill = state.selectedBill

    LaunchedEffect(key1 = viewModel) {
        viewModel.refreshDetailsScreen()
    }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Bill Details",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 20.dp)
        )

        if (selectedBill != null) {
            Column(Modifier.padding(12.dp)) {
                Text(text = "Name: ${selectedBill.name}")
                Text(text = "Amount: $${selectedBill.amount}")
                Text(text = "Due Date: ${selectedBill.dueDate}")
                Text(text = "Auto-pay: ${if (selectedBill.isAutoPay) "Yes" else "No"}")
                Text(text = "Paid: ${if (selectedBill.isPaid) "Yes" else "No"}")
                Text(text = "Description: ${selectedBill.description}")
            }

            Spacer(Modifier.height(14.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Button(onClick = { viewModel.markSelectedPaidManual() }) {
                    Text("Mark Paid")
                }
                Button(onClick = { navController.navigate("addEdit") }) {
                    Text("Edit")
                }
            }
        } else {
            Text(text = "No bill selected")
        }

        Spacer(modifier = Modifier.height(24.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            Button(onClick = { navController.navigate("history") }) { Text("History") }
            Button(onClick = { navController.popBackStack() }) { Text("Back") }
        }
    }
}
