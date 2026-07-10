package com.packersmovers.app.ui.customer

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.packersmovers.app.data.remote.dto.Quote
import com.packersmovers.app.ui.common.ErrorBanner
import com.packersmovers.app.ui.common.PrimaryButton
import com.packersmovers.app.ui.common.SectionLabel
import com.packersmovers.app.ui.common.StatusChip

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BookingDetailScreen(
    onBack: () -> Unit,
    viewModel: BookingDetailViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()
    var showReviewDialog by remember { mutableStateOf(false) }
    var showCancelDialog by remember { mutableStateOf(false) }

    Scaffold(topBar = {
        TopAppBar(title = { Text("Booking details") }, navigationIcon = {
            IconButton(onClick = onBack) { Text("←", style = MaterialTheme.typography.titleLarge) }
        })
    }) { padding ->
        when {
            state.loading -> Box(Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) { CircularProgressIndicator() }
            state.error != null -> Box(Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) { Text(state.error!!) }
            state.booking != null -> {
                val booking = state.booking!!
                Column(Modifier.padding(padding).verticalScroll(rememberScrollState()).padding(20.dp)) {
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Text(booking.pickupAddress.city + " → " + booking.dropAddress.city, style = MaterialTheme.typography.titleLarge)
                        StatusChip(booking.status)
                    }
                    Spacer(Modifier.height(4.dp))
                    Text("Move date: ${booking.moveDate.take(10)}", style = MaterialTheme.typography.bodyMedium)
                    Spacer(Modifier.height(16.dp))

                    com.packersmovers.app.ui.common.DocumentDownloadRow(bookingId = booking.id)
                    Spacer(Modifier.height(16.dp))

                    if (booking.liveTracking?.lat != null) {
                        SectionLabel("Live location")
                        Card(Modifier.fillMaxWidth()) {
                            Column(Modifier.padding(12.dp)) {
                                Text("Lat: ${booking.liveTracking.lat}, Lng: ${booking.liveTracking.lng}")
                                Text("Updated: ${booking.liveTracking.updatedAt ?: "-"}", style = MaterialTheme.typography.bodyMedium)
                            }
                        }
                        Spacer(Modifier.height(16.dp))
                    }

                    if (booking.status == "requested" || booking.status == "quotes_received") {
                        SectionLabel("Quotes received (${state.quotes.size})")
                        if (state.quotes.isEmpty()) {
                            Text("Movers are reviewing your request. Quotes will appear here.", style = MaterialTheme.typography.bodyMedium)
                        } else {
                            state.quotes.forEach { quote -> QuoteCard(quote, actionLoading = state.actionLoading, onAccept = { viewModel.acceptQuote(quote.id) }) }
                        }
                        Spacer(Modifier.height(12.dp))
                        OutlinedButton(onClick = { showCancelDialog = true }, modifier = Modifier.fillMaxWidth()) { Text("Cancel booking") }
                    }

                    if (booking.status == "mover_assigned" || booking.status == "packing_in_progress" ||
                        booking.status == "in_transit" || booking.status == "delivered") {
                        SectionLabel("Assigned mover")
                        Text(booking.assignedMover?.name ?: "Assigned", style = MaterialTheme.typography.bodyLarge)
                        Text(booking.assignedMover?.phone ?: "", style = MaterialTheme.typography.bodyMedium)
                        Spacer(Modifier.height(16.dp))
                        if (!state.paymentInitiated) {
                            PrimaryButton(text = "Pay ₹${booking.finalPrice.toInt()}", loading = state.actionLoading) {
                                viewModel.initiatePayment("cash")
                            }
                        } else {
                            Text("Payment initiated ✓", color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.SemiBold)
                        }
                    }

                    if (booking.status == "completed" && !state.reviewSubmitted) {
                        Spacer(Modifier.height(16.dp))
                        SectionLabel("Rate your mover")
                        PrimaryButton(text = "Leave a review") { showReviewDialog = true }
                    }
                    if (state.reviewSubmitted) {
                        Text("Thanks for your review!", color = MaterialTheme.colorScheme.primary)
                    }

                    ErrorBanner(state.actionError, Modifier.padding(top = 12.dp))
                    Spacer(Modifier.height(24.dp))
                }
            }
        }
    }

    if (showCancelDialog) {
        AlertDialog(
            onDismissRequest = { showCancelDialog = false },
            title = { Text("Cancel this booking?") },
            confirmButton = {
                TextButton(onClick = { showCancelDialog = false; viewModel.cancelBooking("Customer cancelled") }) { Text("Yes, cancel") }
            },
            dismissButton = { TextButton(onClick = { showCancelDialog = false }) { Text("No") } }
        )
    }

    if (showReviewDialog) {
        var rating by remember { mutableStateOf(5) }
        var comment by remember { mutableStateOf("") }
        AlertDialog(
            onDismissRequest = { showReviewDialog = false },
            title = { Text("Rate your experience") },
            text = {
                Column {
                    Row { (1..5).forEach { i ->
                        TextButton(onClick = { rating = i }) { Text(if (i <= rating) "★" else "☆") }
                    } }
                    OutlinedTextField(value = comment, onValueChange = { comment = it }, label = { Text("Comment (optional)") }, modifier = Modifier.fillMaxWidth())
                }
            },
            confirmButton = {
                TextButton(onClick = { showReviewDialog = false; viewModel.submitReview(rating, comment.ifBlank { null }) }) { Text("Submit") }
            },
            dismissButton = { TextButton(onClick = { showReviewDialog = false }) { Text("Cancel") } }
        )
    }
}

@Composable
private fun QuoteCard(quote: Quote, actionLoading: Boolean, onAccept: () -> Unit) {
    Card(Modifier.fillMaxWidth().padding(vertical = 6.dp)) {
        Column(Modifier.padding(14.dp)) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text(quote.mover?.name ?: "Mover", fontWeight = FontWeight.SemiBold)
                Text("₹${quote.price.toInt()}", fontWeight = FontWeight.Bold)
            }
            Text(quote.vehicleType ?: "", style = MaterialTheme.typography.bodyMedium)
            quote.notes?.let { Text(it, style = MaterialTheme.typography.bodyMedium) }
            Spacer(Modifier.height(8.dp))
            if (quote.status == "pending") {
                PrimaryButton(text = "Accept quote", loading = actionLoading, onClick = onAccept)
            } else {
                Text("Status: ${quote.status}", style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
}
