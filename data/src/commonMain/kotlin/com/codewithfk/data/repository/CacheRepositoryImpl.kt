package com.codewithfk.data.repository

import com.codewithfk.data.datasource.CacheDataSource
import com.codewithfk.domain.repository.CacheRepository

class CacheRepositoryImpl(private val cacheDataSource: CacheDataSource) : CacheRepository{
    override suspend fun getAuthToken(): String? {
        return cacheDataSource.getAuthToken()
    }
}