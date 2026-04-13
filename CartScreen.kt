package com.example.pathocare.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.pathocare.viewmodel.AppViewModel

@Composable
fun CartScreen(viewModel: AppViewModel) {
    var message by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .padding(16.dp)
    ) {
        Text("Cart", style = MaterialTheme.typography.headlineSmall)

        Spacer(modifier = Modifier.height(16.dp))

        if (viewModel.cartItems.isEmpty()) {
            Text("Your cart is empty")
        } else {
            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(viewModel.cartItems, key = { it.testItem.id }) { item ->
                    Card(modifier = Modifier.fillMaxWidth()) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(item.testItem.name, style = MaterialTheme.typography.titleMedium)
                            Text("₹${item.testItem.price} x ${item.quantity}")

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Row {
                                    TextButton(onClick = {
                                        viewModel.decreaseQuantity(item.testItem.id)
                                    }) {
                                        Text("-")
                                    }

                                    TextButton(onClick = {
                                        viewModel.increaseQuantity(item.testItem.id)
                                    }) {
                                        Text("+")
                                    }
                                }

                                TextButton(onClick = {
                                    viewModel.removeFromCart(item.testItem.id)
                                }) {
                                    Text("Remove")
                                }
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))
            Text(
                "Total: ₹${viewModel.getCartTotal()}",
                style = MaterialTheme.typography.titleLarge
            )

            Spacer(modifier = Modifier.height(12.dp))

            if (message.isNotEmpty()) {
                Text(message, color = MaterialTheme.colorScheme.primary)
                Spacer(modifier = Modifier.height(8.dp))
            }

            Button(
                onClick = {
                    val result = viewModel.placeBooking()
                    message = if (result == "success") {
                        "Booking placed successfully"
                    } else {
                        result
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Proceed to Booking")
            }
        }
    }
}