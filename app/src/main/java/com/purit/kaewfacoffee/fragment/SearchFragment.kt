package com.purit.kaewfacoffee.fragment

import android.graphics.Color
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.FrameLayout
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.flexbox.FlexboxLayout
import com.purit.kaewfacoffee.R
import com.purit.kaewfacoffee.adapters.DrinkAdapter
import com.purit.kaewfacoffee.models.DrinkCategory
import com.purit.kaewfacoffee.models.DrinkModel

class SearchFragment : Fragment() {

    private lateinit var adapter: DrinkAdapter
    private val searchHistory = mutableListOf<String>()

    private val allDrinks = listOf(
        DrinkModel(
            1, "Iced Latte", DrinkCategory.ICED_COFFEE,
            R.drawable.iced_latte, "กาแฟลาเต้เย็น หอม นุ่ม", 50.0, 4.5f, 120
        ),
        DrinkModel(
            2, "Americano Hot", DrinkCategory.HOT_COFFEE,
            R.drawable.iced_latte, "อเมริกาโน่ร้อน รสเข้ม", 40.0, 4.3f, 85
        ),
        DrinkModel(
            3, "Chocolate Cake", DrinkCategory.DESSERT,
            R.drawable.blue_hawaii_soda, "เค้กช็อกโกแลต นุ่ม", 70.0, 4.7f, 95
        )
    )

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return inflater.inflate(R.layout.fragment_search, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupNotificationClick(view)
        setupSearch(view)
    }

    // =======================
    // 🔔 Notification click
    // =======================
    private fun setupNotificationClick(view: View) {
        val notificationButton =
            view.findViewById<FrameLayout>(R.id.notification_button)

        notificationButton.setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, NewsFragment())
                .addToBackStack(null)
                .commit()
        }
    }

    // =======================
    // Search + RecyclerView
    // =======================
    private fun setupSearch(view: View) {

        val etSearch = view.findViewById<EditText>(R.id.etSearch)
        val recyclerView = view.findViewById<RecyclerView>(R.id.recyclerViewProducts)
        val layoutHot = view.findViewById<FlexboxLayout>(R.id.layoutHot)

        adapter = DrinkAdapter(allDrinks) { drink ->
            openDrinkDetail(drink)
        }

        recyclerView.layoutManager = GridLayoutManager(requireContext(), 2)
        recyclerView.adapter = adapter

        setupHotSearch(layoutHot)

        etSearch.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                filter(s.toString())
            }
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })
    }

    // =======================
    // Filter logic
    // =======================
    private fun filter(keyword: String) {
        val result = allDrinks.filter {
            it.name.contains(keyword, true) ||
                    it.description.contains(keyword, true) ||
                    it.category.displayName.contains(keyword, true)
        }
        adapter.updateData(result)
    }

    // =======================
    // Hot Search chips
    // =======================
    private fun setupHotSearch(layout: FlexboxLayout) {
        layout.removeAllViews()
        DrinkCategory.values().forEach {
            layout.addView(createChip(it.displayName) {
                filter(it.displayName)
            })
        }
    }

    private fun createChip(text: String, onClick: () -> Unit): TextView {
        return TextView(requireContext()).apply {
            this.text = text
            setPadding(36, 18, 36, 18)
            setTextColor(Color.BLACK)
            setBackgroundResource(R.drawable.bg_chip)
            setOnClickListener { onClick() }
        }
    }

    // =======================
    // Open Detail Fragment
    // =======================
    private fun openDrinkDetail(drink: DrinkModel) {
        val fragment = DrinkDetailFragment().apply {
            arguments = Bundle().apply {
                putSerializable("drink", drink)
            }
        }

        parentFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .addToBackStack(null)
            .commit()
    }
}
