package com.codewithfk.domain.repository

interface CacheRepository {
    suspend fun getAuthToken(): String?
}