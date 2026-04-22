package com.example.weather.api

import android.content.ContentValues
import android.content.Context
import android.util.Log
import com.example.weather.WEATHER_PROVIDER_CONTENT_URI
import com.example.weather.WeatherReceiver
import com.example.weather.framework.sendBroadcast
import com.example.weather.model.Item
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.create


class WeatherFetcher(private val context: Context) {

    private val weatherApi: WeatherApi

    init {
        val retrofit=Retrofit.Builder()

            .baseUrl(API_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
        weatherApi =retrofit.create<WeatherApi>()
    }
    fun fetchItems(count:Int=10){
        val request = weatherApi.fetchItems()

        request.enqueue(object: Callback<Record> {
            override fun onResponse(
                call: Call<Record?>,
                response: Response<Record?>
            ) {
                response.body()?.record.let{
                    populate(it)
                }
            }

            override fun onFailure(
                call: Call<Record?>,
                t: Throwable
            ) {
                Log.e("ERROR",t.toString(),t)
            }

        })

    }

    private fun populate(weatherItems: List<WeatherItem>?) {



val scope= CoroutineScope(Dispatchers.IO)
        scope.launch {
            weatherItems?.forEach{


                val values = ContentValues().apply(){
                    put(Item::id.name, it.id)
                    put(Item::_name.name, it._name)
                    put(Item::temperature.name, it.temperature)
                    put(Item::humidity.name, it.humidity)
                    put(Item::windSpeed.name, it.windSpeed)
                    put(Item::pressure.name, it.pressure)
                    put(Item::description.name, it.description)
                }
                context.contentResolver.insert(
                    WEATHER_PROVIDER_CONTENT_URI,
                    values
                )


            }


            context.sendBroadcast<WeatherReceiver>()
        }

    }




}