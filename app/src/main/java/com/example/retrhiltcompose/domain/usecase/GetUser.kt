package com.example.retrhiltcompose.domain.usecase

import com.example.retrhiltcompose.domain.UserRepository
import com.example.retrhiltcompose.domain.model.UserItemModel
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetUser @Inject constructor(
   val repository: UserRepository
) {
    suspend operator fun invoke(): Flow<List<UserItemModel>> {
        return repository.getUsers()
    }
}