package com.example.billreminder.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.material.pullrefresh.PullRefreshIndicator
import androidx.compose.material.pullrefresh.pullRefresh
import androidx.compose.material.pullrefresh.rememberPullRefreshState
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.billreminder.BillViewModel
import com.example.billreminder.ui.components.BillSearchBar
import com.example.billreminder.ui.state.UiState

@OptIn(ExperimentalMaterialApi::class)
@Composable
fun HomeScreen(navController: NavController, viewModel: BillViewModel) {
    val state = viewModel.state.collectAsState().value

    LaunchedEffect(key1 = viewModel) {
        viewModel.refreshHomeScreen()
    }

    var query by remember { mutableStateOf("") }

    val filteredBills = remember(state.bills, query) {
        val q = query.trim().lowercase()
        if (q.isBlank()) state.bills
        else state.bills.filter { it.name.lowercase().contains(q) }
    }

    val isLoading = state.uiState == UiState.Loading
    val pullRefreshState = rememberPullRefreshState(
        refreshing = isLoading,
        onRefresh = { viewModel.refreshHomeScreen() }
    )

    Box(modifier = Modifier.pullRefresh(pullRefreshState)) {
        Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {

            Text("Bills", style = MaterialTheme.typography.headlineSmall)

            Spacer(modifier = Modifier.height(10.dp))

            BillSearchBar(
                query = query,
                onQueryChange = { query = it }
            )

            Spacer(modifier = Modifier.height(12.dp))

            when (state.uiState) {
                UiState.Loading -> {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator()
                    }
                }

                UiState.Success -> {
                    if (filteredBills.isEmpty()) {
                        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                            Text("No bills match your search.")
                        }
                    } else {
                        LazyColumn {
                            items(filteredBills) { bill ->
                                Card(modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp)) {
                                    Column(modifier = Modifier.padding(12.dp)) {
                                        Text(bill.name, style = MaterialTheme.typography.titleMedium)
                                        Text("Amount: $${bill.amount}")
                                        Text("Due Date: ${bill.dueDate}")

                                        Spacer(modifier = Modifier.height(8.dp))

                                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                            Button(
                                                onClick = {
                                                    viewModel.selectBill(bill)
                                                    navController.navigate("details")
                                                }
                                            ) {
                                                Text("View")
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                UiState.Error -> {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("Error: ${state.error?.message ?: "Unknown error"}")
                            Spacer(modifier = Modifier.height(16.dp))
                            Button(onClick = { viewModel.refreshHomeScreen() }) {
                                Text("Retry")
                            }
                        }
                    }
                }

                UiState.Empty -> {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text("No bills found")
                    }
                }
            }
        }

        PullRefreshIndicator(
            refreshing = isLoading,
            state = pullRefreshState,
            modifier = Modifier.align(Alignment.TopCenter)
        )
    }
}
