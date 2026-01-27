package com.codewithfk.presentation.feature.checkout

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.codewithfk.domain.usecase.CheckAvailabilityUseCase
import com.codewithfk.domain.usecase.GetListingByIdUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class CheckoutViewModel(
    val itemID: String, val getListingByIdUseCase: GetListingByIdUseCase,
    private val checkAvailabilityUseCase: CheckAvailabilityUseCase
) :
    ViewModel() {

    private val _uiState = MutableStateFlow<CheckoutUiState>(CheckoutUiState())
    val uiState = _uiState.asStateFlow()

    init {
        getListingDetails()
    }

    fun getListingDetails() {
        viewModelScope.launch {
            _uiState.value = uiState.value.copy(isLoading = true)
            val item = getListingByIdUseCase.execute(itemID)
            if (item == null) {
                _uiState.value = uiState.value.copy(
                    isLoading = false,
                    errorMessage = "Failed to load item details"
                )
            } else {
                _uiState.value = uiState.value.copy(
                    isLoading = false,
                    listing = item
                )
            }
        }
    }

    fun selectTripDate(tripDateId: String) {
        _uiState.value = uiState.value.copy(selectedTripDateId = tripDateId)
        checkAvailability()
    }

    fun addGuest() {
        if (_uiState.value.numberOfGuests < 10) {
            _uiState.value = uiState.value.copy(numberOfGuests = uiState.value.numberOfGuests + 1)
        }
        checkAvailability()
    }

    fun removeGuest() {
        if (_uiState.value.numberOfGuests > 1) {
            _uiState.value = uiState.value.copy(numberOfGuests = uiState.value.numberOfGuests - 1)
        }
        checkAvailability()
    }


    fun checkAvailability() {
        val listing = uiState.value.listing
        val tripDateId = uiState.value.selectedTripDateId
        val numberOfGuests = uiState.value.numberOfGuests

        if (listing == null || tripDateId == null) {
            _uiState.value = uiState.value.copy(
                availabilityErrorMessage = "Please select a trip date",
                bookingAvailability = null
            )
            return
        }

        viewModelScope.launch {
            _uiState.value = uiState.value.copy(
                isCheckingAvailability = true,
                availabilityErrorMessage = null,
                bookingAvailability = null
            )

            val availability = checkAvailabilityUseCase.execute(
                listingId = listing.id,
                tripDateId = tripDateId,
                noOfPeople = numberOfGuests
            )

            if (availability == null) {
                _uiState.value = uiState.value.copy(
                    isCheckingAvailability = false,
                    availabilityErrorMessage = "Failed to check availability",
                    bookingAvailability = null
                )
            } else {
                _uiState.value = uiState.value.copy(
                    isCheckingAvailability = false,
                    availabilityErrorMessage = null,
                    bookingAvailability = availability
                )
            }
        }
    }

}