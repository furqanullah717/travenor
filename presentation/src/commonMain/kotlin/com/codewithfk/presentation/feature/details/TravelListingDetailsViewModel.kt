package com.codewithfk.presentation.feature.details

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.codewithfk.domain.usecase.GetAllListingUseCase
import com.codewithfk.presentation.feature.listings.TravelListingUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class TravelListingDetailsViewModel(
    val getAllListingUseCase: GetAllListingUseCase,
    val itemID: String
) : ViewModel() {

    private val _uiState = MutableStateFlow(TravelListingDetailsUiState())
    val state = _uiState.asStateFlow()

    init {
        println("TravelListingDetailsViewModel: Item ID in Details ViewModel: $itemID")
    }

}