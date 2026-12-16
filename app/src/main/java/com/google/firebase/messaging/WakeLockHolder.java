package com.google.firebase.messaging;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import com.google.android.gms.stats.WakeLock;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
final class WakeLockHolder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final long f44321a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object f44322b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static WakeLock f44323c;

    static {
        f44321a = TimeUnit.MINUTES.toMillis(1);
        f44322b = new Object();
    }

    public static /* synthetic */ void a(Intent r3, Task r4) {
        c(r3);
    }

    private static void b(Context r3) {
        if (f44323c != null) goto L6;
        WakeLock r4 = new WakeLock(r3, 1, "wake:com.google.firebase.iid.WakeLockHolder");
        f44323c = r4;
        r4.setReferenceCounted(true);
        return;
    }

    static void c(Intent r3) {
        Object r4 = f44322b;
        monitor-enter(r4);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (f44323c != null) goto L7;
    L11:
        monitor-exit(r4);     // Catch: Throwable -> L9
        return;
    L7:
        if (d(r3) == false) goto L11;
        f(r3, false);     // Catch: Throwable -> L9
        f44323c.release();     // Catch: Throwable -> L9
        goto L11
    }

    static boolean d(Intent r3) {
        return r3.getBooleanExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", false);
    }

    static void e(Context r3, WithinAppServiceConnection r4, final Intent r5) {
        Object r6 = f44322b;
        monitor-enter(r6);
        b(r3);     // Catch: Throwable -> L7
        boolean r7 = d(r5);     // Catch: Throwable -> L7
        f(r5, true);     // Catch: Throwable -> L7
        if (r7 == true) goto L9;
        f44323c.acquire(f44321a);     // Catch: Throwable -> L7
    L9:
        r4.d(r5).addOnCompleteListener(new e0(r5));     // Catch: Throwable -> L7
        monitor-exit(r6);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    private static void f(Intent r3, boolean r4) {
        r3.putExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", r4);
    }

    static ComponentName g(Context r3, Intent r4) {
        Object r5 = f44322b;
        monitor-enter(r5);
        b(r3);     // Catch: Throwable -> L9
        boolean r6 = d(r4);     // Catch: Throwable -> L9
        f(r4, true);     // Catch: Throwable -> L9
        ComponentName r7 = r3.startService(r4);     // Catch: Throwable -> L9
        if (r7 == null) goto L7;
        if (r6 == true) goto L13;
        f44323c.acquire(f44321a);     // Catch: Throwable -> L9
    L13:
        monitor-exit(r5);     // Catch: Throwable -> L9
        return r7;
    L7:
        monitor-exit(r5);     // Catch: Throwable -> L9
        return null;
    L9:
        th = move-exception;
        throw th;
    }
}
