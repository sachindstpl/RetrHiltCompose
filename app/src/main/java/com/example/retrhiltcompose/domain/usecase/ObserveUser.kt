package com.example.retrhiltcompose.domain.usecase

import com.example.retrhiltcompose.domain.UserRepository
import com.example.retrhiltcompose.domain.model.UserItemModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.Flow

class ObserveUser @Inject constructor (
    val repository: UserRepository
) {
    operator fun invoke(): Flow<List<UserItemModel>> {
        return repository.observerUserFromDB()
    }
}