package com.digobudgets.ui.expenses

import android.content.Context
import androidx.lifecycle.*
import com.digobudgets.data.entities.Expense
import com.digobudgets.repository.AppRepository
import kotlinx.coroutines.launch

class ExpensesViewModel(private val repo: AppRepository) : ViewModel() {
    fun getCategories(userId: Int) = repo.getCategories(userId)
    fun getExpensesInPeriod(userId: Int, start: Long, end: Long) = repo.getExpensesInPeriod(userId, start, end)
    fun addExpense(e: Expense) = viewModelScope.launch { repo.addExpense(e) }
    fun deleteExpense(e: Expense) = viewModelScope.launch { repo.deleteExpense(e) }
}

class ExpensesViewModelFactory(private val ctx: Context) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T =
        ExpensesViewModel(AppRepository(ctx)) as T
}
