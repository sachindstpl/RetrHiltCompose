package com.example.retrhiltcompose.domain

import com.example.retrhiltcompose.domain.model.UserItemModel
import kotlinx.coroutines.flow.Flow

interface UserRepository {
    suspend fun getUsers(): Flow<List<UserItemModel>>
    fun observerUserFromDB(): Flow<List<UserItemModel>>

    suspend fun updateUser(userItemModel: UserItemModel)
}