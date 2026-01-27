package com.codewithfk.domain.repository

import com.codewithfk.domain.model.BookingAvailability

interface BookingRepository {
    suspend fun checkAvailability(
        listingId: String,
        tripDateID: String,
        numberOfGuests: Int
    ): Result<BookingAvailability>
}