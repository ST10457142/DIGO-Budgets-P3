package com.digobudgets.repository;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0016\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0086@\u00a2\u0006\u0002\u0010\u0013J\u0016\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0016H\u0086@\u00a2\u0006\u0002\u0010\u0017J&\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u0010H\u0086@\u00a2\u0006\u0002\u0010\u001dJ\u0016\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0011\u001a\u00020\u0012H\u0086@\u00a2\u0006\u0002\u0010\u0013J\u0016\u0010 \u001a\u00020\u001f2\u0006\u0010\u0015\u001a\u00020\u0016H\u0086@\u00a2\u0006\u0002\u0010\u0017J\u001a\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160#0\"2\u0006\u0010\u001a\u001a\u00020\u0019J&\u0010$\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010%0\"2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010&\u001a\u00020\u00192\u0006\u0010\'\u001a\u00020\u0019J(\u0010(\u001a\u0004\u0018\u00010%2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010&\u001a\u00020\u00192\u0006\u0010\'\u001a\u00020\u0019H\u0086@\u00a2\u0006\u0002\u0010)J\u001a\u0010*\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120#0\"2\u0006\u0010\u001a\u001a\u00020\u0019J\u001c\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00120#2\u0006\u0010\u001a\u001a\u00020\u0019H\u0086@\u00a2\u0006\u0002\u0010,J,\u0010-\u001a\b\u0012\u0004\u0012\u00020.0#2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u0010H\u0086@\u00a2\u0006\u0002\u0010\u001dJ,\u0010/\u001a\b\u0012\u0004\u0012\u0002000#2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u0010H\u0086@\u00a2\u0006\u0002\u0010\u001dJ*\u00101\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160#0\"2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u0010J,\u00102\u001a\b\u0012\u0004\u0012\u00020\u00160#2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u0010H\u0086@\u00a2\u0006\u0002\u0010\u001dJ\u0016\u00103\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0019H\u0086@\u00a2\u0006\u0002\u0010,J\u0018\u00104\u001a\u0004\u0018\u0001052\u0006\u00106\u001a\u000207H\u0086@\u00a2\u0006\u0002\u00108J \u00109\u001a\u0004\u0018\u0001052\u0006\u00106\u001a\u0002072\u0006\u0010:\u001a\u000207H\u0086@\u00a2\u0006\u0002\u0010;J\u0016\u0010<\u001a\u00020\u00102\u0006\u0010=\u001a\u000205H\u0086@\u00a2\u0006\u0002\u0010>J\u0016\u0010?\u001a\u00020\u00102\u0006\u0010@\u001a\u00020%H\u0086@\u00a2\u0006\u0002\u0010AJ\u0016\u0010B\u001a\u00020\u001f2\u0006\u0010\u0011\u001a\u00020\u0012H\u0086@\u00a2\u0006\u0002\u0010\u0013J\u0016\u0010C\u001a\u00020\u001f2\u0006\u0010\u0015\u001a\u00020\u0016H\u0086@\u00a2\u0006\u0002\u0010\u0017R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006D"}, d2 = {"Lcom/digobudgets/repository/AppRepository;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "budgetDao", "Lcom/digobudgets/data/dao/BudgetDao;", "categoryDao", "Lcom/digobudgets/data/dao/CategoryDao;", "db", "Lcom/digobudgets/data/database/AppDatabase;", "expenseDao", "Lcom/digobudgets/data/dao/ExpenseDao;", "userDao", "Lcom/digobudgets/data/dao/UserDao;", "addCategory", "", "c", "Lcom/digobudgets/data/entities/Category;", "(Lcom/digobudgets/data/entities/Category;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addExpense", "e", "Lcom/digobudgets/data/entities/Expense;", "(Lcom/digobudgets/data/entities/Expense;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "countDistinctDays", "", "userId", "start", "end", "(IJJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteCategory", "", "deleteExpense", "getAllExpenses", "Landroidx/lifecycle/LiveData;", "", "getBudgetForMonth", "Lcom/digobudgets/data/entities/Budget;", "month", "year", "getBudgetForMonthSync", "(IIILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCategories", "getCategoriesSync", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCategoryTotals", "Lcom/digobudgets/data/dao/CategoryTotal;", "getDailyTotals", "Lcom/digobudgets/data/dao/DailyTotal;", "getExpensesInPeriod", "getExpensesInPeriodSync", "getTotalExpenseCount", "getUserByUsername", "Lcom/digobudgets/data/entities/User;", "username", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "login", "password", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "register", "user", "(Lcom/digobudgets/data/entities/User;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveBudget", "b", "(Lcom/digobudgets/data/entities/Budget;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateCategory", "updateExpense", "app_debug"})
public final class AppRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.digobudgets.data.database.AppDatabase db = null;
    @org.jetbrains.annotations.NotNull()
    private final com.digobudgets.data.dao.UserDao userDao = null;
    @org.jetbrains.annotations.NotNull()
    private final com.digobudgets.data.dao.CategoryDao categoryDao = null;
    @org.jetbrains.annotations.NotNull()
    private final com.digobudgets.data.dao.ExpenseDao expenseDao = null;
    @org.jetbrains.annotations.NotNull()
    private final com.digobudgets.data.dao.BudgetDao budgetDao = null;
    
    public AppRepository(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object register(@org.jetbrains.annotations.NotNull()
    com.digobudgets.data.entities.User user, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object login(@org.jetbrains.annotations.NotNull()
    java.lang.String username, @org.jetbrains.annotations.NotNull()
    java.lang.String password, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.digobudgets.data.entities.User> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getUserByUsername(@org.jetbrains.annotations.NotNull()
    java.lang.String username, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.digobudgets.data.entities.User> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object addCategory(@org.jetbrains.annotations.NotNull()
    com.digobudgets.data.entities.Category c, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object updateCategory(@org.jetbrains.annotations.NotNull()
    com.digobudgets.data.entities.Category c, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object deleteCategory(@org.jetbrains.annotations.NotNull()
    com.digobudgets.data.entities.Category c, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.digobudgets.data.entities.Category>> getCategories(int userId) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getCategoriesSync(int userId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.digobudgets.data.entities.Category>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object addExpense(@org.jetbrains.annotations.NotNull()
    com.digobudgets.data.entities.Expense e, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object updateExpense(@org.jetbrains.annotations.NotNull()
    com.digobudgets.data.entities.Expense e, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object deleteExpense(@org.jetbrains.annotations.NotNull()
    com.digobudgets.data.entities.Expense e, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.digobudgets.data.entities.Expense>> getAllExpenses(int userId) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.digobudgets.data.entities.Expense>> getExpensesInPeriod(int userId, long start, long end) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getExpensesInPeriodSync(int userId, long start, long end, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.digobudgets.data.entities.Expense>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getCategoryTotals(int userId, long start, long end, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.digobudgets.data.dao.CategoryTotal>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getDailyTotals(int userId, long start, long end, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.digobudgets.data.dao.DailyTotal>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object countDistinctDays(int userId, long start, long end, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Integer> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getTotalExpenseCount(int userId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Integer> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object saveBudget(@org.jetbrains.annotations.NotNull()
    com.digobudgets.data.entities.Budget b, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<com.digobudgets.data.entities.Budget> getBudgetForMonth(int userId, int month, int year) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getBudgetForMonthSync(int userId, int month, int year, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.digobudgets.data.entities.Budget> $completion) {
        return null;
    }
}