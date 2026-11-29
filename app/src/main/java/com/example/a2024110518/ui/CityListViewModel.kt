package com.example.a2024110518.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.a2024110518.data.City
import com.example.a2024110518.data.CityRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed interface CityListUiState {
    data object Loading : CityListUiState
    data class Success(val cities: List<City>) : CityListUiState
    data class Error(val message: String) : CityListUiState
}

/**
 * 主界面 ViewModel：在后台线程读取 assets/cities.json 并用 Gson 解析。
 */
class CityListViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = CityRepository(application)

    private val _uiState = MutableStateFlow<CityListUiState>(CityListUiState.Loading)
    val uiState: StateFlow<CityListUiState> = _uiState.asStateFlow()

    init {
        loadCities()
    }

    fun loadCities(forceReload: Boolean = false) {
        _uiState.value = CityListUiState.Loading
        viewModelScope.launch {
            runCatching { repository.loadCities(forceReload) }
                .onSuccess { cities -> _uiState.value = CityListUiState.Success(cities) }
                .onFailure { error ->
                    _uiState.value = CityListUiState.Error(error.message ?: "读取城市列表失败")
                }
        }
    }
}
