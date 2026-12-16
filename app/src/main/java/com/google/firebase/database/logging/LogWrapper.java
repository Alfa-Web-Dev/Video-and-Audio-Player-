package com.google.firebase.database.logging;

import java.io.PrintWriter;
import java.io.StringWriter;

/* JADX INFO: loaded from: classes4.dex */
public class LogWrapper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Logger f43613a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f43614b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f43615c;

    public LogWrapper(Logger r3, String r4) {
        this(r3, r4, null);
    }

    private static String d(Throwable r3) {
        StringWriter r4 = new StringWriter();
        r3.printStackTrace(new PrintWriter(r4));
        return r4.toString();
    }

    private long g() {
        return System.currentTimeMillis();
    }

    private String h(String r3, Object... r4) {
        if (r4.length <= 0) goto L6;
        r3 = String.format(r3, r4);
    L6:
        if (this.f43615c != null) goto L9;
        return r3;
    L9:
        return this.f43615c + " - " + r3;
    }

    public void a(String r7, Throwable r8, Object... r9) {
        if (f() == false) goto L9;
        String r10 = h(r7, r9);
        if (r8 == null) goto L7;
        r10 = r10 + "\n" + d(r8);
    L7:
        this.f43613a.a(Logger.Level.f43616a, this.f43614b, r10, g());
        return;
    }

    public void b(String r3, Object... r4) {
        a(r3, null, r4);
    }

    public void c(String r8, Throwable r9) {
        this.f43613a.a(Logger.Level.f43619d, this.f43614b, h(r8, new Object[0]) + "\n" + d(r9), g());
    }

    public void e(String r7) {
        this.f43613a.a(Logger.Level.f43617b, this.f43614b, h(r7, new Object[0]), g());
    }

    public boolean f() {
        if (this.f43613a.getLogLevel().ordinal() > Logger.Level.f43616a.ordinal()) goto L6;
        return true;
    L6:
        return false;
    }

    public void i(String r3) {
        j(r3, null);
    }

    public void j(String r7, Throwable r8) {
        String r9 = h(r7, new Object[0]);
        if (r8 == null) goto L5;
        r9 = r9 + "\n" + d(r8);
    L5:
        this.f43613a.a(Logger.Level.f43618c, this.f43614b, r9, g());
    }

    public LogWrapper(Logger r3, String r4, String r5) {
        this.f43613a = r3;
        this.f43614b = r4;
        this.f43615c = r5;
    }
}
