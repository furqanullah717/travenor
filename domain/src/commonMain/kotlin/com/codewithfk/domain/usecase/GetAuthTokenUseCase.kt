package com.codewithfk.domain.usecase

import com.codewithfk.domain.repository.CacheRepository

class GetAuthTokenUseCase(private val repository: CacheRepository) {
    suspend fun execute(): String? {
        return repository.getAuthToken()
    }
}