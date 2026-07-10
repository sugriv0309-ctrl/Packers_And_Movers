package com.packersmovers.app.ui.mover

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.packersmovers.app.data.remote.ApiResult
import com.packersmovers.app.data.remote.dto.*
import com.packersmovers.app.data.repository.AuthRepository
import com.packersmovers.app.data.repository.MoverRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class MoverJobsState(
    val loading: Boolean = true,
    val error: String? = null,
    val availableJobs: List<Booking> = emptyList(),
    val activeJobs: List<Booking> = emptyList(),
    val jobHistory: List<Booking> = emptyList(),
    val earnings: EarningsSummary? = null
)

data class MoverProfileState(
    val loading: Boolean = true,
    val profile: MoverProfileDto? = null,
    val saving: Boolean = false,
    val error: String? = null,
    val saved: Boolean = false
)

data class QuoteSubmitState(
    val submitting: Boolean = false,
    val error: String? = null,
    val submitted: Boolean = false
)

@HiltViewModel
class MoverViewModel @Inject constructor(
    private val repo: MoverRepository,
    private val authRepo: AuthRepository
) : ViewModel() {

    private val _jobsState = MutableStateFlow(MoverJobsState())
    val jobsState: StateFlow<MoverJobsState> = _jobsState.asStateFlow()

    private val _profileState = MutableStateFlow(MoverProfileState())
    val profileState: StateFlow<MoverProfileState> = _profileState.asStateFlow()

    private val _quoteState = MutableStateFlow(QuoteSubmitState())
    val quoteState: StateFlow<QuoteSubmitState> = _quoteState.asStateFlow()

    init {
        loadAvailableJobs()
    }

    fun loadAvailableJobs() {
        viewModelScope.launch {
            _jobsState.value = _jobsState.value.copy(loading = true, error = null)
            when (val result = repo.getAvailableJobs()) {
                is ApiResult.Success -> _jobsState.value = _jobsState.value.copy(loading = false, availableJobs = result.data.data)
                is ApiResult.Error -> _jobsState.value = _jobsState.value.copy(loading = false, error = result.message)
            }
        }
    }

    fun loadActiveJobs() {
        viewModelScope.launch {
            _jobsState.value = _jobsState.value.copy(loading = true)
            when (val result = repo.getActiveJobs()) {
                is ApiResult.Success -> _jobsState.value = _jobsState.value.copy(loading = false, activeJobs = result.data.data)
                is ApiResult.Error -> _jobsState.value = _jobsState.value.copy(loading = false, error = result.message)
            }
        }
    }

    fun loadJobHistory() {
        viewModelScope.launch {
            _jobsState.value = _jobsState.value.copy(loading = true)
            when (val result = repo.getJobHistory()) {
                is ApiResult.Success -> _jobsState.value = _jobsState.value.copy(loading = false, jobHistory = result.data.data, earnings = result.data.earnings)
                is ApiResult.Error -> _jobsState.value = _jobsState.value.copy(loading = false, error = result.message)
            }
        }
    }

    fun submitQuote(bookingId: String, price: Double, vehicleType: String, hours: Double?, notes: String?) {
        viewModelScope.launch {
            _quoteState.value = QuoteSubmitState(submitting = true)
            when (val result = repo.submitQuote(bookingId, price, vehicleType, hours, notes)) {
                is ApiResult.Success -> {
                    _quoteState.value = QuoteSubmitState(submitted = true)
                    loadAvailableJobs()
                }
                is ApiResult.Error -> _quoteState.value = QuoteSubmitState(error = result.message)
            }
        }
    }

    fun resetQuoteState() { _quoteState.value = QuoteSubmitState() }

    fun updateJobStatus(bookingId: String, status: String, note: String? = null) {
        viewModelScope.launch {
            when (repo.updateBookingStatus(bookingId, status, note)) {
                is ApiResult.Success -> loadActiveJobs()
                is ApiResult.Error -> { /* surfaced via jobsState.error on next load if needed */ }
            }
        }
    }

    fun updateLocation(bookingId: String, lat: Double, lng: Double) {
        viewModelScope.launch { repo.updateTracking(bookingId, lat, lng) }
    }

    fun loadProfile() {
        viewModelScope.launch {
            _profileState.value = _profileState.value.copy(loading = true)
            when (val result = authRepo.getMe()) {
                is ApiResult.Success -> _profileState.value = _profileState.value.copy(loading = false, profile = result.data.moverProfile)
                is ApiResult.Error -> _profileState.value = _profileState.value.copy(loading = false, error = result.message)
            }
        }
    }

    fun saveProfile(body: UpdateMoverProfileRequest) {
        viewModelScope.launch {
            _profileState.value = _profileState.value.copy(saving = true, error = null, saved = false)
            when (val result = repo.updateProfile(body)) {
                is ApiResult.Success -> _profileState.value = _profileState.value.copy(saving = false, profile = result.data.data, saved = true)
                is ApiResult.Error -> _profileState.value = _profileState.value.copy(saving = false, error = result.message)
            }
        }
    }

    fun toggleAvailability(isAvailable: Boolean) {
        saveProfile(UpdateMoverProfileRequest(isAvailable = isAvailable))
    }

    fun logout(onDone: () -> Unit) {
        viewModelScope.launch { authRepo.logout(); onDone() }
    }
}
