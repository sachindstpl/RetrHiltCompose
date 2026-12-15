package com.example.retrhiltcompose.domain.usecase

import com.example.retrhiltcompose.domain.UserRepository
import com.example.retrhiltcompose.domain.model.UserItemModel
import javax.inject.Inject

class UpdateUser @Inject constructor(
    val repository: UserRepository
) {

    suspend operator fun invoke(userItemModel: UserItemModel){
        repository.updateUser(userItemModel)
    }
}