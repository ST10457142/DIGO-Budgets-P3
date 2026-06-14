package com.digobudgets.ui.reports

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.digobudgets.databinding.ItemCategoryTotalBinding

class CategoryTotalsAdapter(private val items: List<CategoryTotalItem>) :
    RecyclerView.Adapter<CategoryTotalsAdapter.VH>() {

    inner class VH(val b: ItemCategoryTotalBinding) : RecyclerView.ViewHolder(b.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        VH(ItemCategoryTotalBinding.inflate(LayoutInflater.from(parent.context), parent, false))

    override fun getItemCount() = items.size

    override fun onBindViewHolder(holder: VH, position: Int) {
        val item = items[position]
        holder.b.tvCategoryName.text = item.categoryName
        holder.b.tvTotal.text = "R %.2f".format(item.total)
    }
}
