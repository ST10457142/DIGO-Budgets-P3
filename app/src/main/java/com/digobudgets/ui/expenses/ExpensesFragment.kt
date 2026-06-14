package com.digobudgets.ui.expenses

import android.app.Activity
import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.MediaStore
import android.view.*
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.core.content.FileProvider
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.digobudgets.R
import com.digobudgets.data.entities.Category
import com.digobudgets.data.entities.Expense
import com.digobudgets.databinding.DialogAddExpenseBinding
import com.digobudgets.databinding.FragmentExpensesBinding
import com.digobudgets.utils.DateUtils
import com.digobudgets.utils.SessionManager
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import java.io.File
import java.util.Calendar

class ExpensesFragment : Fragment() {

    private var _binding: FragmentExpensesBinding? = null
    private val binding get() = _binding!!
    private val vm: ExpensesViewModel by viewModels { ExpensesViewModelFactory(requireContext()) }
    private lateinit var session: SessionManager
    private lateinit var adapter: ExpensesAdapter
    private var categories: List<Category> = emptyList()

    private var filterStart = DateUtils.startOfMonth(DateUtils.currentMonth(), DateUtils.currentYear())
    private var filterEnd = System.currentTimeMillis()

    // photo state
    private var currentPhotoPath: String? = null
    private var dialogBinding: DialogAddExpenseBinding? = null
    private var selectedDate = System.currentTimeMillis()
    private var selectedStart = System.currentTimeMillis()
    private var selectedEnd = System.currentTimeMillis()

    companion object {
        private const val REQ_CAMERA = 1001
        private const val REQ_GALLERY = 1002
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentExpensesBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        session = SessionManager(requireContext())
        val userId = session.getUserId()

        adapter = ExpensesAdapter(emptyList(), emptyList()) { showDetail(it) }
        binding.rvExpenses.layoutManager = LinearLayoutManager(requireContext())
        binding.rvExpenses.adapter = adapter

        vm.getCategories(userId).observe(viewLifecycleOwner) { categories = it }

        observePeriod(userId)

        binding.fabAddExpense.setOnClickListener { showAddDialog() }
        binding.btnFilterPeriod.setOnClickListener { pickDateRange(userId) }
        updatePeriodText()
    }

    private fun observePeriod(userId: Int) {
        vm.getExpensesInPeriod(userId, filterStart, filterEnd).observe(viewLifecycleOwner) { list ->
            adapter.updateData(list, categories)
            binding.tvEmptyState.visibility = if (list.isEmpty()) View.VISIBLE else View.GONE
            binding.tvTotalAmount.text = "Total: R %.2f".format(list.sumOf { it.amount })
        }
    }

    private fun updatePeriodText() {
        binding.tvPeriod.text = "${DateUtils.formatDate(filterStart)} – ${DateUtils.formatDate(filterEnd)}"
    }

    private fun pickDateRange(userId: Int) {
        val c = Calendar.getInstance()
        DatePickerDialog(requireContext(), { _, sy, sm, sd ->
            val s = Calendar.getInstance().apply { set(sy, sm, sd, 0, 0, 0) }
            filterStart = s.timeInMillis
            DatePickerDialog(requireContext(), { _, ey, em, ed ->
                val e = Calendar.getInstance().apply { set(ey, em, ed, 23, 59, 59) }
                filterEnd = e.timeInMillis
                updatePeriodText()
                observePeriod(userId)
            }, c.get(Calendar.YEAR), c.get(Calendar.MONTH), c.get(Calendar.DAY_OF_MONTH)).show()
        }, c.get(Calendar.YEAR), c.get(Calendar.MONTH), c.get(Calendar.DAY_OF_MONTH)).show()
    }

    private fun showAddDialog() {
        currentPhotoPath = null
        selectedDate = System.currentTimeMillis()
        selectedStart = System.currentTimeMillis()
        selectedEnd = System.currentTimeMillis()

        val db = DialogAddExpenseBinding.inflate(layoutInflater).also { dialogBinding = it }

        // Category spinner
        val names = mutableListOf("Select Category").also { it.addAll(categories.map { c -> c.name }) }
        db.spinnerCategory.adapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_item, names)
            .also { it.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item) }

        db.btnPickDate.setOnClickListener {
            val c = Calendar.getInstance()
            DatePickerDialog(requireContext(), { _, y, m, d ->
                selectedDate = Calendar.getInstance().apply { set(y, m, d) }.timeInMillis
                db.tvSelectedDate.text = DateUtils.formatDate(selectedDate)
            }, c.get(Calendar.YEAR), c.get(Calendar.MONTH), c.get(Calendar.DAY_OF_MONTH)).show()
        }

        db.btnPickStartTime.setOnClickListener {
            val c = Calendar.getInstance()
            TimePickerDialog(requireContext(), { _, h, min ->
                selectedStart = Calendar.getInstance().apply { set(Calendar.HOUR_OF_DAY, h); set(Calendar.MINUTE, min) }.timeInMillis
                db.tvStartTime.text = DateUtils.formatTime(selectedStart)
            }, c.get(Calendar.HOUR_OF_DAY), c.get(Calendar.MINUTE), true).show()
        }

        db.btnPickEndTime.setOnClickListener {
            val c = Calendar.getInstance()
            TimePickerDialog(requireContext(), { _, h, min ->
                selectedEnd = Calendar.getInstance().apply { set(Calendar.HOUR_OF_DAY, h); set(Calendar.MINUTE, min) }.timeInMillis
                db.tvEndTime.text = DateUtils.formatTime(selectedEnd)
            }, c.get(Calendar.HOUR_OF_DAY), c.get(Calendar.MINUTE), true).show()
        }

        db.btnAddPhoto.setOnClickListener { showPhotoOptions() }

        MaterialAlertDialogBuilder(requireContext())
            .setTitle("Add Expense")
            .setView(db.root)
            .setPositiveButton("Save") { _, _ ->
                val desc = db.etDescription.text.toString().trim()
                val amt = db.etAmount.text.toString().toDoubleOrNull()
                if (desc.isEmpty() || amt == null) {
                    Toast.makeText(requireContext(), "Please enter description and amount", Toast.LENGTH_SHORT).show()
                    return@setPositiveButton
                }
                val catIdx = db.spinnerCategory.selectedItemPosition
                val catId = if (catIdx > 0) categories[catIdx - 1].id else null
                vm.addExpense(
                    Expense(
                        userId = session.getUserId(),
                        categoryId = catId,
                        description = desc,
                        amount = amt,
                        date = selectedDate,
                        startTime = selectedStart,
                        endTime = selectedEnd,
                        photoPath = currentPhotoPath
                    )
                )
                Toast.makeText(requireContext(), "Expense saved", Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun showPhotoOptions() {
        MaterialAlertDialogBuilder(requireContext())
            .setTitle("Add Photo")
            .setItems(arrayOf("Take Photo", "Choose from Gallery")) { _, which ->
                if (which == 0) takePhoto() else pickGallery()
            }.show()
    }

    private fun takePhoto() {
        val file = File(requireContext().filesDir, "exp_${System.currentTimeMillis()}.jpg")
        currentPhotoPath = file.absolutePath
        val uri = FileProvider.getUriForFile(requireContext(), "${requireContext().packageName}.provider", file)
        val intent = Intent(MediaStore.ACTION_IMAGE_CAPTURE).apply { putExtra(MediaStore.EXTRA_OUTPUT, uri) }
        @Suppress("DEPRECATION")
        startActivityForResult(intent, REQ_CAMERA)
    }

    private fun pickGallery() {
        @Suppress("DEPRECATION")
        startActivityForResult(
            Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI), REQ_GALLERY
        )
    }

    @Suppress("DEPRECATION", "OVERRIDE_DEPRECATION")
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (resultCode == Activity.RESULT_OK) {
            when (requestCode) {
                REQ_CAMERA -> {
                    dialogBinding?.tvPhotoStatus?.text = "📷 Photo taken"
                    dialogBinding?.tvPhotoStatus?.visibility = View.VISIBLE
                }
                REQ_GALLERY -> {
                    val uri = data?.data
                    if (uri != null) {
                        currentPhotoPath = uri.toString()
                        dialogBinding?.tvPhotoStatus?.text = "📷 Photo selected"
                        dialogBinding?.tvPhotoStatus?.visibility = View.VISIBLE
                    }
                }
            }
        }
    }

    private fun showDetail(expense: Expense) {
        val cat = categories.find { it.id == expense.categoryId }
        val msg = buildString {
            appendLine("Date: ${DateUtils.formatDate(expense.date)}")
            appendLine("Time: ${DateUtils.formatTime(expense.startTime)} – ${DateUtils.formatTime(expense.endTime)}")
            appendLine("Category: ${cat?.name ?: "Uncategorised"}")
            appendLine("Amount: R %.2f".format(expense.amount))
            appendLine("Description: ${expense.description}")
            if (expense.photoPath != null) appendLine("\n📷 Photo attached")
        }

        val builder = MaterialAlertDialogBuilder(requireContext())
            .setTitle("Expense Detail")
            .setMessage(msg)
            .setNeutralButton("Delete") { _, _ ->
                vm.deleteExpense(expense)
                Toast.makeText(requireContext(), "Deleted", Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("Close", null)

        if (expense.photoPath != null) {
            builder.setPositiveButton("View Photo") { _, _ ->
                try {
                    val uri = if (expense.photoPath.startsWith("content://"))
                        Uri.parse(expense.photoPath)
                    else
                        FileProvider.getUriForFile(requireContext(), "${requireContext().packageName}.provider", File(expense.photoPath))
                    startActivity(Intent(Intent.ACTION_VIEW).apply {
                        setDataAndType(uri, "image/*")
                        addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                    })
                } catch (e: Exception) {
                    Toast.makeText(requireContext(), "Cannot open photo", Toast.LENGTH_SHORT).show()
                }
            }
        }
        builder.show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
        dialogBinding = null
    }
}
