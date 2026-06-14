package com.digobudgets.ui.budget

import android.os.Bundle
import android.view.*
import android.widget.SeekBar
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.liveData
import com.digobudgets.data.entities.Budget
import com.digobudgets.databinding.FragmentBudgetBinding
import com.digobudgets.utils.DateUtils
import com.digobudgets.utils.SessionManager

class BudgetFragment : Fragment() {

    private var _binding: FragmentBudgetBinding? = null
    private val binding get() = _binding!!
    private val vm: BudgetViewModel by viewModels { BudgetViewModelFactory(requireContext()) }
    private lateinit var session: SessionManager

    private var month = DateUtils.currentMonth()
    private var year = DateUtils.currentYear()
    private var currentBudget: Budget? = null

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentBudgetBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        session = SessionManager(requireContext())

        updateMonthLabel()
        loadBudget()

        binding.btnPrevMonth.setOnClickListener {
            if (month == 1) { month = 12; year-- } else month--
            updateMonthLabel(); loadBudget()
        }
        binding.btnNextMonth.setOnClickListener {
            if (month == 12) { month = 1; year++ } else month++
            updateMonthLabel(); loadBudget()
        }

        binding.seekBarMin.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(sb: SeekBar?, p: Int, fromUser: Boolean) {
                if (fromUser) binding.etMinGoal.setText((p * 100).toString())
            }
            override fun onStartTrackingTouch(sb: SeekBar?) {}
            override fun onStopTrackingTouch(sb: SeekBar?) {}
        })

        binding.seekBarMax.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(sb: SeekBar?, p: Int, fromUser: Boolean) {
                if (fromUser) binding.etMaxGoal.setText((p * 100).toString())
            }
            override fun onStartTrackingTouch(sb: SeekBar?) {}
            override fun onStopTrackingTouch(sb: SeekBar?) {}
        })

        binding.btnSaveBudget.setOnClickListener { saveBudget() }
    }

    private fun updateMonthLabel() {
        binding.tvCurrentMonth.text = DateUtils.formatMonthYear(month, year)
    }

    private fun loadBudget() {
        val userId = session.getUserId()

        vm.getBudgetForMonth(userId, month, year).observe(viewLifecycleOwner) { budget ->
            currentBudget = budget
            if (budget != null) {
                binding.etMinGoal.setText("%.0f".format(budget.minimumGoal))
                binding.etMaxGoal.setText("%.0f".format(budget.maximumGoal))
                binding.seekBarMin.progress = (budget.minimumGoal / 100).toInt().coerceIn(0, 100)
                binding.seekBarMax.progress = (budget.maximumGoal / 100).toInt().coerceIn(0, 100)
                binding.tvBudgetStatus.text = "Budget set ✓"
            } else {
                binding.etMinGoal.setText("")
                binding.etMaxGoal.setText("")
                binding.seekBarMin.progress = 0
                binding.seekBarMax.progress = 0
                binding.tvBudgetStatus.text = "No budget set for this month"
            }
        }

        val start = DateUtils.startOfMonth(month, year)
        val end = DateUtils.endOfMonth(month, year)
        vm.getSpentInPeriod(userId, start, end).observe(viewLifecycleOwner) { spent ->
            binding.tvTotalSpent.text = "Spent: R %.2f".format(spent)
            currentBudget?.let { b ->
                val pct = if (b.maximumGoal > 0) ((spent / b.maximumGoal) * 100).toInt().coerceIn(0, 100) else 0
                binding.progressBudget.progress = pct
                binding.tvBudgetProgress.text = "$pct% of max budget used"
                when {
                    spent > b.maximumGoal -> {
                        binding.tvAlert.text = "⚠ Over maximum budget!"
                        binding.tvAlert.setTextColor(resources.getColor(android.R.color.holo_red_light, null))
                        binding.tvAlert.visibility = View.VISIBLE
                    }
                    spent >= b.minimumGoal -> {
                        binding.tvAlert.text = "✓ Within goal range"
                        binding.tvAlert.setTextColor(resources.getColor(android.R.color.holo_green_light, null))
                        binding.tvAlert.visibility = View.VISIBLE
                    }
                    else -> {
                        binding.tvAlert.text = "Below minimum goal"
                        binding.tvAlert.setTextColor(resources.getColor(android.R.color.holo_orange_light, null))
                        binding.tvAlert.visibility = View.VISIBLE
                    }
                }
            } ?: run { binding.tvAlert.visibility = View.GONE }
        }
    }

    private fun saveBudget() {
        val min = binding.etMinGoal.text.toString().toDoubleOrNull()
        val max = binding.etMaxGoal.text.toString().toDoubleOrNull()
        if (min == null || max == null) {
            Toast.makeText(requireContext(), "Enter valid min and max amounts", Toast.LENGTH_SHORT).show()
            return
        }
        if (min > max) {
            Toast.makeText(requireContext(), "Minimum cannot exceed maximum", Toast.LENGTH_SHORT).show()
            return
        }
        vm.saveBudget(
            Budget(
                id = currentBudget?.id ?: 0,
                userId = session.getUserId(),
                month = month, year = year,
                minimumGoal = min, maximumGoal = max
            )
        )
        Toast.makeText(requireContext(), "Budget saved!", Toast.LENGTH_SHORT).show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
