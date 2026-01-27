package com.codewithfk.data.repository

import com.codewithfk.data.datasource.RemoteDataSource
import com.codewithfk.data.mappers.PriceCalculationMapper
import com.codewithfk.data.model.request.CheckAvailabilityRequest
import com.codewithfk.domain.model.BookingAvailability
import com.codewithfk.domain.repository.BookingRepository

class BookingRepositoryImpl(private val remoteDataSource: RemoteDataSource) : BookingRepository {
    override suspend fun checkAvailability(
        listingId: String,
        tripDateID: String,
        numberOfGuests: Int
    ): Result<BookingAvailability> {

        val result = remoteDataSource.checkBookingAvailability(
            CheckAvailabilityRequest(
                listingId = listingId,
                tripDateId = tripDateID,
                numberOfGuests = numberOfGuests
            )
        )
        if (result.isSuccess) {
            val response = result.getOrNull()!!
            return Result.success(
                BookingAvailability(
                    available = response.available,
                    priceCalculation = PriceCalculationMapper.toDomain(response.priceCalculation),
                    reason = response.reason
                )
            )
        } else {
            return Result.failure(result.exceptionOrNull()!!)
        }

    }
}