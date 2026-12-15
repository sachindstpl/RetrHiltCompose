package com.example.retrhiltcompose.data.datasource.network

import com.example.retrhiltcompose.data.model.UsersItemDto
import retrofit2.http.GET

interface UserApi {
    @GET("users")
    suspend fun getUserList(): List<UsersItemDto>
}