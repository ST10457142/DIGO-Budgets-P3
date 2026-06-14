package com.digobudgets.ui.categories

import android.os.Bundle
import android.view.*
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.digobudgets.data.entities.Category
import com.digobudgets.databinding.DialogAddCategoryBinding
import com.digobudgets.databinding.FragmentCategoriesBinding
import com.digobudgets.utils.SessionManager
import com.google.android.material.dialog.MaterialAlertDialogBuilder

class CategoriesFragment : Fragment() {

    private var _binding: FragmentCategoriesBinding? = null
    private val binding get() = _binding!!
    private val vm: CategoriesViewModel by viewModels { CategoriesViewModelFactory(requireContext()) }
    private lateinit var session: SessionManager
    private lateinit var adapter: CategoriesAdapter

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentCategoriesBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        session = SessionManager(requireContext())
        val userId = session.getUserId()

        adapter = CategoriesAdapter(emptyList()) { showOptions(it) }
        binding.rvCategories.layoutManager = LinearLayoutManager(requireContext())
        binding.rvCategories.adapter = adapter

        vm.getCategories(userId).observe(viewLifecycleOwner) {
            adapter.updateData(it)
            binding.tvEmptyState.visibility = if (it.isEmpty()) View.VISIBLE else View.GONE
        }

        binding.fabAddCategory.setOnClickListener { showDialog(null) }
    }

    private fun showDialog(existing: Category?) {
        val db = DialogAddCategoryBinding.inflate(layoutInflater)
        existing?.let { db.etCategoryName.setText(it.name) }

        MaterialAlertDialogBuilder(requireContext())
            .setTitle(if (existing == null) "Add Category" else "Edit Category")
            .setView(db.root)
            .setPositiveButton("Save") { _, _ ->
                val name = db.etCategoryName.text.toString().trim()
                if (name.isEmpty()) {
                    Toast.makeText(requireContext(), "Name required", Toast.LENGTH_SHORT).show()
                    return@setPositiveButton
                }
                if (existing == null) vm.addCategory(Category(userId = session.getUserId(), name = name))
                else vm.updateCategory(existing.copy(name = name))
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun showOptions(cat: Category) {
        MaterialAlertDialogBuilder(requireContext())
            .setTitle(cat.name)
            .setItems(arrayOf("Edit", "Delete")) { _, i ->
                if (i == 0) showDialog(cat)
                else MaterialAlertDialogBuilder(requireContext())
                    .setMessage("Delete '${cat.name}'?")
                    .setPositiveButton("Delete") { _, _ -> vm.deleteCategory(cat) }
                    .setNegativeButton("Cancel", null).show()
            }.show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
