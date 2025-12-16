package com.purit.kaewfacoffee.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.purit.kaewfacoffee.R
import com.purit.kaewfacoffee.models.Promotion

class PromotionAdapter(
    private val items: List<Promotion>,
    private val onClick: (Promotion) -> Unit
) : RecyclerView.Adapter<PromotionAdapter.ViewHolder>() {

    inner class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val image: ImageView = view.findViewById(R.id.item_promo_image)
        val name: TextView = view.findViewById(R.id.item_promo_name)
        val desc: TextView = view.findViewById(R.id.item_promo_description)
        val points: TextView = view.findViewById(R.id.item_promo_points)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_promotion, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = items[position]

        holder.image.setImageResource(item.imageRes)
        holder.name.text = item.name
        holder.desc.text = item.description
        holder.points.text = "${item.points} pts"

        holder.itemView.setOnClickListener {
            onClick(item)
        }
    }

    override fun getItemCount(): Int = items.size
}
