package com.example.weather

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.example.weather.framework.setBooleanProperty
import com.example.weather.framework.startActivity

class WeatherReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
        //FG
        context.setBooleanProperty(DATA_IMPORTED)
        context.startActivity<HostActivity>()
    }
}