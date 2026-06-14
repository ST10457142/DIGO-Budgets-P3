package com.digobudgets.ui.reports

import android.content.Context
import androidx.lifecycle.*
import com.digobudgets.data.entities.Budget
import com.digobudgets.repository.AppRepository
import java.util.Calendar

data class CategoryTotalItem(val categoryId: Int?, val categoryName: String, val total: Double)

data class ReportData(
    val categoryTotals: List<CategoryTotalItem>,
    val budget: Budget?
)

class ReportsViewModel(private val repo: AppRepository) : ViewModel() {

    fun getCategoryTotals(userId: Int, start: Long, end: Long): LiveData<List<CategoryTotalItem>> =
        liveData {
            val totals = repo.getCategoryTotals(userId, start, end)
            val cats   = repo.getCategoriesSync(userId)
            val items  = totals.map { ct ->
                CategoryTotalItem(
                    ct.categoryId,
                    cats.find { it.id == ct.categoryId }?.name ?: "Uncategorised",
                    ct.total
                )
            }.sortedByDescending { it.total }
            emit(items)
        }

    fun getReportData(userId: Int, start: Long, end: Long): LiveData<ReportData> =
        liveData {
            val totals = repo.getCategoryTotals(userId, start, end)
            val cats   = repo.getCategoriesSync(userId)
            val items  = totals.map { ct ->
                CategoryTotalItem(
                    ct.categoryId,
                    cats.find { it.id == ct.categoryId }?.name ?: "Uncategorised",
                    ct.total
                )
            }.sortedByDescending { it.total }

            val cal = Calendar.getInstance().apply { timeInMillis = start }
            val m = cal.get(Calendar.MONTH) + 1
            val y = cal.get(Calendar.YEAR)
            val budget = repo.getBudgetForMonthSync(userId, m, y)

            emit(ReportData(items, budget))
        }
}

class ReportsViewModelFactory(private val ctx: Context) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T =
        ReportsViewModel(AppRepository(ctx)) as T
}
