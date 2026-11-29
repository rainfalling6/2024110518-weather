package com.example.a2024110518.data

import com.google.gson.annotations.SerializedName

/**
 * 城市信息，对应 assets/cities.json 中的一条记录。
 */
data class City(
    @SerializedName("id") val id: String,
    @SerializedName("name") val name: String,
    @SerializedName("province") val province: String,
    @SerializedName("latitude") val latitude: Double,
    @SerializedName("longitude") val longitude: Double,
    @SerializedName("description") val description: String
)
