package com.example.nit3213assignment.home.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.nit3213assignment.home.common.UiState
import com.example.nit3213assignment.home.repo.DashboardRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val repo: DashboardRepository
) : ViewModel() {
    private val _state = MutableStateFlow<UiState<String>>(UiState.Idle)
    val state: StateFlow<UiState<String>> = _state

    fun submit(first: String, id: String) = viewModelScope.launch {
        _state.value = UiState.Loading
        _state.value = runCatching { repo.login(first, id).keypass }
            .fold({ UiState.Success(it) }, { UiState.Error(it.message ?: "Login failed") })
    }
}