package com.codewithfk.data.datasource

import com.codewithfk.data.model.BookingAvailabilityDto
import com.codewithfk.data.model.BookingDto
import com.codewithfk.data.model.ListingResponse
import com.codewithfk.data.model.PaymentIntentDto
import com.codewithfk.data.model.PaymentIntentInfoRequest
import com.codewithfk.data.model.SignInResponse
import com.codewithfk.data.model.TravelListingDto
import com.codewithfk.data.model.request.BookingInfoRequest
import com.codewithfk.data.model.request.RegisterRequest
import com.codewithfk.data.model.request.SignInRequest
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.header
import io.ktor.client.request.post
import io.ktor.client.request.setBody

class RemoteDataSource(
    private val httpClient: HttpClient,
    private val baseUrl: String,
    private val cacheDataSource: CacheDataSource
) {
    private val BASE_URL = baseUrl
    private val SIGN_IN_ENDPOINT = "${BASE_URL}/auth/login"
    private val REGISTER_ENDPOINT = "${BASE_URL}/auth/register"
    private val LISTING_ENDPOINT = "${BASE_URL}/listings"
    private fun getListingByIDEndpoint(id: String) = "${BASE_URL}/listings/$id"
    suspend fun signIn(request: SignInRequest): Result<SignInResponse> {
        return try {
            val response = httpClient.post(urlString = SIGN_IN_ENDPOINT) {
                setBody(request)
            }
            Result.success(response.body())
        } catch (ex: Exception) {
            Result.failure(ex)
        }
    }

    suspend fun register(request: RegisterRequest): Result<SignInResponse> {
        return try {
            val response = httpClient.post(urlString = REGISTER_ENDPOINT) {
                setBody(request)
            }
            Result.success(response.body())
        } catch (ex: Exception) {
            Result.failure(ex)
        }
    }

    suspend fun getAllListing(): Result<ListingResponse> {
        return try {
            val response = httpClient.get(urlString = LISTING_ENDPOINT)
            Result.success(response.body())
        } catch (ex: Exception) {
            Result.failure(ex)
        }
    }

    suspend fun getListingByID(id: String): Result<TravelListingDto> {
        return try {
            val response = httpClient.get(urlString = getListingByIDEndpoint(id))
            Result.success(response.body())
        } catch (ex: Exception) {
            Result.failure(ex)
        }
    }

    suspend fun checkBookingAvailability(request: BookingInfoRequest): Result<BookingAvailabilityDto> {
        return try {
            val response = httpClient.post(urlString = "${BASE_URL}/bookings/check-availability") {
                setBody(request)
                header(
                    "Authorization", "Bearer ${cacheDataSource.getAuthToken()}"
                )
            }
            Result.success(response.body())
        } catch (ex: Exception) {
            Result.failure(ex)
        }
    }

    suspend fun createBooking(request: BookingInfoRequest): Result<BookingDto> {
        return try {
            val response = httpClient.post(urlString = "${BASE_URL}/bookings") {
                setBody(request)
                header(
                    "Authorization", "Bearer ${cacheDataSource.getAuthToken()}"
                )
            }
            Result.success(response.body())
        } catch (ex: Exception) {
            Result.failure(ex)
        }
    }

    suspend fun createPaymentIntent(intentInfoRequest: PaymentIntentInfoRequest): Result<PaymentIntentDto> {
        return try {
            val response = httpClient.post(urlString = "${BASE_URL}/payments/intent") {
                setBody(intentInfoRequest)
                header(
                    "Authorization", "Bearer ${cacheDataSource.getAuthToken()}"
                )
            }
            Result.success(response.body())
        } catch (ex: Exception) {
            Result.failure(ex)
        }
    }

    suspend fun getAllBookings(): Result<List<BookingDto>> {
        return try {
            val response = httpClient.get(urlString = "${BASE_URL}/bookings") {
                header("Authorization", "Bearer ${cacheDataSource.getAuthToken()}")
            }
            Result.success(response.body())
        } catch (ex: Exception) {
            Result.failure(ex)
        }
    }
}