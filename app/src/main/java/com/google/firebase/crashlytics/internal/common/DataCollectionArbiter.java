package com.google.firebase.crashlytics.internal.common;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.FirebaseApp;
import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.concurrency.CrashlyticsTasks;

/* JADX INFO: loaded from: classes4.dex */
public class DataCollectionArbiter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SharedPreferences f42122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final FirebaseApp f42123b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f42124c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    TaskCompletionSource f42125d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f42126e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f42127f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Boolean f42128g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final TaskCompletionSource f42129h;

    public DataCollectionArbiter(FirebaseApp r3) {
        Object r4 = new Object();
        this.f42124c = r4;
        this.f42125d = new TaskCompletionSource();
        this.f42126e = false;
        this.f42127f = false;
        this.f42129h = new TaskCompletionSource();
        Context r5 = r3.k();
        this.f42123b = r3;
        this.f42122a = CommonUtils.q(r5);
        Boolean r6 = b();
        if (r6 != null) goto L5;
        r6 = a(r5);
    L5:
        this.f42128g = r6;
        monitor-enter(r4);
    L10:
        th = move-exception;
        throw th;
    L8:
        if (d() == false) goto L12;
        this.f42125d.trySetResult(null);     // Catch: Throwable -> L10
        this.f42126e = true;     // Catch: Throwable -> L10
    L12:
        monitor-exit(r4);     // Catch: Throwable -> L10
    }

    private Boolean a(Context r3) {
        Boolean r4 = g(r3);
        if (r4 != null) goto L6;
        this.f42127f = false;
        return null;
    L6:
        this.f42127f = true;
        return Boolean.valueOf(Boolean.TRUE.equals(r4));
    }

    private Boolean b() {
        if (this.f42122a.contains("firebase_crashlytics_collection_enabled") == false) goto L6;
        this.f42127f = false;
        return Boolean.valueOf(this.f42122a.getBoolean("firebase_crashlytics_collection_enabled", true));
    L6:
        return null;
    }

    private boolean e() {
        return this.f42123b.t();
    L4:
        return false;
    }

    private void f(boolean r4) {
        if (r4 == false) goto L4;
        String r5 = "ENABLED";
    L6:
        if (this.f42128g != null) goto L9;
        String r3 = "global Firebase setting";
    L12:
        Logger.f().b(String.format("Crashlytics automatic data collection %s by %s.", new Object[]{r5, r3}));
        return;
    L9:
        if (this.f42127f == false) goto L11;
        r3 = "firebase_crashlytics_collection_enabled manifest flag";
        goto L12
    L11:
        r3 = "API";
        goto L12
    L4:
        r5 = "DISABLED";
        goto L6
    }

    private static Boolean g(Context r3) {
        PackageManager r4 = r3.getPackageManager();     // Catch: PackageManager.NameNotFoundException -> L13
        if (r4 == null) goto L19;
        ApplicationInfo r5 = r4.getApplicationInfo(r3.getPackageName(), 128);     // Catch: PackageManager.NameNotFoundException -> L13
        if (r5 == null) goto L20;
        Bundle r6 = r5.metaData;     // Catch: PackageManager.NameNotFoundException -> L13
        if (r6 != null) goto L10;
        return null;
    L10:
        if (r6.containsKey("firebase_crashlytics_collection_enabled") == false) goto L22;
        return Boolean.valueOf(r5.metaData.getBoolean("firebase_crashlytics_collection_enabled"));
    L22:
        return null;
    L20:
        return null;
    L19:
        return null;
    L13:
        e = move-exception;
        Logger.f().e("Could not read data collection permission from manifest", e);
        return null;
    }

    private static void i(SharedPreferences r3, Boolean r4) {
        SharedPreferences.Editor r5 = r3.edit();
        if (r4 == null) goto L5;
        r5.putBoolean("firebase_crashlytics_collection_enabled", r4.booleanValue());
    L6:
        r5.apply();
        return;
    L5:
        r5.remove("firebase_crashlytics_collection_enabled");
        goto L6
    }

    public void c(boolean r3) {
        if (r3 == false) goto L6;
        this.f42129h.trySetResult(null);
        return;
    L6:
        throw new IllegalStateException("An invalid data collection token was used.");
    }

    public synchronized boolean d() {
        monitor-enter(this);
        Boolean r3 = this.f42128g;     // Catch: Throwable -> L6
        if (r3 == null) goto L8;
        boolean r4 = r3.booleanValue();     // Catch: Throwable -> L6
    L9:
        f(r4);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r4;
    L8:
        r4 = e();     // Catch: Throwable -> L6
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized void h(Boolean r3) {
        monitor-enter(this);
        if (r3 != null) goto L32;
    L8:
        if (r3 == null) goto L10;
        Boolean r4 = r3;
    L11:
        this.f42128g = r4;     // Catch: Throwable -> L6
        i(this.f42122a, r3);     // Catch: Throwable -> L6
        Object r5 = this.f42124c;     // Catch: Throwable -> L6
        monitor-enter(r5);     // Catch: Throwable -> L6
    L18:
        th = move-exception;
        throw th;     // Catch: Throwable -> L6
    L6:
        th = move-exception;
        throw th;
    L14:
        if (d() == false) goto L21;
        if (this.f42126e == true) goto L23;
        this.f42125d.trySetResult(null);     // Catch: Throwable -> L18
        this.f42126e = true;     // Catch: Throwable -> L18
    L23:
        monitor-exit(r5);     // Catch: Throwable -> L18
        monitor-exit(this);
        return;
    L21:
        if (this.f42126e == false) goto L23;
        this.f42125d = new TaskCompletionSource();     // Catch: Throwable -> L18
        this.f42126e = false;     // Catch: Throwable -> L18
        goto L23
    L10:
        r4 = a(this.f42123b.k());     // Catch: Throwable -> L6
        goto L11
    L32:
        this.f42127f = false;     // Catch: Throwable -> L6
        goto L8
    }

    public Task j() {
        Object r3 = this.f42124c;
        monitor-enter(r3);
        Task r4 = this.f42125d.getTask();     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        return r4;
    L7:
        th = move-exception;
        throw th;
    }

    public Task k() {
        return CrashlyticsTasks.b(this.f42129h.getTask(), j());
    }
}
