package com.digobudgets.ui.expenses

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.digobudgets.data.entities.Category
import com.digobudgets.data.entities.Expense
import com.digobudgets.databinding.ItemExpenseBinding
import com.digobudgets.utils.DateUtils

class ExpensesAdapter(
    private var expenses: List<Expense>,
    private var categories: List<Category>,
    private val onClick: (Expense) -> Unit
) : RecyclerView.Adapter<ExpensesAdapter.VH>() {

    inner class VH(val b: ItemExpenseBinding) : RecyclerView.ViewHolder(b.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        VH(ItemExpenseBinding.inflate(LayoutInflater.from(parent.context), parent, false))

    override fun getItemCount() = expenses.size

    override fun onBindViewHolder(holder: VH, position: Int) {
        val exp = expenses[position]
        val cat = categories.find { it.id == exp.categoryId }
        with(holder.b) {
            tvDescription.text = exp.description
            tvAmount.text = "R %.2f".format(exp.amount)
            tvDate.text = DateUtils.formatDate(exp.date)
            tvCategory.text = cat?.name ?: "Uncategorised"
            tvTime.text = "${DateUtils.formatTime(exp.startTime)} – ${DateUtils.formatTime(exp.endTime)}"
            tvPhotoIndicator.visibility = if (exp.photoPath != null) View.VISIBLE else View.GONE
            root.setOnClickListener { onClick(exp) }
        }
    }

    fun updateData(newExpenses: List<Expense>, newCategories: List<Category>) {
        expenses = newExpenses
        categories = newCategories
        notifyDataSetChanged()
    }
}
