package com.digobudgets.data.dao

import androidx.lifecycle.LiveData
import androidx.room.*
import com.digobudgets.data.entities.Expense

data class CategoryTotal(val categoryId: Int?, val total: Double)
data class DailyTotal(val day: String, val total: Double)

@Dao
interface ExpenseDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(expense: Expense): Long

    @Update
    suspend fun update(expense: Expense)

    @Delete
    suspend fun delete(expense: Expense)

    @Query("SELECT * FROM expenses WHERE userId = :userId ORDER BY date DESC")
    fun getAllForUser(userId: Int): LiveData<List<Expense>>

    @Query("""
        SELECT * FROM expenses
        WHERE userId = :userId AND date >= :startDate AND date <= :endDate
        ORDER BY date DESC
    """)
    fun getInPeriod(userId: Int, startDate: Long, endDate: Long): LiveData<List<Expense>>

    @Query("""
        SELECT * FROM expenses
        WHERE userId = :userId AND date >= :startDate AND date <= :endDate
        ORDER BY date DESC
    """)
    suspend fun getInPeriodSync(userId: Int, startDate: Long, endDate: Long): List<Expense>

    @Query("""
        SELECT categoryId, SUM(amount) as total
        FROM expenses
        WHERE userId = :userId AND date >= :startDate AND date <= :endDate
        GROUP BY categoryId
    """)
    suspend fun getCategoryTotals(userId: Int, startDate: Long, endDate: Long): List<CategoryTotal>

    @Query("""
        SELECT strftime('%Y-%m-%d', date/1000, 'unixepoch') as day, SUM(amount) as total
        FROM expenses
        WHERE userId = :userId AND date >= :startDate AND date <= :endDate
        GROUP BY day
        ORDER BY day ASC
    """)
    suspend fun getDailyTotals(userId: Int, startDate: Long, endDate: Long): List<DailyTotal>

    @Query("""
        SELECT COUNT(DISTINCT strftime('%Y-%m-%d', date/1000, 'unixepoch'))
        FROM expenses
        WHERE userId = :userId AND date >= :startDate AND date <= :endDate
    """)
    suspend fun countDistinctDays(userId: Int, startDate: Long, endDate: Long): Int

    @Query("SELECT COUNT(*) FROM expenses WHERE userId = :userId")
    suspend fun getTotalExpenseCount(userId: Int): Int
}
