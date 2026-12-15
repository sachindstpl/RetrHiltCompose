package com.example.retrhiltcompose.data.model


import com.google.gson.annotations.SerializedName

data class GeolocationDto(
    @SerializedName("lat")
    val lat: String,
    @SerializedName("long")
    val long: String
)