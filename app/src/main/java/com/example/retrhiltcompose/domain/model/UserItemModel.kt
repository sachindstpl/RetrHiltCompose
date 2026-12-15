package com.example.retrhiltcompose.domain.model

data class UserItemModel(
    val address: AddressModel? = null,
    val email: String = "",
    val id: Int = 0,
    val name: NameModel? = null,
    val password: String = "",
    val phone: String = "",
    val username: String = "",
    val v: Int = 0
)
