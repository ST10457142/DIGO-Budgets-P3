package com.digobudgets.data.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "budgets")
data class Budget(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val userId: Int,
    val month: Int,
    val year: Int,
    val minimumGoal: Double,
    val maximumGoal: Double,
    val createdAt: Long = System.currentTimeMillis()
)
