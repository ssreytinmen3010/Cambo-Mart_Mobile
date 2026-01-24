package com.ezpass.expressway.fragment.adpter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.net.toUri
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.ezpass.expressway.R
import com.ezpass.expressway.api.model.ItemsModel
import com.ezpass.expressway.databinding.ItemProductBinding

class ItemAdapter(
    private val items: List<ItemsModel>,
    private val onItemClick: ((ItemsModel) -> Unit)? = null
) : RecyclerView.Adapter<ItemAdapter.ItemViewHolder>() {

    inner class ItemViewHolder(
        private val binding: ItemProductBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: ItemsModel) {

            binding.tvProductName.text = item.itemName
            binding.tvCode.text = item.itemCode

            binding.root.setOnClickListener {
                onItemClick?.invoke(item)
            }

            val imageUri = item.imageUrl
                ?.takeIf { it.isNotBlank() }
                ?.toUri()

            Glide.with(binding.imgProduct.context)
                .load(imageUri)
                .placeholder(R.drawable.ic_placeholder)
                .error(R.drawable.ic_placeholder)
                .diskCacheStrategy(DiskCacheStrategy.ALL)
                .into(binding.imgProduct)
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ItemViewHolder {
        val binding = ItemProductBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ItemViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ItemViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int = items.size
}
