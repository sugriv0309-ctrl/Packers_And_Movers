package com.packersmovers.app.ui.customer

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.packersmovers.app.data.remote.dto.AddressInput
import com.packersmovers.app.data.remote.dto.AdditionalServicesInput
import com.packersmovers.app.data.remote.dto.InventoryItemInput
import com.packersmovers.app.ui.common.ErrorBanner
import com.packersmovers.app.ui.common.PrimaryButton
import com.packersmovers.app.ui.common.SectionLabel
import java.text.SimpleDateFormat
import java.util.*

private val homeSizes = listOf(
    "few_items" to "A few items", "1_rk" to "1 RK", "1_bhk" to "1 BHK",
    "2_bhk" to "2 BHK", "3_bhk" to "3 BHK", "4_bhk_plus" to "4+ BHK", "office" to "Office"
)
private val packingTypes = listOf(
    "basic_loading" to "Basic loading & unloading only",
    "full_packing" to "Full packing (they pack, you unpack)",
    "packing_and_unpacking" to "Full packing & unpacking"
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NewBookingScreen(
    onBookingCreated: (String) -> Unit,
    onBack: () -> Unit,
    viewModel: CustomerViewModel = hiltViewModel()
) {
    var pickupLine by remember { mutableStateOf("") }
    var pickupCity by remember { mutableStateOf("") }
    var pickupFloor by remember { mutableStateOf("0") }
    var pickupLift by remember { mutableStateOf(false) }

    var dropLine by remember { mutableStateOf("") }
    var dropCity by remember { mutableStateOf("") }
    var dropFloor by remember { mutableStateOf("0") }
    var dropLift by remember { mutableStateOf(false) }

    var moveDateMillis by remember { mutableStateOf(System.currentTimeMillis() + 86_400_000L) }
    var homeSize by remember { mutableStateOf(homeSizes[2].first) }
    var packingType by remember { mutableStateOf(packingTypes[0].first) }

    var insurance by remember { mutableStateOf(false) }
    var vehicleTransport by remember { mutableStateOf(false) }
    var warehouseStorage by remember { mutableStateOf(false) }

    val newBookingState by viewModel.newBookingState.collectAsState()

    LaunchedEffect(newBookingState.createdBookingId) {
        newBookingState.createdBookingId?.let {
            onBookingCreated(it)
            viewModel.resetNewBookingState()
        }
    }

    Scaffold(topBar = {
        TopAppBar(title = { Text("Book a move") }, navigationIcon = {
            IconButton(onClick = onBack) { Text("←", style = MaterialTheme.typography.titleLarge) }
        })
    }) { padding ->
        Column(
            Modifier
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(20.dp)
        ) {
            SectionLabel("Pickup address")
            OutlinedTextField(value = pickupLine, onValueChange = { pickupLine = it }, label = { Text("Address line") }, modifier = Modifier.fillMaxWidth())
            Spacer(Modifier.height(8.dp))
            OutlinedTextField(value = pickupCity, onValueChange = { pickupCity = it }, label = { Text("City") }, modifier = Modifier.fillMaxWidth())
            Spacer(Modifier.height(8.dp))
            FloorAndLiftRow(pickupFloor, { pickupFloor = it }, pickupLift, { pickupLift = it })

            Spacer(Modifier.height(20.dp))
            SectionLabel("Drop address")
            OutlinedTextField(value = dropLine, onValueChange = { dropLine = it }, label = { Text("Address line") }, modifier = Modifier.fillMaxWidth())
            Spacer(Modifier.height(8.dp))
            OutlinedTextField(value = dropCity, onValueChange = { dropCity = it }, label = { Text("City") }, modifier = Modifier.fillMaxWidth())
            Spacer(Modifier.height(8.dp))
            FloorAndLiftRow(dropFloor, { dropFloor = it }, dropLift, { dropLift = it })

            Spacer(Modifier.height(20.dp))
            SectionLabel("Move date")
            val dateLabel = SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).format(Date(moveDateMillis))
            OutlinedButton(onClick = {
                moveDateMillis += 86_400_000L // simple +1 day stepper (swap for a DatePickerDialog in production)
            }, modifier = Modifier.fillMaxWidth()) {
                Text("Move date: $dateLabel (tap to advance)")
            }

            Spacer(Modifier.height(20.dp))
            SectionLabel("Home size")
            DropdownField(homeSizes, homeSize) { homeSize = it }

            Spacer(Modifier.height(20.dp))
            SectionLabel("Packing type")
            DropdownField(packingTypes, packingType) { packingType = it }

            Spacer(Modifier.height(20.dp))
            SectionLabel("Add-on services")
            CheckRow("Transit insurance", insurance) { insurance = it }
            CheckRow("Vehicle transport", vehicleTransport) { vehicleTransport = it }
            CheckRow("Warehouse storage", warehouseStorage) { warehouseStorage = it }

            Spacer(Modifier.height(16.dp))
            ErrorBanner(newBookingState.error)
            Spacer(Modifier.height(12.dp))
            PrimaryButton(text = "Request quotes", loading = newBookingState.submitting) {
                val iso = SimpleDateFormat("yyyy-MM-dd'T'00:00:00.000'Z'", Locale.US).format(Date(moveDateMillis))
                viewModel.createBooking(
                    pickup = AddressInput(pickupLine, pickupCity, floor = pickupFloor.toIntOrNull() ?: 0, hasLift = pickupLift),
                    drop = AddressInput(dropLine, dropCity, floor = dropFloor.toIntOrNull() ?: 0, hasLift = dropLift),
                    moveDateIso = iso,
                    homeSize = homeSize,
                    packingType = packingType,
                    inventory = emptyList<InventoryItemInput>(),
                    services = AdditionalServicesInput(insurance, vehicleTransport, warehouseStorage)
                )
            }
            Spacer(Modifier.height(24.dp))
        }
    }
}

@Composable
private fun FloorAndLiftRow(floor: String, onFloorChange: (String) -> Unit, lift: Boolean, onLiftChange: (Boolean) -> Unit) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        OutlinedTextField(
            value = floor,
            onValueChange = onFloorChange,
            label = { Text("Floor") },
            modifier = Modifier.width(110.dp)
        )
        Spacer(Modifier.width(12.dp))
        Checkbox(checked = lift, onCheckedChange = onLiftChange)
        Text("Lift available")
    }
}

@Composable
private fun CheckRow(label: String, checked: Boolean, onChange: (Boolean) -> Unit) {
    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
        Checkbox(checked = checked, onCheckedChange = onChange)
        Text(label)
    }
}

@Composable
private fun DropdownField(options: List<Pair<String, String>>, selected: String, onSelect: (String) -> Unit) {
    var expanded by remember { mutableStateOf(false) }
    val selectedLabel = options.firstOrNull { it.first == selected }?.second ?: options.first().second
    Box {
        OutlinedButton(onClick = { expanded = true }, modifier = Modifier.fillMaxWidth()) { Text(selectedLabel) }
        DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
            options.forEach { (value, label) ->
                DropdownMenuItem(text = { Text(label) }, onClick = { onSelect(value); expanded = false })
            }
        }
    }
}
