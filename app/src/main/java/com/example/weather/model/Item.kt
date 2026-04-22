package com.example.weather.model

data class Item(
    var id: Int,
    val _name:String,
    val temperature:Int,
    val humidity:Int,
    val windSpeed:Double,
    val pressure:Int,
    val description:String,
)
