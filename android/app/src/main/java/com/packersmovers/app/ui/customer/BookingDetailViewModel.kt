package com.packersmovers.app.ui.customer

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.packersmovers.app.data.remote.ApiResult
import com.packersmovers.app.data.remote.dto.Booking
import com.packersmovers.app.data.remote.dto.Quote
import com.packersmovers.app.data.repository.BookingRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class BookingDetailState(
    val loading: Boolean = true,
    val error: String? = null,
    val actionError: String? = null,
    val actionLoading: Boolean = false,
    val booking: Booking? = null,
    val quotes: List<Quote> = emptyList(),
    val paymentInitiated: Boolean = false,
    val reviewSubmitted: Boolean = false
)

@HiltViewModel
class BookingDetailViewModel @Inject constructor(
    private val repo: BookingRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    val bookingId: String = checkNotNull(savedStateHandle["bookingId"])

    private val _state = MutableStateFlow(BookingDetailState())
    val state: StateFlow<BookingDetailState> = _state.asStateFlow()

    init {
        load()
    }

    fun load() {
        viewModelScope.launch {
            _state.value = _state.value.copy(loading = true, error = null)
            when (val result = repo.getBookingById(bookingId)) {
                is ApiResult.Success -> _state.value = _state.value.copy(
                    loading = false,
                    booking = result.data.data?.booking,
                    quotes = result.data.data?.quotes ?: emptyList()
                )
                is ApiResult.Error -> _state.value = _state.value.copy(loading = false, error = result.message)
            }
        }
    }

    fun acceptQuote(quoteId: String) {
        viewModelScope.launch {
            _state.value = _state.value.copy(actionLoading = true, actionError = null)
            when (val result = repo.acceptQuote(quoteId)) {
                is ApiResult.Success -> {
                    _state.value = _state.value.copy(actionLoading = false)
                    load()
                }
                is ApiResult.Error -> _state.value = _state.value.copy(actionLoading = false, actionError = result.message)
            }
        }
    }

    fun cancelBooking(reason: String?) {
        viewModelScope.launch {
            _state.value = _state.value.copy(actionLoading = true, actionError = null)
            when (val result = repo.cancelBooking(bookingId, reason)) {
                is ApiResult.Success -> {
                    _state.value = _state.value.copy(actionLoading = false)
                    load()
                }
                is ApiResult.Error -> _state.value = _state.value.copy(actionLoading = false, actionError = result.message)
            }
        }
    }

    fun initiatePayment(method: String) {
        viewModelScope.launch {
            _state.value = _state.value.copy(actionLoading = true, actionError = null)
            when (val result = repo.initiatePayment(bookingId, method)) {
                is ApiResult.Success -> _state.value = _state.value.copy(actionLoading = false, paymentInitiated = true)
                is ApiResult.Error -> _state.value = _state.value.copy(actionLoading = false, actionError = result.message)
            }
        }
    }

    fun submitReview(rating: Int, comment: String?) {
        viewModelScope.launch {
            _state.value = _state.value.copy(actionLoading = true, actionError = null)
            when (val result = repo.createReview(bookingId, rating, comment)) {
                is ApiResult.Success -> _state.value = _state.value.copy(actionLoading = false, reviewSubmitted = true)
                is ApiResult.Error -> _state.value = _state.value.copy(actionLoading = false, actionError = result.message)
            }
        }
    }
}
