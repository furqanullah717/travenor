package com.codewithfk.data.model.request

import kotlinx.serialization.Serializable

@Serializable
data class CheckAvailabilityRequest(
    val listingId: String,
    val tripDateId: String? = null,
    val numberOfGuests: Int = 1,
    val specialRequests: String? = null
)
