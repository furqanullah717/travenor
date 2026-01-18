package com.codewithfk.domain.usecase

import com.codewithfk.domain.model.TravelListing
import com.codewithfk.domain.repository.ListingRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class GetListingByIdUseCase(private val repository: ListingRepository) {
    suspend fun execute(id: String): TravelListing? {
        val data = repository.getListingById(id)
        if (data.isSuccess) {
            return data.getOrNull()
        } else {
            return null
        }
    }
}