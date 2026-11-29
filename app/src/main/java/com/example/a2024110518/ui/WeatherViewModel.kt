package com.example.a2024110518.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.a2024110518.data.City
import com.example.a2024110518.data.CityRepository
import com.example.a2024110518.data.WeatherRepository
import com.example.a2024110518.data.WeatherResponse
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed interface WeatherUiState {
    data object Loading : WeatherUiState
    data class Success(val city: City, val weather: WeatherResponse) : WeatherUiState
    data class Error(val message: String) : WeatherUiState
}

/**
 * 天气详情 ViewModel：根据城市 ID 找到城市并通过 Retrofit 请求天气。
 */
class WeatherViewModel(application: Application) : AndroidViewModel(application) {

    private val cityRepository = CityRepository(application)
    private val weatherRepository = WeatherRepository()

    private val _uiState = MutableStateFlow<WeatherUiState>(WeatherUiState.Loading)
    val uiState: StateFlow<WeatherUiState> = _uiState.asStateFlow()

    private var currentCityId: String? = null

    fun load(cityId: String) {
        if (cityId.isBlank()) {
            _uiState.value = WeatherUiState.Error("城市参数无效")
            return
        }
        currentCityId = cityId
        _uiState.value = WeatherUiState.Loading
        viewModelScope.launch {
            val city = runCatching { cityRepository.findCity(cityId) }.getOrNull()
            if (city == null) {
                _uiState.value = WeatherUiState.Error("未找到该城市")
                return@launch
            }
            runCatching { weatherRepository.getWeather(city) }
                .onSuccess { response -> _uiState.value = WeatherUiState.Success(city, response) }
                .onFailure { error ->
                    _uiState.value = WeatherUiState.Error(error.message ?: "网络请求失败")
                }
        }
    }

    fun refresh() {
        currentCityId?.let(::load)
    }
}
