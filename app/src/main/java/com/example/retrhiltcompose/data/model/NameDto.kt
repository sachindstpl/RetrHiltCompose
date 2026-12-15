package com.example.retrhiltcompose.data.model


import com.google.gson.annotations.SerializedName

data class NameDto(
    @SerializedName("firstname")
    val firstname: String,
    @SerializedName("lastname")
    val lastname: String
)