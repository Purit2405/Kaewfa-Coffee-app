package com.purit.kaewfacoffee.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.purit.kaewfacoffee.R
import com.purit.kaewfacoffee.models.DrinkModel

class DrinkAdapter(
    private var items: List<DrinkModel>,
    private val onItemClick: (DrinkModel) -> Unit
) : RecyclerView.Adapter<DrinkAdapter.ViewHolder>() {

    inner class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val image: ImageView = view.findViewById(R.id.item_drink_image)
        val name: TextView = view.findViewById(R.id.item_drink_name)
        val price: TextView = view.findViewById(R.id.item_drink_price)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_drink_card, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val drink = items[position]

        holder.image.setImageResource(drink.imageResId)
        holder.name.text = drink.name
        holder.price.text = "${drink.price} ฿"

        holder.itemView.setOnClickListener {
            onItemClick(drink) // 🔥 ตรงนี้แหละ
        }
    }

    override fun getItemCount() = items.size

    fun updateData(newItems: List<DrinkModel>) {
        items = newItems
        notifyDataSetChanged()
    }
}
