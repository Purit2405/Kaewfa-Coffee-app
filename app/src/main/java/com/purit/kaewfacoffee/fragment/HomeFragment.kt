package com.purit.kaewfacoffee.fragment

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager2.widget.ViewPager2
import com.purit.kaewfacoffee.R
import com.purit.kaewfacoffee.adapters.DrinkAdapter
import com.purit.kaewfacoffee.adapters.PromoBannerAdapter
import com.purit.kaewfacoffee.models.DrinkCategory
import com.purit.kaewfacoffee.models.DrinkModel
import com.purit.kaewfacoffee.models.PromoBannerModel

class HomeFragment : Fragment() {

    // =======================
    // Banner auto slide
    // =======================
    private var bannerHandler: Handler? = null
    private var bannerRunnable: Runnable? = null

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return inflater.inflate(R.layout.fragment_home, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupNotificationClick(view)
        setupBanner(view)
        setupDrinkList(view)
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
    // Banner (ViewPager2)
    // =======================
    private fun setupBanner(view: View) {

        val promoViewPager = view.findViewById<ViewPager2>(R.id.promoViewPager)

        val banners = listOf(
            PromoBannerModel(R.drawable.banner1),
            PromoBannerModel(R.drawable.banner2),
            PromoBannerModel(R.drawable.banner3)
        )

        promoViewPager.adapter = PromoBannerAdapter(banners)

        bannerHandler = Handler(Looper.getMainLooper())

        bannerRunnable = object : Runnable {
            override fun run() {
                val itemCount = banners.size
                if (itemCount == 0) return

                val nextItem = (promoViewPager.currentItem + 1) % itemCount
                promoViewPager.setCurrentItem(nextItem, true)

                bannerHandler?.postDelayed(this, 1500)
            }
        }

        bannerHandler?.postDelayed(bannerRunnable!!, 1500)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        bannerHandler?.removeCallbacks(bannerRunnable!!)
    }

    // =======================
    // Drink RecyclerView
    // =======================
    private fun setupDrinkList(view: View) {

        val recyclerViewProducts =
            view.findViewById<RecyclerView>(R.id.recyclerViewProducts)

        val drinkList = listOf(
            DrinkModel(
                id = 1,
                name = "Iced Latte",
                category = DrinkCategory.ICED_COFFEE,
                imageResId = R.drawable.iced_latte,
                description = " ",//คำอธิยาย
                price = 50.0,
                rating = 4.5f,
                ratingCount = 120
            ),
            DrinkModel(
                id = 2,
                name = "Americano Hot",
                category = DrinkCategory.HOT_COFFEE,
                imageResId = R.drawable.iced_latte,
                description = "อเมริกาโน่ร้อน รสเข้ม ดื่มง่าย",
                price = 40.0,
                rating = 4.3f,
                ratingCount = 85
            ),
            DrinkModel(
                id = 3,
                name = "Chocolate Cake",
                category = DrinkCategory.DESSERT,
                imageResId = R.drawable.blue_hawaii_soda,
                description = "เค้กช็อกโกแลต นุ่ม หวานกำลังดี",
                price = 70.0,
                rating = 4.7f,
                ratingCount = 95
            )
        )

        recyclerViewProducts.layoutManager =
            GridLayoutManager(requireContext(), 2)

        recyclerViewProducts.adapter =
            DrinkAdapter(drinkList) { drink ->
                openDrinkDetail(drink)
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
