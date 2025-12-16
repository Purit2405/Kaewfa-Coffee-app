package com.purit.kaewfacoffee.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.purit.kaewfacoffee.R
import com.purit.kaewfacoffee.models.NewsItem

class NewsAdapter(
    private val items: List<NewsItem>
) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    override fun getItemViewType(position: Int): Int =
        when (items[position]) {
            is NewsItem.DateHeader -> NewsViewType.DATE
            is NewsItem.NewsContent -> NewsViewType.NEWS
        }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        return when (viewType) {
            NewsViewType.DATE -> {
                val view = inflater.inflate(R.layout.item_news_date_header, parent, false)
                DateViewHolder(view)
            }
            else -> {
                val view = inflater.inflate(R.layout.item_news_card, parent, false)
                NewsViewHolder(view)
            }
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        when (val item = items[position]) {
            is NewsItem.DateHeader -> {
                (holder as DateViewHolder).date.text = item.date
            }
            is NewsItem.NewsContent -> {
                (holder as NewsViewHolder).image.setImageResource(item.imageRes)
            }
        }
    }

    override fun getItemCount(): Int = items.size

    class DateViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val date: TextView = view.findViewById(R.id.text_date)
    }

    class NewsViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val image: ImageView = view.findViewById(R.id.image_news)
    }
}
