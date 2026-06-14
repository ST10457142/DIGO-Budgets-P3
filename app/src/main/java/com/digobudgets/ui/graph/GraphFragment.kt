package com.digobudgets.ui.graph

import android.app.DatePickerDialog
import android.graphics.Color
import android.os.Bundle
import android.view.*
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.digobudgets.databinding.FragmentGraphBinding
import com.digobudgets.utils.DateUtils
import com.digobudgets.utils.SessionManager
import com.github.mikephil.charting.components.LimitLine
import com.github.mikephil.charting.data.*
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter
import java.util.Calendar

class GraphFragment : Fragment() {

    private var _binding: FragmentGraphBinding? = null
    private val binding get() = _binding!!
    private val vm: GraphViewModel by viewModels { GraphViewModelFactory(requireContext()) }
    private lateinit var session: SessionManager

    private var startDate = DateUtils.startOfMonth(DateUtils.currentMonth(), DateUtils.currentYear())
    private var endDate   = DateUtils.endOfMonth(DateUtils.currentMonth(), DateUtils.currentYear())

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentGraphBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        session = SessionManager(requireContext())

        setupBarChart()
        updatePeriodText()
        loadData()

        binding.btnChangePeriod.setOnClickListener { pickPeriod() }
    }

    private fun setupBarChart() {
        binding.barChart.apply {
            description.isEnabled = false
            setDrawGridBackground(false)
            setDrawBarShadow(false)
            setDrawValueAboveBar(true)
            setPinchZoom(false)
            isDoubleTapToZoomEnabled = false
            legend.apply {
                textColor = Color.WHITE
                textSize = 12f
            }
            xAxis.apply {
                textColor = Color.WHITE
                granularity = 1f
                setDrawGridLines(false)
                position = com.github.mikephil.charting.components.XAxis.XAxisPosition.BOTTOM
            }
            axisLeft.apply {
                textColor = Color.WHITE
                setDrawGridLines(true)
                gridColor = Color.parseColor("#333333")
                axisMinimum = 0f
            }
            axisRight.isEnabled = false
            setNoDataText("No expense data for this period")
            setNoDataTextColor(Color.parseColor("#B0B0B0"))
        }
    }

    private fun updatePeriodText() {
        binding.tvPeriod.text = "${DateUtils.formatDate(startDate)} – ${DateUtils.formatDate(endDate)}"
    }

    private fun loadData() {
        val userId = session.getUserId()
        vm.getGraphData(userId, startDate, endDate).observe(viewLifecycleOwner) { data ->

            if (data.entries.isEmpty()) {
                binding.barChart.clear()
                binding.barChart.invalidate()
                binding.tvNoData.visibility = View.VISIBLE
                binding.barChart.visibility = View.GONE
                binding.cardLegend.visibility = View.GONE
                return@observe
            }

            binding.tvNoData.visibility = View.GONE
            binding.barChart.visibility = View.VISIBLE
            binding.cardLegend.visibility = View.VISIBLE

            // Bar entries
            val entries = data.entries.mapIndexed { i, item ->
                BarEntry(i.toFloat(), item.total.toFloat())
            }
            val labels = data.entries.map { it.categoryName }

            val colours = listOf(
                Color.parseColor("#4CAF50"),
                Color.parseColor("#2196F3"),
                Color.parseColor("#FF9800"),
                Color.parseColor("#E91E63"),
                Color.parseColor("#9C27B0"),
                Color.parseColor("#00BCD4"),
                Color.parseColor("#FF5722"),
                Color.parseColor("#8BC34A")
            )

            val dataSet = BarDataSet(entries, "Spending by Category").apply {
                setColors(colours.take(entries.size).ifEmpty { listOf(Color.parseColor("#4CAF50")) })
                valueTextColor = Color.WHITE
                valueTextSize = 11f
            }

            binding.barChart.xAxis.valueFormatter = IndexAxisValueFormatter(labels)
            binding.barChart.xAxis.labelCount = labels.size

            // Remove old limit lines
            binding.barChart.axisLeft.removeAllLimitLines()

            // Add min/max goal lines if a budget exists
            data.budget?.let { budget ->
                val minLine = LimitLine(budget.minimumGoal.toFloat(), "Min Goal R%.0f".format(budget.minimumGoal)).apply {
                    lineColor = Color.parseColor("#FFC107")
                    lineWidth = 2f
                    textColor = Color.parseColor("#FFC107")
                    textSize = 11f
                    enableDashedLine(12f, 6f, 0f)
                    labelPosition = LimitLine.LimitLabelPosition.RIGHT_TOP
                }
                val maxLine = LimitLine(budget.maximumGoal.toFloat(), "Max Goal R%.0f".format(budget.maximumGoal)).apply {
                    lineColor = Color.parseColor("#EF5350")
                    lineWidth = 2f
                    textColor = Color.parseColor("#EF5350")
                    textSize = 11f
                    enableDashedLine(12f, 6f, 0f)
                    labelPosition = LimitLine.LimitLabelPosition.RIGHT_TOP
                }
                binding.barChart.axisLeft.addLimitLine(minLine)
                binding.barChart.axisLeft.addLimitLine(maxLine)

                // Update legend card
                binding.tvMinGoalLegend.text = "── Min Goal: R %.2f".format(budget.minimumGoal)
                binding.tvMaxGoalLegend.text = "── Max Goal: R %.2f".format(budget.maximumGoal)
                binding.tvTotalLegend.text   = "Total Spent: R %.2f".format(data.entries.sumOf { it.total })
            } ?: run {
                binding.tvMinGoalLegend.text = "No budget set for this period"
                binding.tvMaxGoalLegend.text = ""
                binding.tvTotalLegend.text   = "Total Spent: R %.2f".format(data.entries.sumOf { it.total })
            }

            binding.barChart.data = BarData(dataSet).apply { barWidth = 0.6f }
            binding.barChart.animateY(600)
            binding.barChart.invalidate()
        }
    }

    private fun pickPeriod() {
        val c = Calendar.getInstance()
        DatePickerDialog(requireContext(), { _, sy, sm, sd ->
            val s = Calendar.getInstance().apply { set(sy, sm, sd, 0, 0, 0) }
            startDate = s.timeInMillis
            DatePickerDialog(requireContext(), { _, ey, em, ed ->
                val e = Calendar.getInstance().apply { set(ey, em, ed, 23, 59, 59) }
                endDate = e.timeInMillis
                updatePeriodText()
                loadData()
            }, c.get(Calendar.YEAR), c.get(Calendar.MONTH), c.get(Calendar.DAY_OF_MONTH)).show()
        }, c.get(Calendar.YEAR), c.get(Calendar.MONTH), c.get(Calendar.DAY_OF_MONTH)).show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
