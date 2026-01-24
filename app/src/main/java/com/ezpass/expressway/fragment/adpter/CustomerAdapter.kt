package com.ezpass.expressway.fragment.adpter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.ezpass.expressway.api.model.Data
import com.ezpass.expressway.databinding.ItemProductBinding

class CustomerAdapter(
    private val items: List<Data>,
    private val onItemClick: ((Data) -> Unit)? = null
) : RecyclerView.Adapter<CustomerAdapter.ItemViewHolder>() {

    inner class ItemViewHolder(
        private val binding: ItemProductBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: Data) {

            binding.tvProductName.text = item.name
            binding.tvCode.text = item.note

            binding.root.setOnClickListener {
                onItemClick?.invoke(item)
            }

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
