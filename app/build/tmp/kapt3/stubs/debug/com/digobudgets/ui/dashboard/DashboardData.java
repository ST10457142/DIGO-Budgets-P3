package com.digobudgets.ui.dashboard;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u00a2\u0006\u0002\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\t\u0010\u001e\u001a\u00020\u0007H\u00c6\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\tH\u00c6\u0003J\t\u0010 \u001a\u00020\u0003H\u00c6\u0003J\t\u0010!\u001a\u00020\u0007H\u00c6\u0003J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u00c6\u0003JY\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00072\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u00c6\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\'\u001a\u00020\u0007H\u00d6\u0001J\t\u0010(\u001a\u00020\tH\u00d6\u0001R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u000b\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0013\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\n\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001a\u00a8\u0006)"}, d2 = {"Lcom/digobudgets/ui/dashboard/DashboardData;", "", "totalSpent", "", "budget", "Lcom/digobudgets/data/entities/Budget;", "streakDays", "", "topCategory", "", "topCategoryAmount", "expenseCount", "badges", "", "Lcom/digobudgets/ui/dashboard/Badge;", "(DLcom/digobudgets/data/entities/Budget;ILjava/lang/String;DILjava/util/List;)V", "getBadges", "()Ljava/util/List;", "getBudget", "()Lcom/digobudgets/data/entities/Budget;", "getExpenseCount", "()I", "getStreakDays", "getTopCategory", "()Ljava/lang/String;", "getTopCategoryAmount", "()D", "getTotalSpent", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "app_debug"})
public final class DashboardData {
    private final double totalSpent = 0.0;
    @org.jetbrains.annotations.Nullable()
    private final com.digobudgets.data.entities.Budget budget = null;
    private final int streakDays = 0;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String topCategory = null;
    private final double topCategoryAmount = 0.0;
    private final int expenseCount = 0;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.digobudgets.ui.dashboard.Badge> badges = null;
    
    public DashboardData(double totalSpent, @org.jetbrains.annotations.Nullable()
    com.digobudgets.data.entities.Budget budget, int streakDays, @org.jetbrains.annotations.Nullable()
    java.lang.String topCategory, double topCategoryAmount, int expenseCount, @org.jetbrains.annotations.NotNull()
    java.util.List<com.digobudgets.ui.dashboard.Badge> badges) {
        super();
    }
    
    public final double getTotalSpent() {
        return 0.0;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.digobudgets.data.entities.Budget getBudget() {
        return null;
    }
    
    public final int getStreakDays() {
        return 0;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getTopCategory() {
        return null;
    }
    
    public final double getTopCategoryAmount() {
        return 0.0;
    }
    
    public final int getExpenseCount() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.digobudgets.ui.dashboard.Badge> getBadges() {
        return null;
    }
    
    public final double component1() {
        return 0.0;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.digobudgets.data.entities.Budget component2() {
        return null;
    }
    
    public final int component3() {
        return 0;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component4() {
        return null;
    }
    
    public final double component5() {
        return 0.0;
    }
    
    public final int component6() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.digobudgets.ui.dashboard.Badge> component7() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.digobudgets.ui.dashboard.DashboardData copy(double totalSpent, @org.jetbrains.annotations.Nullable()
    com.digobudgets.data.entities.Budget budget, int streakDays, @org.jetbrains.annotations.Nullable()
    java.lang.String topCategory, double topCategoryAmount, int expenseCount, @org.jetbrains.annotations.NotNull()
    java.util.List<com.digobudgets.ui.dashboard.Badge> badges) {
        return null;
    }
    
    @java.lang.Override()
    public boolean equals(@org.jetbrains.annotations.Nullable()
    java.lang.Object other) {
        return false;
    }
    
    @java.lang.Override()
    public int hashCode() {
        return 0;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public java.lang.String toString() {
        return null;
    }
}