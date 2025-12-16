package com.purit.kaewfacoffee.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.RatingBar
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.purit.kaewfacoffee.R
import com.purit.kaewfacoffee.models.DrinkModel

class DrinkDetailFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return inflater.inflate(R.layout.detail_drink_card, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val drink = arguments?.getSerializable("drink") as? DrinkModel
        drink?.let { bindData(view, it) }
    }

    private fun bindData(view: View, drink: DrinkModel) {
        view.findViewById<ImageView>(R.id.detail_image)
            .setImageResource(drink.imageResId)

        view.findViewById<TextView>(R.id.detail_name).text = drink.name
        view.findViewById<TextView>(R.id.drinkType).text =
            drink.category.displayName

        view.findViewById<TextView>(R.id.detail_description).text =
            drink.description

        view.findViewById<TextView>(R.id.detail_price).text =
            "${drink.price} ฿"

        view.findViewById<RatingBar>(R.id.ratingBar).rating =
            drink.rating

        view.findViewById<TextView>(R.id.ratingCount).text =
            "(${drink.ratingCount})"
    }
}
