package com.example.moneyfy.util;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tJ\u001e\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006J\u0016\u0010\f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006J\u0016\u0010\r\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006\u00a8\u0006\u000e"}, d2 = {"Lcom/example/moneyfy/util/BudgetUtils;", "", "()V", "badgeFor", "", "totalSpent", "", "maxGoal", "expenseCount", "", "budgetMessage", "minGoal", "progressPercent", "spendingTip", "app_debug"})
public final class BudgetUtils {
    @org.jetbrains.annotations.NotNull()
    public static final com.example.moneyfy.util.BudgetUtils INSTANCE = null;
    
    private BudgetUtils() {
        super();
    }
    
    public final int progressPercent(double totalSpent, double maxGoal) {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String budgetMessage(double totalSpent, double minGoal, double maxGoal) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String badgeFor(double totalSpent, double maxGoal, int expenseCount) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String spendingTip(double totalSpent, double maxGoal) {
        return null;
    }
}