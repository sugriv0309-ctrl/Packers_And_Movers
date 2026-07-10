package com.packersmovers.app.ui.customer

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.packersmovers.app.data.remote.ApiResult
import com.packersmovers.app.data.remote.dto.*
import com.packersmovers.app.data.repository.AuthRepository
import com.packersmovers.app.data.repository.BookingRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class CustomerBookingsState(
    val loading: Boolean = true,
    val error: String? = null,
    val bookings: List<Booking> = emptyList()
)

data class NewBookingState(
    val submitting: Boolean = false,
    val error: String? = null,
    val createdBookingId: String? = null
)

data class NotificationsState(
    val loading: Boolean = true,
    val notifications: List<AppNotification> = emptyList()
)

@HiltViewModel
class CustomerViewModel @Inject constructor(
    private val bookingRepo: BookingRepository,
    private val authRepo: AuthRepository
) : ViewModel() {

    private val _bookingsState = MutableStateFlow(CustomerBookingsState())
    val bookingsState: StateFlow<CustomerBookingsState> = _bookingsState.asStateFlow()

    private val _newBookingState = MutableStateFlow(NewBookingState())
    val newBookingState: StateFlow<NewBookingState> = _newBookingState.asStateFlow()

    private val _notificationsState = MutableStateFlow(NotificationsState())
    val notificationsState: StateFlow<NotificationsState> = _notificationsState.asStateFlow()

    init {
        loadBookings()
    }

    fun loadBookings() {
        viewModelScope.launch {
            _bookingsState.value = _bookingsState.value.copy(loading = true, error = null)
            when (val result = bookingRepo.getMyBookings()) {
                is ApiResult.Success -> _bookingsState.value = CustomerBookingsState(loading = false, bookings = result.data.data)
                is ApiResult.Error -> _bookingsState.value = CustomerBookingsState(loading = false, error = result.message)
            }
        }
    }

    fun createBooking(
        pickup: AddressInput,
        drop: AddressInput,
        moveDateIso: String,
        homeSize: String,
        packingType: String,
        inventory: List<InventoryItemInput>,
        services: AdditionalServicesInput
    ) {
        viewModelScope.launch {
            _newBookingState.value = NewBookingState(submitting = true)
            val body = CreateBookingRequest(pickup, drop, moveDateIso, homeSize, packingType, inventory, services)
            when (val result = bookingRepo.createBooking(body)) {
                is ApiResult.Success -> {
                    _newBookingState.value = NewBookingState(submitting = false, createdBookingId = result.data.data?.id)
                    loadBookings()
                }
                is ApiResult.Error -> _newBookingState.value = NewBookingState(submitting = false, error = result.message)
            }
        }
    }

    fun resetNewBookingState() {
        _newBookingState.value = NewBookingState()
    }

    fun loadNotifications() {
        viewModelScope.launch {
            _notificationsState.value = _notificationsState.value.copy(loading = true)
            when (val result = bookingRepo.getNotifications()) {
                is ApiResult.Success -> _notificationsState.value = NotificationsState(loading = false, notifications = result.data.data)
                is ApiResult.Error -> _notificationsState.value = NotificationsState(loading = false)
            }
        }
    }

    fun markAllNotificationsRead() {
        viewModelScope.launch {
            bookingRepo.markAllNotificationsRead()
            loadNotifications()
        }
    }

    fun logout(onDone: () -> Unit) {
        viewModelScope.launch {
            authRepo.logout()
            onDone()
        }
    }
}
