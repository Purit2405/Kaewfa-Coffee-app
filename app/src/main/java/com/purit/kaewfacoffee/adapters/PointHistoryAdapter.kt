package com.purit.kaewfacoffee.adapters

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.purit.kaewfacoffee.R
import com.purit.kaewfacoffee.models.PointHistory

class PointHistoryAdapter(
    private var items: List<PointHistory>,
    private val onClick: (PointHistory) -> Unit
) : RecyclerView.Adapter<PointHistoryAdapter.ViewHolder>() {

    inner class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val title: TextView = itemView.findViewById(R.id.text_title)
        val date: TextView = itemView.findViewById(R.id.text_date)
        val point: TextView = itemView.findViewById(R.id.text_point)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_point_history, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = items[position]

        holder.title.text = item.title
        holder.date.text = item.date

        // แสดงจำนวนแต้ม + สี
        if (item.pointChange > 0) {
            holder.point.text = "+${item.pointChange} pts"
            holder.point.setTextColor(Color.parseColor("#2E7D32")) // เขียว
        } else {
            holder.point.text = "${item.pointChange} pts"
            holder.point.setTextColor(Color.parseColor("#F44336")) // แดง
        }

        // 👉 คลิกเพื่อเข้า Detail
        holder.itemView.setOnClickListener {
            onClick(item)
        }
    }

    override fun getItemCount(): Int = items.size

    fun updateData(newItems: List<PointHistory>) {
        items = newItems
        notifyDataSetChanged()
    }
}
