package com.purit.kaewfacoffee.fragment

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.purit.kaewfacoffee.R
import com.purit.kaewfacoffee.adapters.NewsAdapter
import com.purit.kaewfacoffee.models.NewsItem
import com.purit.kaewfacoffee.models.NewsCategory

class NewsFragment : Fragment(R.layout.fragment_news) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val recycler = view.findViewById<RecyclerView>(R.id.recyclerNews)

        val items = listOf(
            NewsItem.DateHeader("27 พ.ย. 66"),
            NewsItem.NewsContent(R.drawable.news1, NewsCategory.TEMPLE),

            NewsItem.DateHeader("22 ธ.ค. 67"),
            NewsItem.NewsContent(R.drawable.news2, NewsCategory.CAFE)
        )

        recycler.layoutManager = LinearLayoutManager(requireContext())
        recycler.adapter = NewsAdapter(items)
    }
}
