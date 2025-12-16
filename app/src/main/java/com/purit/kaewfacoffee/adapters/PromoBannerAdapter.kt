package com.purit.kaewfacoffee.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.recyclerview.widget.RecyclerView
import com.purit.kaewfacoffee.R
import com.purit.kaewfacoffee.models.PromoBannerModel

class PromoBannerAdapter(
    private val bannerList: List<PromoBannerModel>
) : RecyclerView.Adapter<PromoBannerAdapter.BannerViewHolder>() {

    inner class BannerViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imgBanner: ImageView = itemView.findViewById(R.id.imgBanner)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BannerViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_promo_banner, parent, false)
        return BannerViewHolder(view)
    }

    override fun onBindViewHolder(holder: BannerViewHolder, position: Int) {
        holder.imgBanner.setImageResource(bannerList[position].imageResId)
    }

    override fun getItemCount(): Int = bannerList.size
}
