package com.example.retrhiltcompose.data.datasource.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "userTable")
data class UserEntity(
    @PrimaryKey(autoGenerate = false)
    val id: Int,
    val email: String,
    val password: String,
    val phone: String,
    val username: String,
    val v: Int
)
