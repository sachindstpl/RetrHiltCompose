package com.example.retrhiltcompose.data.repository

import com.example.retrhiltcompose.data.datasource.local.dao.UserDao
import com.example.retrhiltcompose.data.datasource.network.UserApi
import com.example.retrhiltcompose.data.mapper.toDomain
import com.example.retrhiltcompose.data.mapper.toEntity
import com.example.retrhiltcompose.domain.UserRepository
import com.example.retrhiltcompose.domain.model.UserItemModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class UserRepositoryImpl @Inject constructor(
    val userApi: UserApi,
    val userDao: UserDao
): UserRepository {
    override suspend fun getUsers(): Flow<List<UserItemModel>> {
        val user = userApi.getUserList().map {
            it.toDomain()
        }

        userDao.insertUserList(user.map { item ->
            item.toEntity()
        })

        return flow {
            emit(user)
        }
    }

    override fun observerUserFromDB(): Flow<List<UserItemModel>> {
        return userDao.loadUsersFromDB().map { list ->
            list.map { it.toDomain() }
        }
    }

    override suspend fun updateUser(userItemModel: UserItemModel) {
       userDao.updateUser(userItemModel.toEntity())
    }
}