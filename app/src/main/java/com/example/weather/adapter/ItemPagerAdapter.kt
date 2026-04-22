package com.example.weather.adapter

import android.content.ContentUris
import android.content.ContentValues
import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.weather.ITEM_POS
import com.example.weather.ItemPagerActivity
import com.example.weather.R
import com.example.weather.WEATHER_PROVIDER_CONTENT_URI
import com.example.weather.framework.startActivity
import com.example.weather.model.Item
import com.squareup.picasso.Picasso
import android.widget.Button
import com.example.weather.WEATHER_FAVORITES_CONTENT_URI

class ItemPagerAdapter (
    private val context: Context,
            private val items: MutableList<Item>
): RecyclerView.Adapter<ItemPagerAdapter.ViewHolder>(){
    override fun onCreateViewHolder(

        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {
        return ViewHolder(
            LayoutInflater.from(context)
                .inflate(R.layout.item_pager,parent,false)
        )
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {
        val item=items[position]
        holder.bind(item)


    }

    private fun deleteItem(position: Int) {
        val item=items[position]

        context.contentResolver.delete(
            ContentUris.withAppendedId(WEATHER_PROVIDER_CONTENT_URI,item.id.toLong()!!),

            null,
            null
        )
        items.removeAt(position)
        notifyDataSetChanged()
    }

    override fun getItemCount()=items.count()

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

        private val ivItem = itemView.findViewById<ImageView>(R.id.ivItem)

        private val btnFavorite = itemView.findViewById<Button>(R.id.btnFavorite)


        private val tvTemperature = itemView.findViewById<TextView>(R.id.tvTemperature)
        private val tvHumidity = itemView.findViewById<TextView>(R.id.tvHumidity)
        private val tvWindSpeed = itemView.findViewById<TextView>(R.id.tvWindSpeed)
        private val tvPressure = itemView.findViewById<TextView>(R.id.tvPressure)
        private val tvDescription = itemView.findViewById<TextView>(R.id.tvDescription)


        private val tvItem = itemView.findViewById<TextView>(R.id.tvItem)

        fun bind(item: Item) {

            tvItem.text = item._name
            tvTemperature.text = "${item.temperature} °C"
            tvHumidity.text = "Humidity: ${item.humidity} %"
            tvWindSpeed.text = "Wind: ${item.windSpeed} m/s"
            tvPressure.text = "Pressure: ${item.pressure} hPa"
            tvDescription.text = item.description



            btnFavorite.setOnClickListener {

                val values = ContentValues().apply {
                    put(Item::_name.name, item._name)
                    put(Item::temperature.name, item.temperature)
                    put(Item::humidity.name, item.humidity)
                    put(Item::windSpeed.name, item.windSpeed)
                    put(Item::pressure.name, item.pressure)
                    put(Item::description.name, item.description)
                }

                itemView.context.contentResolver.insert(
                    WEATHER_FAVORITES_CONTENT_URI,
                    values
                )
            }

        }


    }}