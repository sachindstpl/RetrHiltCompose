package com.example.retrhiltcompose.data.mapper

import com.example.retrhiltcompose.data.datasource.local.entity.UserEntity
import com.example.retrhiltcompose.domain.model.UserItemModel

fun UserEntity.toDomain(): UserItemModel {
    return UserItemModel(
        email = this.email,
        id = this.id,
        password = this.password,
        phone = this.phone,
        username = this.username,
        v = this.v
    )
}

fun UserItemModel.toEntity(): UserEntity {
    return UserEntity(
        id = this.id,
        email = this.email,
        password = this.password,
        phone = this.phone,
        username = this.username,
        v = this.v
    )
}