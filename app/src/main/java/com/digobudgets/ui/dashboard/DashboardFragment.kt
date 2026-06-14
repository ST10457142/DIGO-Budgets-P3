package com.digobudgets.ui.dashboard

import android.graphics.Color
import android.os.Bundle
import android.view.*
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.digobudgets.databinding.FragmentDashboardBinding
import com.digobudgets.utils.DateUtils
import com.digobudgets.utils.SessionManager
import com.github.mikephil.charting.animation.Easing
import com.github.mikephil.charting.data.*

class DashboardFragment : Fragment() {

    private var _binding: FragmentDashboardBinding? = null
    private val binding get() = _binding!!
    private val vm: DashboardViewModel by viewModels { DashboardViewModelFactory(requireContext()) }
    private lateinit var session: SessionManager

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentDashboardBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        session = SessionManager(requireContext())
        val userId = session.getUserId()

        binding.tvGreeting.text = "Hello, ${session.getUsername()} 👋"
        binding.tvMonth.text    = DateUtils.formatMonthYear(DateUtils.currentMonth(), DateUtils.currentYear())

        setupGaugeChart()

        vm.getDashboardData(userId).observe(viewLifecycleOwner) { data ->
            updateSpendingGauge(data)
            updateStreakCard(data)
            updateInsightsCard(data)
            updateBadgesCard(data)
        }
    }

    private fun setupGaugeChart() {
        binding.gaugeChart.apply {
            description.isEnabled = false
            isDrawHoleEnabled     = true
            holeRadius            = 65f
            transparentCircleRadius = 68f
            setHoleColor(Color.TRANSPARENT)
            setTransparentCircleColor(Color.TRANSPARENT)
            setDrawEntryLabels(false)
            legend.isEnabled      = false
            maxAngle              = 180f
            rotationAngle         = 180f
            isRotationEnabled     = false
        }
    }

    private fun updateSpendingGauge(data: DashboardData) {
        val spent   = data.totalSpent
        val minGoal = data.budget?.minimumGoal ?: 0.0
        val maxGoal = data.budget?.maximumGoal ?: 0.0

        binding.tvSpentAmount.text = "R %.2f".format(spent)

        if (maxGoal <= 0.0) {
            binding.tvGoalStatus.text     = "Set a budget to track progress"
            binding.tvGoalStatus.setTextColor(Color.parseColor("#B0B0B0"))
            binding.tvMinGoal.text        = "Min: —"
            binding.tvMaxGoal.text        = "Max: —"
            // Draw empty gauge
            drawGauge(0f, 100f, "#333333")
            return
        }

        binding.tvMinGoal.text = "Min: R %.0f".format(minGoal)
        binding.tvMaxGoal.text = "Max: R %.0f".format(maxGoal)

        val pct = ((spent / maxGoal) * 100).toFloat().coerceIn(0f, 100f)

        when {
            spent > maxGoal -> {
                binding.tvGoalStatus.text = "⚠ Over maximum budget!"
                binding.tvGoalStatus.setTextColor(Color.parseColor("#EF5350"))
                drawGauge(pct, 100f - pct, "#EF5350")
            }
            spent >= minGoal -> {
                binding.tvGoalStatus.text = "✓ Within goal range — great job!"
                binding.tvGoalStatus.setTextColor(Color.parseColor("#66BB6A"))
                drawGauge(pct, 100f - pct, "#4CAF50")
            }
            else -> {
                binding.tvGoalStatus.text = "Below minimum — keep logging!"
                binding.tvGoalStatus.setTextColor(Color.parseColor("#FFC107"))
                drawGauge(pct, 100f - pct, "#FFC107")
            }
        }

        // Linear progress bar
        binding.progressSummary.progress = pct.toInt()
        binding.tvProgressPct.text       = "%.0f%% of max budget used".format(pct)
    }

    private fun drawGauge(filled: Float, empty: Float, fillColor: String) {
        val filledVal = filled.coerceAtLeast(1f)
        val entries = listOf(
            PieEntry(filledVal, ""),
            PieEntry((100f - filledVal).coerceAtLeast(0f), "")
        )
        val dataSet = PieDataSet(entries, "").apply {
            colors = listOf(Color.parseColor(fillColor), Color.parseColor("#2A2A2A"))
            setDrawValues(false)
            sliceSpace = 0f
        }
        binding.gaugeChart.data = PieData(dataSet)
        binding.gaugeChart.animateY(800, Easing.EaseInOutQuad)
        binding.gaugeChart.invalidate()
    }

    private fun updateStreakCard(data: DashboardData) {
        binding.tvStreakCount.text  = "${data.streakDays}"
        binding.tvStreakLabel.text  = if (data.streakDays == 1) "day logged this month" else "days logged this month"
        binding.tvStreakEmoji.text  = when {
            data.streakDays >= 20 -> "🔥🔥🔥"
            data.streakDays >= 10 -> "🔥🔥"
            data.streakDays >= 1  -> "🔥"
            else                  -> "💤"
        }
    }

    private fun updateInsightsCard(data: DashboardData) {
        if (data.topCategory != null) {
            binding.tvTopCategory.text  = "Top spend: ${data.topCategory} (R %.2f)".format(data.topCategoryAmount)
            binding.tvInsightTip.text   = when {
                data.totalSpent == 0.0 -> "Start logging expenses to see insights!"
                data.budget == null    -> "Set a monthly budget to unlock goal tracking."
                data.totalSpent > (data.budget.maximumGoal) ->
                    "You've exceeded your max budget. Consider cutting back on ${data.topCategory}."
                else -> "You're on track! ${data.topCategory} is your biggest category."
            }
        } else {
            binding.tvTopCategory.text = "No expenses this month yet."
            binding.tvInsightTip.text  = "Add your first expense to see spending insights."
        }
        binding.tvTotalExpenses.text = "${data.expenseCount} expense${if (data.expenseCount == 1) "" else "s"} logged"
    }

    private fun updateBadgesCard(data: DashboardData) {
        // Badges are computed in ViewModel, just display them
        binding.tvBadge1.apply {
            text      = data.badges[0].emoji
            alpha     = if (data.badges[0].earned) 1f else 0.3f
            binding.tvBadge1Label.text  = data.badges[0].name
            binding.tvBadge1Label.alpha = if (data.badges[0].earned) 1f else 0.3f
        }
        binding.tvBadge2.apply {
            text      = data.badges[1].emoji
            alpha     = if (data.badges[1].earned) 1f else 0.3f
            binding.tvBadge2Label.text  = data.badges[1].name
            binding.tvBadge2Label.alpha = if (data.badges[1].earned) 1f else 0.3f
        }
        binding.tvBadge3.apply {
            text      = data.badges[2].emoji
            alpha     = if (data.badges[2].earned) 1f else 0.3f
            binding.tvBadge3Label.text  = data.badges[2].name
            binding.tvBadge3Label.alpha = if (data.badges[2].earned) 1f else 0.3f
        }
        binding.tvBadge4.apply {
            text      = data.badges[3].emoji
            alpha     = if (data.badges[3].earned) 1f else 0.3f
            binding.tvBadge4Label.text  = data.badges[3].name
            binding.tvBadge4Label.alpha = if (data.badges[3].earned) 1f else 0.3f
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
