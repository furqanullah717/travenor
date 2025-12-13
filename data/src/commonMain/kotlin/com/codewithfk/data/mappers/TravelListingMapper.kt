package com.codewithfk.data.mappers

import com.codewithfk.data.model.TravelListingDto
import com.codewithfk.domain.model.TravelListing

object TravelListingMapper {

    fun toDomain(dto: TravelListingDto): TravelListing {
        return TravelListing(
            id = dto.id,
            title = dto.title,
            location = dto.location,
            images = dto.images,
            rating = dto.rating,
        )
    }

    fun toDomain(dtos: List<TravelListingDto>): List<TravelListing> {
        return dtos.map { toDomain(it) }
    }
}