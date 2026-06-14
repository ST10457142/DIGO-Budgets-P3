package com.digobudgets.ui.expenses;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u001a\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000b2\u0006\u0010\u000e\u001a\u00020\u000fJ*\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\f0\u000b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0014"}, d2 = {"Lcom/digobudgets/ui/expenses/ExpensesViewModel;", "Landroidx/lifecycle/ViewModel;", "repo", "Lcom/digobudgets/repository/AppRepository;", "(Lcom/digobudgets/repository/AppRepository;)V", "addExpense", "Lkotlinx/coroutines/Job;", "e", "Lcom/digobudgets/data/entities/Expense;", "deleteExpense", "getCategories", "Landroidx/lifecycle/LiveData;", "", "Lcom/digobudgets/data/entities/Category;", "userId", "", "getExpensesInPeriod", "start", "", "end", "app_debug"})
public final class ExpensesViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.digobudgets.repository.AppRepository repo = null;
    
    public ExpensesViewModel(@org.jetbrains.annotations.NotNull()
    com.digobudgets.repository.AppRepository repo) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.digobudgets.data.entities.Category>> getCategories(int userId) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.digobudgets.data.entities.Expense>> getExpensesInPeriod(int userId, long start, long end) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.Job addExpense(@org.jetbrains.annotations.NotNull()
    com.digobudgets.data.entities.Expense e) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.Job deleteExpense(@org.jetbrains.annotations.NotNull()
    com.digobudgets.data.entities.Expense e) {
        return null;
    }
}