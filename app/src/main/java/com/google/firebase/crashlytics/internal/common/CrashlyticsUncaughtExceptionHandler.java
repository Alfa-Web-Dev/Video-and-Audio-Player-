package com.google.firebase.crashlytics.internal.common;

import com.google.firebase.crashlytics.internal.CrashlyticsNativeComponent;
import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.settings.SettingsProvider;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
class CrashlyticsUncaughtExceptionHandler implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CrashListener f42117a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SettingsProvider f42118b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Thread.UncaughtExceptionHandler f42119c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final CrashlyticsNativeComponent f42120d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AtomicBoolean f42121e;

    interface CrashListener {
        void a(SettingsProvider r3, Thread r4, Throwable r5);
    }

    public CrashlyticsUncaughtExceptionHandler(CrashListener r3, SettingsProvider r4, Thread.UncaughtExceptionHandler r5, CrashlyticsNativeComponent r6) {
        this.f42117a = r3;
        this.f42118b = r4;
        this.f42119c = r5;
        this.f42121e = new AtomicBoolean(false);
        this.f42120d = r6;
    }

    private boolean b(Thread r3, Throwable r4) {
        if (r3 != null) goto L6;
        Logger.f().d("Crashlytics will not record uncaught exception; null thread");
        return false;
    L6:
        if (r4 != null) goto L10;
        Logger.f().d("Crashlytics will not record uncaught exception; null throwable");
        return false;
    L10:
        if (this.f42120d.c() == false) goto L13;
        Logger.f().b("Crashlytics will not record uncaught exception; native crash exists for session.");
        return false;
    L13:
        return true;
    }

    boolean a() {
        return this.f42121e.get();
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread r8, Throwable r9) {
        this.f42121e.set(true);
    L8:
        e = move-exception;
        Logger.f().e("An error occurred in the uncaught exception handler", e);     // Catch: Throwable -> L6
        if (this.f42119c != null) goto L13;
    L14:
        Logger.f().b("Completed exception processing, but no default exception handler.");
        System.exit(1);
    L15:
        this.f42121e.set(false);
        return;
    L13:
        Logger.f().b("Completed exception processing. Invoking default exception handler.");
        this.f42119c.uncaughtException(r8, r9);
        goto L15
    L4:
        if (b(r8, r9) == false) goto L10;
        this.f42117a.a(this.f42118b, r8, r9);     // Catch: Throwable -> L6 Exception -> L8
    L12:
        if (this.f42119c == null) goto L14;
    L10:
        Logger.f().b("Uncaught exception will not be recorded by Crashlytics.");     // Catch: Throwable -> L6 Exception -> L8
    L6:
        th = move-exception;
        if (this.f42119c == null) goto L24;
        Logger.f().b("Completed exception processing. Invoking default exception handler.");
        this.f42119c.uncaughtException(r8, r9);
    L25:
        this.f42121e.set(false);
        throw th;
    L24:
        Logger.f().b("Completed exception processing, but no default exception handler.");
        System.exit(1);
        goto L25
    }
}
