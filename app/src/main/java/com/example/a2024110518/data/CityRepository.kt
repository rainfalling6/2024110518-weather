package com.example.a2024110518.data

import android.content.Context
import com.google.gson.Gson
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/**
 * 从 assets 中读取本地城市列表 JSON，并在 IO 线程中使用 Gson 完成解析。
 */
class CityRepository(private val context: Context) {

    private val gson = Gson()

    suspend fun loadCities(forceReload: Boolean = false): List<City> = withContext(Dispatchers.IO) {
        if (!forceReload) {
            cachedCities?.let { return@withContext it }
        }
        val json = context.assets.open(ASSET_NAME)
            .bufferedReader(Charsets.UTF_8)
            .use { it.readText() }
        val cities = gson.fromJson(json, Array<City>::class.java).toList()
        cachedCities = cities
        cities
    }

    suspend fun findCity(cityId: String): City? =
        loadCities().firstOrNull { it.id == cityId }

    companion object {
        private const val ASSET_NAME = "cities.json"

        @Volatile
        private var cachedCities: List<City>? = null
    }
}
