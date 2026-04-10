package com.trdtech.batterypro

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.trdtech.batterypro.databinding.ItemSimpleBinding

class SimpleAdapter(
    private val items: MutableList<Pair<String, String>>,
    private val onDelete: (Int) -> Unit
) : RecyclerView.Adapter<SimpleAdapter.VH>() {

    inner class VH(val binding: ItemSimpleBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val binding = ItemSimpleBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VH(binding)
    }

    override fun getItemCount(): Int = items.size

    override fun onBindViewHolder(holder: VH, position: Int) {
        val item = items[position]
        holder.binding.tvTitle.text = item.first
        holder.binding.tvSubtitle.text = item.second
        holder.binding.btnDelete.setOnClickListener { onDelete(position) }
    }
}
