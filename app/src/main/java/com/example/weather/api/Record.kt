package com.example.weather.api

import com.google.gson.annotations.SerializedName

data class Record(
    @SerializedName("record") val record : List<WeatherItem>
)
