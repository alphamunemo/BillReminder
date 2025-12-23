package com.example.billreminder.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.billreminder.BillViewModel
import com.example.billreminder.model.Bill

@Composable
fun AddEditBillScreen(navController: NavController, viewModel: BillViewModel) {
    val state = viewModel.state.collectAsState().value
    val editing = state.selectedBill

    var name by remember { mutableStateOf(editing?.name ?: "") }
    var amountText by remember { mutableStateOf(editing?.amount?.toString() ?: "") }
    var dueDate by remember { mutableStateOf(editing?.dueDate ?: "") }
    var description by remember { mutableStateOf(editing?.description ?: "") }
    var isAutoPay by remember { mutableStateOf(editing?.isAutoPay ?: false) }
    var isPaid by remember { mutableStateOf(editing?.isPaid ?: false) }

    val title = if (editing == null) "Add Bill" else "Edit Bill"

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text(title, style = MaterialTheme.typography.headlineSmall)
        Spacer(Modifier.height(12.dp))

        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Bill name") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(10.dp))

        OutlinedTextField(
            value = amountText,
            onValueChange = { amountText = it },
            label = { Text("Amount (e.g. 25.50)") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(10.dp))

        OutlinedTextField(
            value = dueDate,
            onValueChange = { dueDate = it },
            label = { Text("Due date (yyyy-MM-dd)") },
            supportingText = { Text("Example: 2026-01-15") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(10.dp))

        OutlinedTextField(
            value = description,
            onValueChange = { description = it },
            label = { Text("Description") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(10.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            Row {
                Checkbox(checked = isAutoPay, onCheckedChange = { isAutoPay = it })
                Spacer(Modifier.width(6.dp))
                Text("Auto-pay")
            }
            Row {
                Checkbox(checked = isPaid, onCheckedChange = { isPaid = it })
                Spacer(Modifier.width(6.dp))
                Text("Paid")
            }
        }

        Spacer(Modifier.height(16.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            Button(
                onClick = {
                    val amount = amountText.toDoubleOrNull() ?: 0.0
                    val id = editing?.id ?: 0

                    viewModel.saveBill(
                        Bill(
                            id = id,
                            name = name.trim(),
                            amount = amount,
                            dueDate = dueDate.trim(),
                            isPaid = isPaid,
                            description = description.trim(),
                            isAutoPay = isAutoPay
                        )
                    )
                    navController.popBackStack()
                },
                enabled = name.isNotBlank() && dueDate.isNotBlank()
            ) { Text("Save") }

            OutlinedButton(onClick = { navController.popBackStack() }) { Text("Cancel") }
        }

        if (editing != null) {
            Spacer(Modifier.height(16.dp))
            OutlinedButton(
                onClick = {
                    viewModel.deleteSelectedBill()
                    navController.popBackStack("home", inclusive = false)
                }
            ) { Text("Delete") }
        }
    }
}
