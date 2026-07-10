package com.packersmovers.app.ui.mover

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.LocalShipping
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.packersmovers.app.data.remote.dto.Booking
import com.packersmovers.app.data.remote.dto.VehicleInput
import com.packersmovers.app.data.remote.dto.customerPhone
import com.packersmovers.app.ui.common.EmptyState
import com.packersmovers.app.ui.common.PrimaryButton
import com.packersmovers.app.ui.common.StatusChip

private enum class MoverTab(val label: String) { AVAILABLE("Available"), ACTIVE("Active"), HISTORY("History"), PROFILE("Profile") }

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MoverHomeScreen(
    onLogout: () -> Unit,
    viewModel: MoverViewModel = hiltViewModel()
) {
    var tab by remember { mutableStateOf(MoverTab.AVAILABLE) }

    Scaffold(
        topBar = { TopAppBar(title = { Text("MoveEasy Partner") }) },
        bottomBar = {
            NavigationBar {
                NavigationBarItem(selected = tab == MoverTab.AVAILABLE, onClick = { tab = MoverTab.AVAILABLE; viewModel.loadAvailableJobs() }, icon = { Icon(Icons.Filled.LocalShipping, null) }, label = { Text("Available") })
                NavigationBarItem(selected = tab == MoverTab.ACTIVE, onClick = { tab = MoverTab.ACTIVE; viewModel.loadActiveJobs() }, icon = { Icon(Icons.Filled.CheckCircle, null) }, label = { Text("Active") })
                NavigationBarItem(selected = tab == MoverTab.HISTORY, onClick = { tab = MoverTab.HISTORY; viewModel.loadJobHistory() }, icon = { Icon(Icons.Filled.History, null) }, label = { Text("History") })
                NavigationBarItem(selected = tab == MoverTab.PROFILE, onClick = { tab = MoverTab.PROFILE; viewModel.loadProfile() }, icon = { Icon(Icons.Filled.Person, null) }, label = { Text("Profile") })
            }
        }
    ) { padding ->
        Box(Modifier.padding(padding).fillMaxSize()) {
            when (tab) {
                MoverTab.AVAILABLE -> AvailableJobsTab(viewModel)
                MoverTab.ACTIVE -> ActiveJobsTab(viewModel)
                MoverTab.HISTORY -> HistoryTab(viewModel)
                MoverTab.PROFILE -> MoverProfileTab(viewModel, onLogout = { viewModel.logout(onLogout) })
            }
        }
    }
}

@Composable
private fun AvailableJobsTab(viewModel: MoverViewModel) {
    val state by viewModel.jobsState.collectAsState()
    var quoteJob by remember { mutableStateOf<Booking?>(null) }

    LaunchedEffect(Unit) { viewModel.loadAvailableJobs() }

    when {
        state.loading -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { CircularProgressIndicator() }
        state.availableJobs.isEmpty() -> EmptyState("No open job requests near you right now.", Modifier.fillMaxSize())
        else -> LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            items(state.availableJobs) { job ->
                Card(Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(14.dp)) {
                        Text(job.pickupAddress.city + " → " + job.dropAddress.city, fontWeight = FontWeight.SemiBold)
                        Text("Move date: ${job.moveDate.take(10)} · ${job.homeSize.replace('_', ' ')}", style = MaterialTheme.typography.bodyMedium)
                        Spacer(Modifier.height(8.dp))
                        PrimaryButton(text = "Submit a quote") { quoteJob = job }
                    }
                }
            }
        }
    }

    quoteJob?.let { job ->
        SubmitQuoteDialog(job = job, viewModel = viewModel, onDismiss = { quoteJob = null })
    }
}

@Composable
private fun SubmitQuoteDialog(job: Booking, viewModel: MoverViewModel, onDismiss: () -> Unit) {
    var price by remember { mutableStateOf("") }
    var vehicleType by remember { mutableStateOf("mini_truck") }
    var notes by remember { mutableStateOf("") }
    val quoteState by viewModel.quoteState.collectAsState()

    LaunchedEffect(quoteState.submitted) {
        if (quoteState.submitted) {
            viewModel.resetQuoteState()
            onDismiss()
        }
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Quote for ${job.pickupAddress.city} → ${job.dropAddress.city}") },
        text = {
            Column {
                OutlinedTextField(value = price, onValueChange = { price = it }, label = { Text("Price (₹)") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number), modifier = Modifier.fillMaxWidth())
                Spacer(Modifier.height(8.dp))
                OutlinedTextField(value = vehicleType, onValueChange = { vehicleType = it }, label = { Text("Vehicle type") }, modifier = Modifier.fillMaxWidth())
                Spacer(Modifier.height(8.dp))
                OutlinedTextField(value = notes, onValueChange = { notes = it }, label = { Text("Notes (optional)") }, modifier = Modifier.fillMaxWidth())
                quoteState.error?.let { Text(it, color = MaterialTheme.colorScheme.error) }
            }
        },
        confirmButton = {
            TextButton(onClick = {
                val p = price.toDoubleOrNull()
                if (p != null) viewModel.submitQuote(job.id, p, vehicleType, null, notes.ifBlank { null })
            }, enabled = !quoteState.submitting) { Text(if (quoteState.submitting) "Sending…" else "Send quote") }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Cancel") } }
    )
}

@Composable
private fun ActiveJobsTab(viewModel: MoverViewModel) {
    val state by viewModel.jobsState.collectAsState()

    LaunchedEffect(Unit) { viewModel.loadActiveJobs() }

    when {
        state.loading -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { CircularProgressIndicator() }
        state.activeJobs.isEmpty() -> EmptyState("No active jobs. Accepted quotes will show up here.", Modifier.fillMaxSize())
        else -> LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            items(state.activeJobs) { job -> ActiveJobCard(job, viewModel) }
        }
    }
}

@Composable
private fun ActiveJobCard(job: Booking, viewModel: MoverViewModel) {
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(14.dp)) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text(job.pickupAddress.city + " → " + job.dropAddress.city, fontWeight = FontWeight.SemiBold)
                StatusChip(job.status)
            }
            Text(job.customerPhone() ?: "", style = MaterialTheme.typography.bodyMedium)
            Spacer(Modifier.height(10.dp))
            com.packersmovers.app.ui.common.DocumentDownloadRow(
                bookingId = job.id,
                docs = listOf("consignment-note" to "Consignment Note", "packing-list" to "Packing List")
            )
            Spacer(Modifier.height(10.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                when (job.status) {
                    "mover_assigned" -> OutlinedButton(onClick = { viewModel.updateJobStatus(job.id, "packing_in_progress") }) { Text("Start packing") }
                    "packing_in_progress" -> OutlinedButton(onClick = { viewModel.updateJobStatus(job.id, "in_transit") }) { Text("Start transit") }
                    "in_transit" -> OutlinedButton(onClick = { viewModel.updateJobStatus(job.id, "delivered") }) { Text("Mark delivered") }
                    "delivered" -> OutlinedButton(onClick = { viewModel.updateJobStatus(job.id, "completed") }) { Text("Mark completed") }
                }
            }
        }
    }
}

@Composable
private fun HistoryTab(viewModel: MoverViewModel) {
    val state by viewModel.jobsState.collectAsState()
    LaunchedEffect(Unit) { viewModel.loadJobHistory() }

    Column(Modifier.fillMaxSize()) {
        state.earnings?.let {
            Card(Modifier.fillMaxWidth().padding(16.dp)) {
                Row(Modifier.padding(14.dp).fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Column { Text("Wallet balance"); Text("₹${it.walletBalance.toInt()}", fontWeight = FontWeight.Bold) }
                    Column { Text("Jobs completed"); Text("${it.totalJobsCompleted}", fontWeight = FontWeight.Bold) }
                }
            }
        }
        when {
            state.loading -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { CircularProgressIndicator() }
            state.jobHistory.isEmpty() -> EmptyState("Completed jobs will appear here.", Modifier.fillMaxSize())
            else -> LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                items(state.jobHistory) { job ->
                    Card(Modifier.fillMaxWidth()) {
                        Column(Modifier.padding(12.dp)) {
                            Text(job.pickupAddress.city + " → " + job.dropAddress.city, fontWeight = FontWeight.SemiBold)
                            Text("₹${job.finalPrice.toInt()} · ${job.status}", style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun MoverProfileTab(viewModel: MoverViewModel, onLogout: () -> Unit) {
    val state by viewModel.profileState.collectAsState()
    LaunchedEffect(Unit) { viewModel.loadProfile() }

    var companyName by remember { mutableStateOf("") }
    var gst by remember { mutableStateOf("") }

    LaunchedEffect(state.profile) {
        state.profile?.let {
            companyName = it.companyName ?: ""
            gst = it.gstNumber ?: ""
        }
    }

    Column(Modifier.fillMaxSize().padding(20.dp)) {
        Text("Partner profile", style = MaterialTheme.typography.titleLarge)
        Spacer(Modifier.height(16.dp))
        state.profile?.let { profile ->
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Text("Available for jobs")
                Switch(checked = profile.isAvailable ?: false, onCheckedChange = { viewModel.toggleAvailability(it) })
            }
            Spacer(Modifier.height(4.dp))
            Text("Verification: ${profile.verification?.status ?: "pending"}", style = MaterialTheme.typography.bodyMedium)
            Spacer(Modifier.height(16.dp))
        }
        OutlinedTextField(value = companyName, onValueChange = { companyName = it }, label = { Text("Company name") }, modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(value = gst, onValueChange = { gst = it }, label = { Text("GST number") }, modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(12.dp))
        PrimaryButton(text = "Save profile", loading = state.saving) {
            viewModel.saveProfile(com.packersmovers.app.data.remote.dto.UpdateMoverProfileRequest(companyName = companyName, gstNumber = gst))
        }
        Spacer(Modifier.height(24.dp))
        Button(onClick = onLogout, modifier = Modifier.fillMaxWidth()) { Text("Log out") }
    }
}
