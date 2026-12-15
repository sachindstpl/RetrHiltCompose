package com.example.retrhiltcompose.data.datasource.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.retrhiltcompose.data.datasource.local.dao.UserDao
import com.example.retrhiltcompose.data.datasource.local.entity.UserEntity

@Database(version = 1, entities = [UserEntity::class])
abstract class AppDatabase: RoomDatabase() {
    abstract fun getUserDao(): UserDao
}