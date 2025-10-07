package com.example.damtracker.ui

import android.graphics.PorterDuff
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.damtracker.R
import com.example.damtracker.data.City
import com.example.damtracker.databinding.ItemCityBinding

class CityAdapter(
    private val onClick: (City) -> Unit
) : ListAdapter<City, CityAdapter.VH>(DIFF) {

    object DIFF : DiffUtil.ItemCallback<City>() {
        override fun areItemsTheSame(o: City, n: City) = o.name == n.name
        override fun areContentsTheSame(o: City, n: City) = o == n
    }

    inner class VH(val b: ItemCityBinding) : RecyclerView.ViewHolder(b.root) {
        fun bind(item: City) = with(b) {
            txtCity.text = item.name
            txtPercent.text = "%${item.percent} dolu"
            progress.max = 100
            progress.progress = item.percent

            val color = when {
                item.percent >= 60 -> b.root.context.getColor(R.color.okGreen)
                item.percent >= 35 -> b.root.context.getColor(R.color.warnOrange)
                else -> b.root.context.getColor(R.color.dangerRed)
            }
            progress.progressDrawable!!.setColorFilter(color, PorterDuff.Mode.SRC_IN)

            root.setOnClickListener { onClick(item) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val b = ItemCityBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VH(b)
    }

    override fun onBindViewHolder(holder: VH, position: Int) = holder.bind(getItem(position))
}
