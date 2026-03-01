package com.codewithfk.travenor.cache

import com.codewithfk.data.datasource.CacheDataSource

class InMemoryCacheSource : CacheDataSource {
    private val cache = mutableMapOf<String, String>()

    override suspend fun saveAuthToken(token: String) {
        cache["auth_token"] = token
    }

    override suspend fun getAuthToken(): String? {
        return cache["auth_token"]
    }
}