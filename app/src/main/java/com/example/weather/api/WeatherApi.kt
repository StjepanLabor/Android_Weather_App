package com.example.weather.api

import retrofit2.Call
import retrofit2.http.GET

import retrofit2.Callback
import retrofit2.Response

const val API_URL="https://api.jsonbin.io/v3/b/"
interface WeatherApi {
    @GET("6975292dae596e708ff30d65")
    fun fetchItems(): Call<Record>

}