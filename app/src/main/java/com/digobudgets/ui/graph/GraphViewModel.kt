package com.digobudgets.ui.graph

import android.content.Context
import androidx.lifecycle.*
import com.digobudgets.data.entities.Budget
import com.digobudgets.repository.AppRepository
import com.digobudgets.utils.DateUtils
import kotlinx.coroutines.launch

data class GraphCategoryEntry(val categoryId: Int?, val categoryName: String, val total: Double)
data class GraphData(val entries: List<GraphCategoryEntry>, val budget: Budget?)

class GraphViewModel(private val repo: AppRepository) : ViewModel() {

    fun getGraphData(userId: Int, startDate: Long, endDate: Long): LiveData<GraphData> = liveData {
        val totals    = repo.getCategoryTotals(userId, startDate, endDate)
        val cats      = repo.getCategoriesSync(userId)

        // Figure out which month/year the period falls in (use start date)
        val cal   = java.util.Calendar.getInstance().apply { timeInMillis = startDate }
        val month = cal.get(java.util.Calendar.MONTH) + 1
        val year  = cal.get(java.util.Calendar.YEAR)
        val budget = repo.getBudgetForMonthSync(userId, month, year)

        val entries = totals.map { ct ->
            GraphCategoryEntry(
                ct.categoryId,
                cats.find { it.id == ct.categoryId }?.name ?: "Uncategorised",
                ct.total
            )
        }.sortedByDescending { it.total }

        emit(GraphData(entries, budget))
    }
}

class GraphViewModelFactory(private val ctx: Context) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T =
        GraphViewModel(AppRepository(ctx)) as T
}
