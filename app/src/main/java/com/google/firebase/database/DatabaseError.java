package com.google.firebase.database;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class DatabaseError {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Map f42816d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Map f42817e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f42818a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f42819b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f42820c;

    static {
        HashMap r3 = new HashMap();
        f42816d = r3;
        r3.put(-1, "The transaction needs to be run again with current data");
        r3.put(-2, "The server indicated that this operation failed");
        r3.put(-3, "This client does not have permission to perform this operation");
        r3.put(-4, "The operation had to be aborted due to a network disconnect");
        r3.put(-6, "The supplied auth token has expired");
        r3.put(-7, "The supplied auth token was invalid");
        r3.put(-8, "The transaction had too many retries");
        r3.put(-9, "The transaction was overridden by a subsequent set");
        r3.put(-10, "The service is unavailable");
        r3.put(-11, "User code called from the Firebase Database runloop threw an exception:\n");
        r3.put(-24, "The operation could not be performed due to a network error");
        r3.put(-25, "The write was canceled by the user.");
        r3.put(-999, "An unknown error occurred");
        HashMap r4 = new HashMap();
        f42817e = r4;
        r4.put("datastale", -1);
        r4.put("failure", -2);
        r4.put("permission_denied", -3);
        r4.put("disconnected", -4);
        r4.put("expired_token", -6);
        r4.put("invalid_token", -7);
        r4.put("maxretries", -8);
        r4.put("overriddenbyset", -9);
        r4.put("unavailable", -10);
        r4.put("network_error", -24);
        r4.put("write_canceled", -25);
    }

    private DatabaseError(int r3, String r4) {
        this(r3, r4, null);
    }

    public static DatabaseError a(int r3) {
        Map r4 = f42816d;
        if (r4.containsKey(Integer.valueOf(r3)) == false) goto L7;
        return new DatabaseError(r3, (String) r4.get(Integer.valueOf(r3)), null);
    L7:
        throw new IllegalArgumentException("Invalid Firebase Database error code: " + r3);
    }

    public static DatabaseError b(Throwable r4) {
        StringWriter r3 = new StringWriter();
        r4.printStackTrace(new PrintWriter(r3));
        return new DatabaseError(-11, ((String) f42816d.get(-11)) + r3.toString());
    }

    public static DatabaseError c(String r3) {
        return d(r3, null);
    }

    public static DatabaseError d(String r3, String r4) {
        return e(r3, r4, null);
    }

    public static DatabaseError e(String r3, String r4, String r5) {
        Integer r6 = (Integer) f42817e.get(r3.toLowerCase(Locale.US));
        if (r6 != null) goto L5;
        r6 = -999;
    L5:
        if (r4 != null) goto L8;
        r4 = (String) f42816d.get(r6);
    L8:
        return new DatabaseError(r6.intValue(), r4, r5);
    }

    public int f() {
        return this.f42818a;
    }

    public String g() {
        return this.f42819b;
    }

    public DatabaseException h() {
        return new DatabaseException("Firebase Database error: " + this.f42819b);
    }

    public String toString() {
        return "DatabaseError: " + this.f42819b;
    }

    private DatabaseError(int r3, String r4, String r5) {
        this.f42818a = r3;
        this.f42819b = r4;
        if (r5 != null) goto L5;
        r5 = "";
    L5:
        this.f42820c = r5;
    }
}
