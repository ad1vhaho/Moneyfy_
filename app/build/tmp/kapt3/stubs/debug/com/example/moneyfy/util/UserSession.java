package com.example.moneyfy.util;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u000b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\nJ\u001e\u0010\f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\u0004J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f"}, d2 = {"Lcom/example/moneyfy/util/UserSession;", "", "()V", "FULL_NAME", "", "PREFS", "USER_ID", "clear", "", "context", "Landroid/content/Context;", "fullName", "save", "userId", "", "app_debug"})
public final class UserSession {
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String PREFS = "moneyfy_session";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String USER_ID = "user_id";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String FULL_NAME = "full_name";
    @org.jetbrains.annotations.NotNull()
    public static final com.example.moneyfy.util.UserSession INSTANCE = null;
    
    private UserSession() {
        super();
    }
    
    public final void save(@org.jetbrains.annotations.NotNull()
    android.content.Context context, int userId, @org.jetbrains.annotations.NotNull()
    java.lang.String fullName) {
    }
    
    public final int userId(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String fullName(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return null;
    }
    
    public final void clear(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
    }
}