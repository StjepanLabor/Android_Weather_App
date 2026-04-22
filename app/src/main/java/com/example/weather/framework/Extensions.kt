package com.example.weather.framework

import android.annotation.SuppressLint
import android.app.Activity
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.os.Handler
import android.os.Looper

import androidx.preference.PreferenceManager
import android.view.View
import android.view.animation.AnimationUtils
import com.example.weather.HostActivity
import kotlin.jvm.java
import androidx.core.content.edit
import androidx.core.content.getSystemService
import com.example.weather.WEATHER_FAVORITES_CONTENT_URI
import com.example.weather.WEATHER_PROVIDER_CONTENT_URI
import com.example.weather.WeatherReceiver
import com.example.weather.model.Item

fun View.applyAnimation(animationId:Int)=

startAnimation(AnimationUtils.loadAnimation(context,animationId))

inline fun <reified T: Activity>Context.startActivity()= startActivity(
    Intent(
        this,
        T::class.java
    ).apply {
        addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)



})

inline fun <reified T: Activity>Context.startActivity(
    key:String,
    value:Int
)= startActivity(
    Intent(
        this,
        T::class.java
    ).apply {
        addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        putExtra(key,value)
    })



inline fun <reified T : BroadcastReceiver> Context.sendBroadcast(){
    sendBroadcast(Intent(this, T::class.java))
}

@SuppressLint("Range")
fun Context.fetchItems():MutableList<Item>{
    val items=mutableListOf<Item>()

    contentResolver.query(
        WEATHER_PROVIDER_CONTENT_URI,
        null,
        null,
        null,
        null
    )?.use{rs->
        while(rs.moveToNext())
        items.add(Item(
            rs.getInt(rs.getColumnIndex(Item::id.name)),

            rs.getString(rs.getColumnIndex(Item::_name.name)),
            rs.getInt(rs.getColumnIndex(Item::temperature.name)),
            rs.getInt(rs.getColumnIndex(Item::humidity.name)),
            rs.getDouble(rs.getColumnIndex(Item::windSpeed.name)),
            rs.getInt(rs.getColumnIndex(Item::pressure.name)),
            rs.getString(rs.getColumnIndex(Item::description.name))
        ))
    }

    return items
}

fun Context.fetchFavorites(): MutableList<Item> {
    val items = mutableListOf<Item>()

    contentResolver.query(
        WEATHER_FAVORITES_CONTENT_URI,
        null,
        null,
        null,
        null
    )?.use { rs ->
        while (rs.moveToNext()) {
            items.add(
                Item(
                    rs.getInt(rs.getColumnIndexOrThrow(Item::id.name))
                    ,
                    rs.getString(rs.getColumnIndexOrThrow(Item::_name.name)),
                    rs.getInt(rs.getColumnIndexOrThrow(Item::temperature.name)),
                    rs.getInt(rs.getColumnIndexOrThrow(Item::humidity.name)),
                    rs.getDouble(rs.getColumnIndexOrThrow(Item::windSpeed.name)),
                    rs.getInt(rs.getColumnIndexOrThrow(Item::pressure.name)),
                    rs.getString(rs.getColumnIndexOrThrow(Item::description.name))
                )
            )
        }
    }
    return items
}


fun Context.getBooleanProperty(key:String)=
    PreferenceManager.getDefaultSharedPreferences(this)
        .getBoolean(key,false)


fun Context.setBooleanProperty(key:String,value:Boolean=true)=
    PreferenceManager.getDefaultSharedPreferences(this)
        .edit {

            putBoolean(key, value)
        }

fun Context.isOnline():Boolean{
    val connectivityManager=getSystemService<ConnectivityManager>()
    connectivityManager?.activeNetwork?.let{network ->

        connectivityManager.getNetworkCapabilities(network)?.let{capabilities ->

            return capabilities.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR)
                    || capabilities.hasTransport(NetworkCapabilities.TRANSPORT_WIFI)
        }
    }
    return false
}

fun delayedCall(delay:Long,work:Runnable){
    Handler(Looper.getMainLooper()).postDelayed(

        work,
        delay

    )
}