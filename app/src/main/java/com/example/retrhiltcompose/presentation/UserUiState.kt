package com.example.retrhiltcompose.presentation

sealed class UserUiState<out T> {
    object Loading: UserUiState<Nothing>()
    object Empty: UserUiState<Nothing>()
    data class Success<out T>(val data: T): UserUiState<T>()
    data class Error(val message: String): UserUiState<Nothing>()
}