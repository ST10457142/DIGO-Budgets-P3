package com.digobudgets.data.dao;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bg\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u00a7@\u00a2\u0006\u0002\u0010\bJ\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u00a7@\u00a2\u0006\u0002\u0010\rJ\u001c\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00100\u000f2\u0006\u0010\u0004\u001a\u00020\u0003H\'J,\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u00102\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u00a7@\u00a2\u0006\u0002\u0010\bJ,\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u00102\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u00a7@\u00a2\u0006\u0002\u0010\bJ,\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00100\u000f2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\'J,\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\f0\u00102\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u00a7@\u00a2\u0006\u0002\u0010\bJ\u0016\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u00a7@\u00a2\u0006\u0002\u0010\u0018J\u0016\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\fH\u00a7@\u00a2\u0006\u0002\u0010\rJ\u0016\u0010\u001a\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u00a7@\u00a2\u0006\u0002\u0010\r\u00a8\u0006\u001b"}, d2 = {"Lcom/digobudgets/data/dao/ExpenseDao;", "", "countDistinctDays", "", "userId", "startDate", "", "endDate", "(IJJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "delete", "", "expense", "Lcom/digobudgets/data/entities/Expense;", "(Lcom/digobudgets/data/entities/Expense;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllForUser", "Landroidx/lifecycle/LiveData;", "", "getCategoryTotals", "Lcom/digobudgets/data/dao/CategoryTotal;", "getDailyTotals", "Lcom/digobudgets/data/dao/DailyTotal;", "getInPeriod", "getInPeriodSync", "getTotalExpenseCount", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insert", "update", "app_debug"})
@androidx.room.Dao()
public abstract interface ExpenseDao {
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insert(@org.jetbrains.annotations.NotNull()
    com.digobudgets.data.entities.Expense expense, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion);
    
    @androidx.room.Update()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object update(@org.jetbrains.annotations.NotNull()
    com.digobudgets.data.entities.Expense expense, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Delete()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object delete(@org.jetbrains.annotations.NotNull()
    com.digobudgets.data.entities.Expense expense, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "SELECT * FROM expenses WHERE userId = :userId ORDER BY date DESC")
    @org.jetbrains.annotations.NotNull()
    public abstract androidx.lifecycle.LiveData<java.util.List<com.digobudgets.data.entities.Expense>> getAllForUser(int userId);
    
    @androidx.room.Query(value = "\n        SELECT * FROM expenses\n        WHERE userId = :userId AND date >= :startDate AND date <= :endDate\n        ORDER BY date DESC\n    ")
    @org.jetbrains.annotations.NotNull()
    public abstract androidx.lifecycle.LiveData<java.util.List<com.digobudgets.data.entities.Expense>> getInPeriod(int userId, long startDate, long endDate);
    
    @androidx.room.Query(value = "\n        SELECT * FROM expenses\n        WHERE userId = :userId AND date >= :startDate AND date <= :endDate\n        ORDER BY date DESC\n    ")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getInPeriodSync(int userId, long startDate, long endDate, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.digobudgets.data.entities.Expense>> $completion);
    
    @androidx.room.Query(value = "\n        SELECT categoryId, SUM(amount) as total\n        FROM expenses\n        WHERE userId = :userId AND date >= :startDate AND date <= :endDate\n        GROUP BY categoryId\n    ")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getCategoryTotals(int userId, long startDate, long endDate, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.digobudgets.data.dao.CategoryTotal>> $completion);
    
    @androidx.room.Query(value = "\n        SELECT strftime(\'%Y-%m-%d\', date/1000, \'unixepoch\') as day, SUM(amount) as total\n        FROM expenses\n        WHERE userId = :userId AND date >= :startDate AND date <= :endDate\n        GROUP BY day\n        ORDER BY day ASC\n    ")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getDailyTotals(int userId, long startDate, long endDate, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.digobudgets.data.dao.DailyTotal>> $completion);
    
    @androidx.room.Query(value = "\n        SELECT COUNT(DISTINCT strftime(\'%Y-%m-%d\', date/1000, \'unixepoch\'))\n        FROM expenses\n        WHERE userId = :userId AND date >= :startDate AND date <= :endDate\n    ")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object countDistinctDays(int userId, long startDate, long endDate, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Integer> $completion);
    
    @androidx.room.Query(value = "SELECT COUNT(*) FROM expenses WHERE userId = :userId")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getTotalExpenseCount(int userId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Integer> $completion);
}