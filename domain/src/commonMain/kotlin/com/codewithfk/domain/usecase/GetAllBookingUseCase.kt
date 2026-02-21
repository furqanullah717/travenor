package com.codewithfk.domain.usecase

import com.codewithfk.domain.model.Booking
import com.codewithfk.domain.model.BookingAvailability
import com.codewithfk.domain.model.TravelListing
import com.codewithfk.domain.repository.BookingRepository
import com.codewithfk.domain.repository.ListingRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class GetAllBookingUseCase(private val repository: BookingRepository) {
    suspend fun execute(): List<Booking>? {
        val data = repository.getBookings()
        if (data.isSuccess) {
            return data.getOrNull()
        } else {
            return null
        }
    }
}