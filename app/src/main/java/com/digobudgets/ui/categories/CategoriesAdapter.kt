package com.digobudgets.ui.categories

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.digobudgets.data.entities.Category
import com.digobudgets.databinding.ItemCategoryBinding

class CategoriesAdapter(
    private var categories: List<Category>,
    private val onClick: (Category) -> Unit
) : RecyclerView.Adapter<CategoriesAdapter.VH>() {

    inner class VH(val b: ItemCategoryBinding) : RecyclerView.ViewHolder(b.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        VH(ItemCategoryBinding.inflate(LayoutInflater.from(parent.context), parent, false))

    override fun getItemCount() = categories.size

    override fun onBindViewHolder(holder: VH, position: Int) {
        val cat = categories[position]
        holder.b.tvCategoryName.text = cat.name
        holder.b.root.setOnClickListener { onClick(cat) }
    }

    fun updateData(list: List<Category>) {
        categories = list
        notifyDataSetChanged()
    }
}
