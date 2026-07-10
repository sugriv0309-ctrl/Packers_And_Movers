package com.packersmovers.app.ui.customer

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.packersmovers.app.data.remote.dto.AppNotification
import com.packersmovers.app.data.remote.dto.Booking
import com.packersmovers.app.ui.common.EmptyState
import com.packersmovers.app.ui.common.StatusChip

private enum class CustomerTab(val label: String) { BOOKINGS("Bookings"), NOTIFICATIONS("Alerts"), PROFILE("Profile") }

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CustomerHomeScreen(
    onNewBooking: () -> Unit,
    onOpenBooking: (String) -> Unit,
    onLogout: () -> Unit,
    viewModel: CustomerViewModel = hiltViewModel()
) {
    var tab by remember { mutableStateOf(CustomerTab.BOOKINGS) }

    Scaffold(
        topBar = { TopAppBar(title = { Text("MoveEasy") }) },
        floatingActionButton = {
            if (tab == CustomerTab.BOOKINGS) {
                ExtendedFloatingActionButton(onClick = onNewBooking, icon = { Icon(Icons.Filled.Add, null) }, text = { Text("New move") })
            }
        },
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = tab == CustomerTab.BOOKINGS,
                    onClick = { tab = CustomerTab.BOOKINGS },
                    icon = { Icon(Icons.Filled.List, null) },
                    label = { Text("Bookings") }
                )
                NavigationBarItem(
                    selected = tab == CustomerTab.NOTIFICATIONS,
                    onClick = { tab = CustomerTab.NOTIFICATIONS; viewModel.loadNotifications() },
                    icon = { Icon(Icons.Filled.Notifications, null) },
                    label = { Text("Alerts") }
                )
                NavigationBarItem(
                    selected = tab == CustomerTab.PROFILE,
                    onClick = { tab = CustomerTab.PROFILE },
                    icon = { Icon(Icons.Filled.Person, null) },
                    label = { Text("Profile") }
                )
            }
        }
    ) { padding ->
        Box(Modifier.padding(padding).fillMaxSize()) {
            when (tab) {
                CustomerTab.BOOKINGS -> BookingsTab(viewModel, onOpenBooking)
                CustomerTab.NOTIFICATIONS -> NotificationsTab(viewModel)
                CustomerTab.PROFILE -> ProfileTab(onLogout = { viewModel.logout(onLogout) })
            }
        }
    }
}

@Composable
private fun BookingsTab(viewModel: CustomerViewModel, onOpenBooking: (String) -> Unit) {
    val state by viewModel.bookingsState.collectAsState()

    LaunchedEffect(Unit) { viewModel.loadBookings() }

    when {
        state.loading -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { CircularProgressIndicator() }
        state.bookings.isEmpty() -> EmptyState("No moves booked yet. Tap \"New move\" to get started.", Modifier.fillMaxSize())
        else -> LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            items(state.bookings) { booking -> BookingCard(booking, onClick = { onOpenBooking(booking.id) }) }
        }
    }
}

@Composable
private fun BookingCard(booking: Booking, onClick: () -> Unit) {
    Card(modifier = Modifier.fillMaxWidth(), onClick = onClick) {
        Column(Modifier.padding(14.dp)) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Text(booking.pickupAddress.city + " → " + booking.dropAddress.city, fontWeight = FontWeight.SemiBold)
                StatusChip(booking.status)
            }
            Spacer(Modifier.height(6.dp))
            Text("Move date: ${booking.moveDate.take(10)}", style = MaterialTheme.typography.bodyMedium)
            if (booking.finalPrice > 0) {
                Text("Final price: ₹${booking.finalPrice.toInt()}", style = MaterialTheme.typography.bodyMedium)
            } else if (booking.estimatedPrice > 0) {
                Text("Estimate: ₹${booking.estimatedPrice.toInt()}", style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
}

@Composable
private fun NotificationsTab(viewModel: CustomerViewModel) {
    val state by viewModel.notificationsState.collectAsState()

    Column(Modifier.fillMaxSize()) {
        Row(Modifier.fillMaxWidth().padding(16.dp, 16.dp, 16.dp, 0.dp), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("Notifications", style = MaterialTheme.typography.titleLarge)
            TextButton(onClick = { viewModel.markAllNotificationsRead() }) { Text("Mark all read") }
        }
        when {
            state.loading -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { CircularProgressIndicator() }
            state.notifications.isEmpty() -> EmptyState("You're all caught up.", Modifier.fillMaxSize())
            else -> LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(state.notifications) { NotificationRow(it) }
            }
        }
    }
}

@Composable
private fun NotificationRow(n: AppNotification) {
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(12.dp)) {
            Text(n.title, fontWeight = if (n.isRead) FontWeight.Normal else FontWeight.Bold)
            Text(n.message, style = MaterialTheme.typography.bodyMedium)
        }
    }
}

@Composable
private fun ProfileTab(onLogout: () -> Unit) {
    Column(Modifier.fillMaxSize().padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Spacer(Modifier.height(32.dp))
        Icon(Icons.Filled.Person, contentDescription = null, modifier = Modifier.size(72.dp), tint = MaterialTheme.colorScheme.primary)
        Spacer(Modifier.height(24.dp))
        Button(onClick = onLogout, modifier = Modifier.fillMaxWidth()) { Text("Log out") }
    }
}
