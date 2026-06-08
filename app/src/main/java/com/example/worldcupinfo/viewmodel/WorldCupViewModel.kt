package com.example.worldcupinfo.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.worldcupinfo.data.WorldCupResponse
import com.example.worldcupinfo.network.RetrofitClient
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed class WorldCupUiState {
    data class Success(val data: WorldCupResponse) : WorldCupUiState()
    data class Error(val message: String) : WorldCupUiState()
}

class WorldCupViewModel : ViewModel() {
    private val _uiState = MutableStateFlow<WorldCupUiState?>(null)
    val uiState: StateFlow<WorldCupUiState?> = _uiState.asStateFlow()

    fun loadWorldCup(year: String) {
        viewModelScope.launch {
            try {
                val response = RetrofitClient.api.getWorldCup(year)
                _uiState.value = WorldCupUiState.Success(response)
            } catch (e: Exception) {
                _uiState.value = WorldCupUiState.Error(
                    "No World Cup data found for $year. Try a year like 2022 or 2018."
                )
            }
        }
    }
}
