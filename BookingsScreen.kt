package com.example.pathocare.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.pathocare.viewmodel.AppViewModel

@Composable
fun BookingsScreen(viewModel: AppViewModel) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .padding(16.dp)
    ) {
        Text("My Bookings", style = MaterialTheme.typography.headlineSmall)

        if (viewModel.bookings.isEmpty()) {
            Text(
                text = "No bookings yet",
                modifier = Modifier.padding(top = 16.dp)
            )
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.padding(top = 16.dp)
            ) {
                items(viewModel.bookings, key = { it.id }) { booking ->
                    Card {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(booking.patientName, style = MaterialTheme.typography.titleMedium)
                            Text("Tests: ${booking.testNames}")
                            Text("Amount: ₹${booking.amount}")
                            Text("Status: ${booking.status}")
                            Text("Date: ${booking.bookedDate}")
                        }
                    }
                }
            }
        }
    }
}