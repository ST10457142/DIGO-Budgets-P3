package com.digobudgets.repository

import android.content.Context
import com.digobudgets.data.dao.CategoryTotal
import com.digobudgets.data.dao.DailyTotal
import com.digobudgets.data.database.AppDatabase
import com.digobudgets.data.entities.*

class AppRepository(context: Context) {
    private val db = AppDatabase.getInstance(context)
    private val userDao = db.userDao()
    private val categoryDao = db.categoryDao()
    private val expenseDao = db.expenseDao()
    private val budgetDao = db.budgetDao()

    // Users
    suspend fun register(user: User): Long = userDao.insertUser(user)
    suspend fun login(username: String, password: String): User? = userDao.login(username, password)
    suspend fun getUserByUsername(username: String): User? = userDao.getUserByUsername(username)

    // Categories
    suspend fun addCategory(c: Category): Long = categoryDao.insert(c)
    suspend fun updateCategory(c: Category) = categoryDao.update(c)
    suspend fun deleteCategory(c: Category) = categoryDao.delete(c)
    fun getCategories(userId: Int) = categoryDao.getAllForUser(userId)
    suspend fun getCategoriesSync(userId: Int) = categoryDao.getAllForUserSync(userId)

    // Expenses
    suspend fun addExpense(e: Expense): Long = expenseDao.insert(e)
    suspend fun updateExpense(e: Expense) = expenseDao.update(e)
    suspend fun deleteExpense(e: Expense) = expenseDao.delete(e)
    fun getAllExpenses(userId: Int) = expenseDao.getAllForUser(userId)
    fun getExpensesInPeriod(userId: Int, start: Long, end: Long) = expenseDao.getInPeriod(userId, start, end)
    suspend fun getExpensesInPeriodSync(userId: Int, start: Long, end: Long) = expenseDao.getInPeriodSync(userId, start, end)
    suspend fun getCategoryTotals(userId: Int, start: Long, end: Long): List<CategoryTotal> =
        expenseDao.getCategoryTotals(userId, start, end)
    suspend fun getDailyTotals(userId: Int, start: Long, end: Long): List<DailyTotal> =
        expenseDao.getDailyTotals(userId, start, end)
    suspend fun countDistinctDays(userId: Int, start: Long, end: Long): Int =
        expenseDao.countDistinctDays(userId, start, end)
    suspend fun getTotalExpenseCount(userId: Int): Int =
        expenseDao.getTotalExpenseCount(userId)

    // Budget
    suspend fun saveBudget(b: Budget): Long = budgetDao.insert(b)
    fun getBudgetForMonth(userId: Int, month: Int, year: Int) = budgetDao.getForMonth(userId, month, year)
    suspend fun getBudgetForMonthSync(userId: Int, month: Int, year: Int) = budgetDao.getForMonthSync(userId, month, year)
}
