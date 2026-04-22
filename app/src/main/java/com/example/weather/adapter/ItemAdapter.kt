package com.example.weather.adapter

import android.content.ContentUris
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

class ItemAdapter (
    private val context: Context,
            private val items: MutableList<Item>
): RecyclerView.Adapter<ItemAdapter.ViewHolder>(){
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {
        return ViewHolder(
            LayoutInflater.from(context)
                .inflate(R.layout.item,parent,false)
        )
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {
        val item=items[position]
        holder.bind(item)

        holder.itemView.setOnClickListener {

            context.startActivity<ItemPagerActivity>(
                ITEM_POS,
                position)
        }

        holder.itemView.setOnLongClickListener {
            deleteItem(position)
            true
        }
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

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView){

        private val ivItem=itemView.findViewById<ImageView>(R.id.ivItem)
        private val tvItem=itemView.findViewById<TextView>(R.id.tvItem)

        fun bind(item: Item){

            tvItem.text=item._name

        }
    }

}