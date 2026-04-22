package com.example.weather

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.TaskStackBuilder
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.weather.adapter.ItemPagerAdapter
import com.example.weather.databinding.ActivityItemPagerBinding
import com.example.weather.framework.fetchItems
import com.example.weather.model.Item

const val ITEM_POS="com.example.weather.item_position"
const val IS_FAVORITES = "com.example.weather.is_favorites"

class ItemPagerActivity : AppCompatActivity() {

    private var isFavorites = false

    private lateinit var binding: ActivityItemPagerBinding
    private lateinit var items: MutableList<Item>
    private var position=0
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding= ActivityItemPagerBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)

init()
        initPager()
    }

    private fun initPager() {

        binding.viewPager2.adapter= ItemPagerAdapter(this,items)
        binding.viewPager2.currentItem=position

    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return super.onSupportNavigateUp()
    }
    private fun init() {
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        position=intent.getIntExtra(ITEM_POS,position)
        items=fetchItems()
    }
}