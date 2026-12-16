package com.google.firebase.crashlytics.internal;

import android.util.Log;

/* JADX INFO: loaded from: classes4.dex */
public class Logger {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final Logger f41991c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f41992a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f41993b;

    static {
        f41991c = new Logger("FirebaseCrashlytics");
    }

    public Logger(String r3) {
        this.f41992a = r3;
        this.f41993b = 4;
    }

    private boolean a(int r3) {
        if (this.f41993b > r3) goto L5;
        return true;
    L5:
        if (Log.isLoggable(this.f41992a, r3) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public static Logger f() {
        return f41991c;
    }

    public void b(String r3) {
        c(r3, null);
    }

    public void c(String r3, Throwable r4) {
        if (a(3) == false) goto L6;
        Log.d(this.f41992a, r3, r4);
        return;
    }

    public void d(String r3) {
        e(r3, null);
    }

    public void e(String r3, Throwable r4) {
        if (a(6) == false) goto L6;
        Log.e(this.f41992a, r3, r4);
        return;
    }

    public void g(String r3) {
        h(r3, null);
    }

    public void h(String r3, Throwable r4) {
        if (a(4) == false) goto L6;
        Log.i(this.f41992a, r3, r4);
        return;
    }

    public void i(String r3) {
        j(r3, null);
    }

    public void j(String r3, Throwable r4) {
        if (a(2) == false) goto L6;
        Log.v(this.f41992a, r3, r4);
        return;
    }

    public void k(String r3) {
        l(r3, null);
    }

    public void l(String r3, Throwable r4) {
        if (a(5) == false) goto L6;
        Log.w(this.f41992a, r3, r4);
        return;
    }
}
