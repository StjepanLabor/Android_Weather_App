package com.example.weather.api

import com.google.gson.annotations.SerializedName

data class WeatherItem(
    @SerializedName("id") val id : Int,
    @SerializedName("name") val _name : String,
    @SerializedName("temperature") val temperature : Int,
    @SerializedName("humidity") val humidity : Int,
    @SerializedName("windSpeed") val windSpeed : Double,
    @SerializedName("pressure") val pressure : Int,
    @SerializedName("description") val description : String
)
