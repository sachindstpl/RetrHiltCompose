package com.example.retrhiltcompose.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.retrhiltcompose.domain.model.UserItemModel
import com.example.retrhiltcompose.domain.usecase.GetUser
import com.example.retrhiltcompose.domain.usecase.ObserveUser
import com.example.retrhiltcompose.domain.usecase.UpdateUser
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class UserViewModel @Inject constructor(
    private val getUser: GetUser,
    private val observeUser: ObserveUser,
    private val updateUser: UpdateUser
) : ViewModel() {

    private val _userUiState =
        MutableStateFlow<UserUiState<List<UserItemModel>>>(UserUiState.Loading)
    val userUiState = _userUiState.asStateFlow()

    private val _userUiStateDB =
        MutableStateFlow<UserUiState<List<UserItemModel>>>(UserUiState.Loading)
    val userUiStateDB = _userUiStateDB.asStateFlow()
    init {
        loadUsers()
        observeUsers()
    }

    private fun loadUsers() {
        viewModelScope.launch {
            getUser().onStart {
                _userUiState.value = UserUiState.Loading
            }
                .catch { e->
                    _userUiState.value = UserUiState.Error(e.message ?: "Something went wrong")
                }
                .collect {
                    _userUiState.value = UserUiState.Success(it)
                }
        }
    }

    private fun observeUsers(){
        viewModelScope.launch {
            observeUser().onStart {
                _userUiStateDB.value = UserUiState.Loading
            }.catch { e ->
                _userUiStateDB.value = UserUiState.Error(e.message ?: "Something went wrong")
            }.collect {
                _userUiStateDB.value = UserUiState.Success(it)
            }
        }
    }

     fun updateUserName(userItemModel: UserItemModel) {
        viewModelScope.launch {
            updateUser(userItemModel)
        }
    }
}