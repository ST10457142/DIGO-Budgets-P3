package com.digobudgets.ui.categories;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u001a\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\f0\u000b2\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0010"}, d2 = {"Lcom/digobudgets/ui/categories/CategoriesViewModel;", "Landroidx/lifecycle/ViewModel;", "repo", "Lcom/digobudgets/repository/AppRepository;", "(Lcom/digobudgets/repository/AppRepository;)V", "addCategory", "Lkotlinx/coroutines/Job;", "c", "Lcom/digobudgets/data/entities/Category;", "deleteCategory", "getCategories", "Landroidx/lifecycle/LiveData;", "", "userId", "", "updateCategory", "app_debug"})
public final class CategoriesViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.digobudgets.repository.AppRepository repo = null;
    
    public CategoriesViewModel(@org.jetbrains.annotations.NotNull()
    com.digobudgets.repository.AppRepository repo) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.digobudgets.data.entities.Category>> getCategories(int userId) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.Job addCategory(@org.jetbrains.annotations.NotNull()
    com.digobudgets.data.entities.Category c) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.Job updateCategory(@org.jetbrains.annotations.NotNull()
    com.digobudgets.data.entities.Category c) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.Job deleteCategory(@org.jetbrains.annotations.NotNull()
    com.digobudgets.data.entities.Category c) {
        return null;
    }
}