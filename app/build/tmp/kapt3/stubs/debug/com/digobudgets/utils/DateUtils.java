package com.digobudgets.utils;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0006\u0010\u0007\u001a\u00020\bJ\u0006\u0010\t\u001a\u00020\bJ\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\bJ\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000bJ\u0016\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\bJ\u000e\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000bJ\u0016\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0014"}, d2 = {"Lcom/digobudgets/utils/DateUtils;", "", "()V", "dateFmt", "Ljava/text/SimpleDateFormat;", "monthFmt", "timeFmt", "currentMonth", "", "currentYear", "endOfMonth", "", "month", "year", "formatDate", "", "ts", "formatMonthYear", "formatTime", "startOfMonth", "app_debug"})
public final class DateUtils {
    @org.jetbrains.annotations.NotNull()
    private static final java.text.SimpleDateFormat dateFmt = null;
    @org.jetbrains.annotations.NotNull()
    private static final java.text.SimpleDateFormat timeFmt = null;
    @org.jetbrains.annotations.NotNull()
    private static final java.text.SimpleDateFormat monthFmt = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.digobudgets.utils.DateUtils INSTANCE = null;
    
    private DateUtils() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String formatDate(long ts) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String formatTime(long ts) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String formatMonthYear(int month, int year) {
        return null;
    }
    
    public final long startOfMonth(int month, int year) {
        return 0L;
    }
    
    public final long endOfMonth(int month, int year) {
        return 0L;
    }
    
    public final int currentMonth() {
        return 0;
    }
    
    public final int currentYear() {
        return 0;
    }
}