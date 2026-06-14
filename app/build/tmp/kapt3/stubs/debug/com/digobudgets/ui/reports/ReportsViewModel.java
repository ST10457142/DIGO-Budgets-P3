package com.digobudgets.ui.reports;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J*\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00062\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fJ$\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00062\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0010"}, d2 = {"Lcom/digobudgets/ui/reports/ReportsViewModel;", "Landroidx/lifecycle/ViewModel;", "repo", "Lcom/digobudgets/repository/AppRepository;", "(Lcom/digobudgets/repository/AppRepository;)V", "getCategoryTotals", "Landroidx/lifecycle/LiveData;", "", "Lcom/digobudgets/ui/reports/CategoryTotalItem;", "userId", "", "start", "", "end", "getReportData", "Lcom/digobudgets/ui/reports/ReportData;", "app_debug"})
public final class ReportsViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.digobudgets.repository.AppRepository repo = null;
    
    public ReportsViewModel(@org.jetbrains.annotations.NotNull()
    com.digobudgets.repository.AppRepository repo) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.digobudgets.ui.reports.CategoryTotalItem>> getCategoryTotals(int userId, long start, long end) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<com.digobudgets.ui.reports.ReportData> getReportData(int userId, long start, long end) {
        return null;
    }
}