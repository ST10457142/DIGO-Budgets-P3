package com.digobudgets.data.dao

import androidx.lifecycle.LiveData
import androidx.room.*
import com.digobudgets.data.entities.Budget

@Dao
interface BudgetDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(budget: Budget): Long

    @Update
    suspend fun update(budget: Budget)

    @Query("SELECT * FROM budgets WHERE userId = :userId AND month = :month AND year = :year LIMIT 1")
    fun getForMonth(userId: Int, month: Int, year: Int): LiveData<Budget?>

    @Query("SELECT * FROM budgets WHERE userId = :userId AND month = :month AND year = :year LIMIT 1")
    suspend fun getForMonthSync(userId: Int, month: Int, year: Int): Budget?
}
