package com.example.weather

import android.os.Bundle
import android.os.Looper
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.os.postDelayed
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.weather.databinding.ActivitySplashScreenBinding
import android.content.Intent
import android.os.Handler
import androidx.work.ExistingWorkPolicy
import androidx.work.OneTimeWorkRequest
import androidx.work.WorkManager
import com.example.weather.api.WeatherWorker
import com.example.weather.framework.applyAnimation
import com.example.weather.framework.delayedCall
import com.example.weather.framework.getBooleanProperty
import com.example.weather.framework.isOnline
import com.example.weather.framework.startActivity
import com.google.android.material.animation.AnimationUtils
import kotlinx.coroutines.delay

private const val DELAY = 3000L
const val DATA_IMPORTED = "com.example.weather.data_imported"

class SplashScreenActivity : AppCompatActivity() {


private lateinit var binding: ActivitySplashScreenBinding



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding= ActivitySplashScreenBinding.inflate(layoutInflater)
        setContentView(binding.root)

startAnimations()
redirect()
    }

    private fun startAnimations() {

        binding.tvSplash.applyAnimation(R.anim.blink)
        binding.ivSplash.applyAnimation(R.anim.rotate)

    }

    private fun redirect() {



        if(getBooleanProperty(DATA_IMPORTED)) {


            delayedCall(DELAY){
                startActivity<HostActivity>()
            }

        }
        else{
            //start service to d data
            if(isOnline()){


                WorkManager.getInstance(this).apply{
                    enqueueUniqueWork(
                        DATA_IMPORTED,
                        ExistingWorkPolicy.KEEP,
                        OneTimeWorkRequest.from(WeatherWorker::class.java)
                    )
                }
            }else{
                binding.tvSplash.text= getString(R.string.no_internet)

                delayedCall(DELAY){
                    finish()
                }

            }
        }
    }


}
