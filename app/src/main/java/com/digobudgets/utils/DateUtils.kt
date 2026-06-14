package com.digobudgets.utils

import java.text.SimpleDateFormat
import java.util.*

object DateUtils {
    private val dateFmt = SimpleDateFormat("dd MMM yyyy", Locale.getDefault())
    private val timeFmt = SimpleDateFormat("HH:mm", Locale.getDefault())
    private val monthFmt = SimpleDateFormat("MMMM yyyy", Locale.getDefault())

    fun formatDate(ts: Long): String = dateFmt.format(Date(ts))
    fun formatTime(ts: Long): String = timeFmt.format(Date(ts))

    fun formatMonthYear(month: Int, year: Int): String {
        val cal = Calendar.getInstance().apply { set(year, month - 1, 1) }
        return monthFmt.format(cal.time)
    }

    fun startOfMonth(month: Int, year: Int): Long =
        Calendar.getInstance().apply {
            set(year, month - 1, 1, 0, 0, 0); set(Calendar.MILLISECOND, 0)
        }.timeInMillis

    fun endOfMonth(month: Int, year: Int): Long =
        Calendar.getInstance().apply {
            set(year, month - 1, 1)
            set(Calendar.DAY_OF_MONTH, getActualMaximum(Calendar.DAY_OF_MONTH))
            set(Calendar.HOUR_OF_DAY, 23); set(Calendar.MINUTE, 59)
            set(Calendar.SECOND, 59); set(Calendar.MILLISECOND, 999)
        }.timeInMillis

    fun currentMonth(): Int = Calendar.getInstance().get(Calendar.MONTH) + 1
    fun currentYear(): Int = Calendar.getInstance().get(Calendar.YEAR)
}
