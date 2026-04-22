package com.example.weather.api

import android.content.Context
import androidx.work.Worker
import androidx.work.WorkerParameters

class WeatherWorker(
    private val context: Context,
    workerParams: WorkerParameters
):Worker(context, workerParams) {
    override fun doWork(): Result {
        //BG
        WeatherFetcher(context).fetchItems()
        return Result.success()
    }

}