package com.calebragaven.developertoolkit3.viewmodel

import androidx.lifecycle.ViewModel
import com.calebragaven.developertoolkit3.model.User
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update

class UserViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(User())
    val uiState: StateFlow<User> = _uiState

    fun setName(value: String) = _uiState.update { it.copy(name = value) }
    fun setSurname(value: String) = _uiState.update { it.copy(surname = value) }
}