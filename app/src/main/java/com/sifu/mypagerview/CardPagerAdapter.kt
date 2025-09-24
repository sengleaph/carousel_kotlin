package com.sifu.mypagerview

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.sifu.mypagerview.databinding.CarouselItemBinding

class CardPagerAdapter(
    private val items: List<CardModel>,
    private val onClick: (CardModel) -> Unit = {}
) : RecyclerView.Adapter<CardPagerAdapter.VH>() {

    init { setHasStableIds(true) }

    inner class VH(val binding: CarouselItemBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val binding = CarouselItemBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return VH(binding)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val item = items[position]
        holder.binding.apply {
            txtTitle.text = item.title
            txtPrice.text = item.price
            root.setOnClickListener { onClick(item) }
        }
    }

    override fun getItemCount() = items.size

    override fun getItemId(position: Int): Long =
        (items[position].title + "|" + items[position].price).hashCode().toLong()
}
