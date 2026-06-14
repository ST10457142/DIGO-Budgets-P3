package com.digobudgets.data.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "expenses")
data class Expense(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val userId: Int,
    val categoryId: Int?,
    val description: String,
    val amount: Double,
    val date: Long,
    val startTime: Long,
    val endTime: Long,
    val photoPath: String? = null,
    val createdAt: Long = System.currentTimeMillis()
)
