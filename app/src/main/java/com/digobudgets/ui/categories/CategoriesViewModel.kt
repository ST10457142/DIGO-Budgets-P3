package com.digobudgets.ui.categories

import android.content.Context
import androidx.lifecycle.*
import com.digobudgets.data.entities.Category
import com.digobudgets.repository.AppRepository
import kotlinx.coroutines.launch

class CategoriesViewModel(private val repo: AppRepository) : ViewModel() {
    fun getCategories(userId: Int) = repo.getCategories(userId)
    fun addCategory(c: Category) = viewModelScope.launch { repo.addCategory(c) }
    fun updateCategory(c: Category) = viewModelScope.launch { repo.updateCategory(c) }
    fun deleteCategory(c: Category) = viewModelScope.launch { repo.deleteCategory(c) }
}

class CategoriesViewModelFactory(private val ctx: Context) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T =
        CategoriesViewModel(AppRepository(ctx)) as T
}
