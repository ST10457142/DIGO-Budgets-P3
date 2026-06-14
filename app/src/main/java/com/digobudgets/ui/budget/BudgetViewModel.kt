package com.digobudgets.ui.budget

import android.content.Context
import androidx.lifecycle.*
import com.digobudgets.data.entities.Budget
import com.digobudgets.repository.AppRepository
import kotlinx.coroutines.launch

class BudgetViewModel(private val repo: AppRepository) : ViewModel() {

    fun getBudgetForMonth(userId: Int, month: Int, year: Int) =
        repo.getBudgetForMonth(userId, month, year)

    fun getSpentInPeriod(userId: Int, start: Long, end: Long): LiveData<Double> = liveData {
        emit(repo.getExpensesInPeriodSync(userId, start, end).sumOf { it.amount })
    }

    fun saveBudget(b: Budget) = viewModelScope.launch { repo.saveBudget(b) }
}

class BudgetViewModelFactory(private val ctx: Context) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T =
        BudgetViewModel(AppRepository(ctx)) as T
}
