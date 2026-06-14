package com.digobudgets.ui.dashboard

import android.content.Context
import androidx.lifecycle.*
import com.digobudgets.data.entities.Budget
import com.digobudgets.repository.AppRepository
import com.digobudgets.utils.DateUtils

data class Badge(val name: String, val emoji: String, val earned: Boolean)

data class DashboardData(
    val totalSpent: Double,
    val budget: Budget?,
    val streakDays: Int,
    val topCategory: String?,
    val topCategoryAmount: Double,
    val expenseCount: Int,
    val badges: List<Badge>
)

class DashboardViewModel(private val repo: AppRepository) : ViewModel() {

    fun getDashboardData(userId: Int): LiveData<DashboardData> = liveData {
        val month = DateUtils.currentMonth()
        val year  = DateUtils.currentYear()
        val start = DateUtils.startOfMonth(month, year)
        val end   = DateUtils.endOfMonth(month, year)

        val expenses       = repo.getExpensesInPeriodSync(userId, start, end)
        val budget         = repo.getBudgetForMonthSync(userId, month, year)
        val totalSpent     = expenses.sumOf { it.amount }
        val categories     = repo.getCategoriesSync(userId)
        val categoryTotals = repo.getCategoryTotals(userId, start, end)
        val streakDays     = repo.countDistinctDays(userId, start, end)
        val totalCount     = repo.getTotalExpenseCount(userId)

        // Top category
        val top = categoryTotals.maxByOrNull { it.total }
        val topCategoryName   = categories.find { it.id == top?.categoryId }?.name
        val topCategoryAmount = top?.total ?: 0.0

        // ---- Gamification Badges ----
        val badges = listOf(
            Badge(
                name  = "First Expense",
                emoji = "🌱",
                earned = totalCount >= 1
            ),
            Badge(
                name  = "Logged 7 Days",
                emoji = "🔥",
                earned = streakDays >= 7
            ),
            Badge(
                name  = "Under Budget",
                emoji = "🏆",
                earned = budget != null && totalSpent in budget.minimumGoal..budget.maximumGoal
            ),
            Badge(
                name  = "Super Saver",
                emoji = "💎",
                earned = budget != null && totalSpent < budget.minimumGoal && totalSpent > 0
            )
        )

        emit(
            DashboardData(
                totalSpent        = totalSpent,
                budget            = budget,
                streakDays        = streakDays,
                topCategory       = topCategoryName,
                topCategoryAmount = topCategoryAmount,
                expenseCount      = expenses.size,
                badges            = badges
            )
        )
    }
}

class DashboardViewModelFactory(private val ctx: Context) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T =
        DashboardViewModel(AppRepository(ctx)) as T
}
