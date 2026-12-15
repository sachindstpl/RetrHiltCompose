package com.example.retrhiltcompose.data.model


import com.google.gson.annotations.SerializedName

data class UsersItemDto(
    @SerializedName("address")
    val address: AddressDto,
    @SerializedName("email")
    val email: String,
    @SerializedName("id")
    val id: Int,
    @SerializedName("name")
    val name: NameDto,
    @SerializedName("password")
    val password: String,
    @SerializedName("phone")
    val phone: String,
    @SerializedName("username")
    val username: String,
    @SerializedName("__v")
    val v: Int
)