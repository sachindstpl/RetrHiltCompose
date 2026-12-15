package com.example.retrhiltcompose.domain.model


data class AddressModel(
    val city: String,
    val geolocation: GeolocationModel,
    val number: Int,
    val street: String,
    val zipcode: String
)