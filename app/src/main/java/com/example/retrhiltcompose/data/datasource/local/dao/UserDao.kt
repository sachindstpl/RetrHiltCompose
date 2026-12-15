package com.example.retrhiltcompose.data.datasource.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy.Companion.REPLACE
import androidx.room.Query
import androidx.room.Update
import com.example.retrhiltcompose.data.datasource.local.entity.UserEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface UserDao {
    @Query("SELECT * from userTable")
    fun loadUsersFromDB(): Flow<List<UserEntity>>

    @Insert(onConflict = REPLACE)
    suspend fun insertUserList(listOfUsers: List<UserEntity>)

    @Query("DELETE FROM userTable")
    suspend fun deleteAllUsers()

    @Update
    suspend fun updateUser(user: UserEntity)
}