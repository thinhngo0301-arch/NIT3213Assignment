package com.example.nit3213assignment.home.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.nit3213assignment.home.common.UiState
import com.example.nit3213assignment.home.data.Entity
import com.example.nit3213assignment.home.repo.DashboardRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

@HiltViewModel
class DashboardViewModel @Inject constructor(
    private val repo: DashboardRepository
) : ViewModel() {
    private val _entities = MutableStateFlow<UiState<List<Entity>>>(UiState.Loading)
    val entities: StateFlow<UiState<List<Entity>>> = _entities

    fun load(keypass: String) = viewModelScope.launch {
        _entities.value = runCatching { repo.dashboard(keypass).entities }
            .fold({ UiState.Success(it) }, { UiState.Error(it.message ?: "Load failed") })
    }
}