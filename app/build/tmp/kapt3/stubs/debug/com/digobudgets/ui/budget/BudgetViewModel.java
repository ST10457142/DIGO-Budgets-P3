package com.digobudgets.ui.budget;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J&\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tJ$\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fJ\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0014"}, d2 = {"Lcom/digobudgets/ui/budget/BudgetViewModel;", "Landroidx/lifecycle/ViewModel;", "repo", "Lcom/digobudgets/repository/AppRepository;", "(Lcom/digobudgets/repository/AppRepository;)V", "getBudgetForMonth", "Landroidx/lifecycle/LiveData;", "Lcom/digobudgets/data/entities/Budget;", "userId", "", "month", "year", "getSpentInPeriod", "", "start", "", "end", "saveBudget", "Lkotlinx/coroutines/Job;", "b", "app_debug"})
public final class BudgetViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.digobudgets.repository.AppRepository repo = null;
    
    public BudgetViewModel(@org.jetbrains.annotations.NotNull()
    com.digobudgets.repository.AppRepository repo) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<com.digobudgets.data.entities.Budget> getBudgetForMonth(int userId, int month, int year) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.lang.Double> getSpentInPeriod(int userId, long start, long end) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.Job saveBudget(@org.jetbrains.annotations.NotNull()
    com.digobudgets.data.entities.Budget b) {
        return null;
    }
}