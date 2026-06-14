package com.digobudgets.ui.reports

import android.app.DatePickerDialog
import android.graphics.Color
import android.os.Bundle
import android.view.*
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.digobudgets.databinding.FragmentReportsBinding
import com.digobudgets.utils.DateUtils
import com.digobudgets.utils.SessionManager
import com.github.mikephil.charting.components.LimitLine
import com.github.mikephil.charting.components.XAxis
import com.github.mikephil.charting.data.*
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter
import com.github.mikephil.charting.utils.ColorTemplate
import java.util.Calendar

class ReportsFragment : Fragment() {

    private var _binding: FragmentReportsBinding? = null
    private val binding get() = _binding!!
    private val vm: ReportsViewModel by viewModels { ReportsViewModelFactory(requireContext()) }
    private lateinit var session: SessionManager

    private var startDate = DateUtils.startOfMonth(DateUtils.currentMonth(), DateUtils.currentYear())
    private var endDate   = DateUtils.endOfMonth(DateUtils.currentMonth(), DateUtils.currentYear())

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentReportsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        session = SessionManager(requireContext())
        setupCharts()
        updatePeriodText()
        loadData()
        binding.btnPickPeriod.setOnClickListener { pickPeriod() }
    }

    private fun setupCharts() {
        binding.barChart.apply {
            description.isEnabled = false
            setDrawGridBackground(false)
            setDrawBarShadow(false)
            setFitBars(true)
            axisRight.isEnabled = false
            axisLeft.apply {
                textColor = Color.WHITE
                gridColor = Color.parseColor("#333333")
                axisLineColor = Color.WHITE
                textSize = 11f
            }
            xAxis.apply {
                textColor = Color.WHITE
                position  = XAxis.XAxisPosition.BOTTOM
                setDrawGridLines(false)
                granularity = 1f
                textSize = 10f
            }
            legend.apply { textColor = Color.WHITE; textSize = 11f }
            setNoDataText("No expense data for this period")
            setNoDataTextColor(Color.parseColor("#B0B0B0"))
        }

        binding.pieChart.apply {
            description.isEnabled = false
            isDrawHoleEnabled = true
            holeRadius = 38f
            setHoleColor(Color.TRANSPARENT)
            legend.apply { isEnabled = true; textColor = Color.WHITE; textSize = 11f }
            setEntryLabelTextSize(10f)
            setEntryLabelColor(Color.WHITE)
        }
    }

    private fun loadData() {
        val userId = session.getUserId()
        vm.getReportData(userId, startDate, endDate).observe(viewLifecycleOwner) { data ->

            if (data.categoryTotals.isEmpty()) {
                binding.tvNoData.visibility        = View.VISIBLE
                binding.barChart.visibility        = View.GONE
                binding.pieChart.visibility        = View.GONE
                binding.rvTotals.visibility        = View.GONE
                binding.cardGoalProgress.visibility = View.GONE
                binding.tvGrandTotal.text          = "Total Spent: R 0.00"
                return@observe
            }

            binding.tvNoData.visibility        = View.GONE
            binding.barChart.visibility        = View.VISIBLE
            binding.pieChart.visibility        = View.VISIBLE
            binding.rvTotals.visibility        = View.VISIBLE

            val grandTotal = data.categoryTotals.sumOf { it.total }
            binding.tvGrandTotal.text = "Total Spent: R %.2f".format(grandTotal)

            val chartColors = (ColorTemplate.MATERIAL_COLORS.toList() +
                               ColorTemplate.JOYFUL_COLORS.toList())

            // ── BAR CHART with min/max goal lines ──────────────────────
            val barEntries = data.categoryTotals.mapIndexed { i, item ->
                BarEntry(i.toFloat(), item.total.toFloat())
            }
            val barDataSet = BarDataSet(barEntries, "Amount per Category").apply {
                colors         = chartColors
                valueTextColor = Color.WHITE
                valueTextSize  = 10f
            }
            val labels = data.categoryTotals.map { it.categoryName }
            binding.barChart.xAxis.valueFormatter      = IndexAxisValueFormatter(labels)
            binding.barChart.xAxis.labelRotationAngle  = -25f
            binding.barChart.xAxis.labelCount           = labels.size
            binding.barChart.data = BarData(barDataSet)

            // Clear previous limit lines, add min/max from budget
            binding.barChart.axisLeft.removeAllLimitLines()
            data.budget?.let { b ->
                val minLine = LimitLine(b.minimumGoal.toFloat(), "Min R%.0f".format(b.minimumGoal)).apply {
                    lineColor = Color.parseColor("#FFC107")
                    lineWidth = 2f
                    textColor = Color.parseColor("#FFC107")
                    textSize  = 9f
                    enableDashedLine(12f, 6f, 0f)
                    labelPosition = LimitLine.LimitLabelPosition.RIGHT_TOP
                }
                val maxLine = LimitLine(b.maximumGoal.toFloat(), "Max R%.0f".format(b.maximumGoal)).apply {
                    lineColor = Color.parseColor("#EF5350")
                    lineWidth = 2f
                    textColor = Color.parseColor("#EF5350")
                    textSize  = 9f
                    enableDashedLine(12f, 6f, 0f)
                    labelPosition = LimitLine.LimitLabelPosition.RIGHT_BOTTOM
                }
                binding.barChart.axisLeft.addLimitLine(minLine)
                binding.barChart.axisLeft.addLimitLine(maxLine)
            }
            binding.barChart.invalidate()
            binding.barChart.animateY(800)

            // ── PIE CHART ──────────────────────────────────────────────
            val pieEntries = data.categoryTotals.map { PieEntry(it.total.toFloat(), it.categoryName) }
            val pieDataSet = PieDataSet(pieEntries, "").apply {
                colors         = chartColors
                valueTextSize  = 11f
                valueTextColor = Color.WHITE
            }
            binding.pieChart.data = PieData(pieDataSet)
            binding.pieChart.invalidate()
            binding.pieChart.animateY(800)

            // ── LIST ───────────────────────────────────────────────────
            binding.rvTotals.layoutManager = LinearLayoutManager(requireContext())
            binding.rvTotals.adapter       = CategoryTotalsAdapter(data.categoryTotals)

            // ── GOAL PROGRESS VISUAL ───────────────────────────────────
            data.budget?.let { b ->
                binding.cardGoalProgress.visibility = View.VISIBLE
                val pct = if (b.maximumGoal > 0)
                    ((grandTotal / b.maximumGoal) * 100).toInt().coerceIn(0, 100)
                else 0
                binding.progressGoal.progress = pct
                binding.tvGoalMin.text         = "Min: R %.0f".format(b.minimumGoal)
                binding.tvGoalMax.text         = "Max: R %.0f".format(b.maximumGoal)
                binding.tvGoalSpent.text       = "Spent: R %.2f".format(grandTotal)
                val (statusText, statusColor, tintColor) = when {
                    grandTotal > b.maximumGoal -> Triple("⚠ Over maximum budget!", "#EF5350", "#EF5350")
                    grandTotal >= b.minimumGoal -> Triple("✓ Within goal range — great job!", "#66BB6A", "#66BB6A")
                    else -> Triple("ℹ Below minimum — keep logging!", "#FFC107", "#FFC107")
                }
                binding.tvGoalStatus.text = statusText
                binding.tvGoalStatus.setTextColor(Color.parseColor(statusColor))
                binding.progressGoal.progressTintList =
                    android.content.res.ColorStateList.valueOf(Color.parseColor(tintColor))
            } ?: run { binding.cardGoalProgress.visibility = View.GONE }
        }
    }

    private fun updatePeriodText() {
        binding.tvPeriod.text = "${DateUtils.formatDate(startDate)} – ${DateUtils.formatDate(endDate)}"
    }

    private fun pickPeriod() {
        val c = Calendar.getInstance()
        DatePickerDialog(requireContext(), { _, sy, sm, sd ->
            startDate = Calendar.getInstance().apply { set(sy, sm, sd, 0, 0, 0) }.timeInMillis
            DatePickerDialog(requireContext(), { _, ey, em, ed ->
                endDate = Calendar.getInstance().apply { set(ey, em, ed, 23, 59, 59) }.timeInMillis
                updatePeriodText(); loadData()
            }, c.get(Calendar.YEAR), c.get(Calendar.MONTH), c.get(Calendar.DAY_OF_MONTH)).show()
        }, c.get(Calendar.YEAR), c.get(Calendar.MONTH), c.get(Calendar.DAY_OF_MONTH)).show()
    }

    override fun onDestroyView() { super.onDestroyView(); _binding = null }
}
