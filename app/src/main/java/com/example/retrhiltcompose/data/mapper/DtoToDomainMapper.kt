package com.example.retrhiltcompose.data.mapper

import com.example.retrhiltcompose.data.model.AddressDto
import com.example.retrhiltcompose.data.model.GeolocationDto
import com.example.retrhiltcompose.data.model.NameDto
import com.example.retrhiltcompose.data.model.UsersItemDto
import com.example.retrhiltcompose.domain.model.AddressModel
import com.example.retrhiltcompose.domain.model.GeolocationModel
import com.example.retrhiltcompose.domain.model.NameModel
import com.example.retrhiltcompose.domain.model.UserItemModel

fun UsersItemDto.toDomain(): UserItemModel {
    return UserItemModel(
        address = this.address.toDomain(),
        email = this.email,
        id = this.id,
        name = this.name.toDomain(),
        password = this.password,
        phone = this.phone,
        username = this.username,
        v = this.v
    )
}


fun AddressDto.toDomain(): AddressModel {
    return AddressModel(
        city = this.city,
        geolocation = this.geolocation.toDomain(),
        number = this.number,
        street = this.street,
        zipcode = this.zipcode
    )
}

fun GeolocationDto.toDomain(): GeolocationModel {
    return GeolocationModel(
        lat = this.lat,
        long = this.long
    )
}

fun NameDto.toDomain(): NameModel {
    return NameModel(
        firstname = this.firstname,
        lastname = this.lastname
    )
}