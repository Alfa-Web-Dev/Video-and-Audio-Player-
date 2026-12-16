package com.google.firebase.messaging;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.util.Log;
import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.ArrayDeque;
import java.util.Queue;

/* JADX INFO: loaded from: classes4.dex */
@KeepForSdk
public class ServiceStarter {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static ServiceStarter f44272e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f44273a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Boolean f44274b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Boolean f44275c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Queue f44276d;

    private ServiceStarter() {
        this.f44273a = null;
        this.f44274b = null;
        this.f44275c = null;
        this.f44276d = new ArrayDeque();
    }

    private int a(Context r5, Intent r6) {
        String r3 = f(r5, r6);
        if (r3 != null) goto L5;
    L26:
    L11:
        e = move-exception;
        Log.e("FirebaseMessaging", "Failed to start service while in background: " + e);
        return 402;
    L13:
        e = move-exception;
        Log.e("FirebaseMessaging", "Error while delivering the message to the serviceIntent", e);
        return 401;
    L9:
        if (e(r5) == false) goto L15;
        ComponentName r7 = WakeLockHolder.g(r5, r6);     // Catch: IllegalStateException -> L11 SecurityException -> L13
    L16:
        if (r7 != null) goto L20;
        Log.e("FirebaseMessaging", "Error while delivering the message: ServiceIntent not found.");     // Catch: IllegalStateException -> L11 SecurityException -> L13
        return 404;
    L20:
        return -1;
    L15:
        r7 = r5.startService(r6);     // Catch: IllegalStateException -> L11 SecurityException -> L13
        Log.d("FirebaseMessaging", "Missing wake lock permission, service start may be delayed");     // Catch: IllegalStateException -> L11 SecurityException -> L13
        goto L16
    L5:
        if (Log.isLoggable("FirebaseMessaging", 3) == false) goto L7;
        Log.d("FirebaseMessaging", "Restricting intent to a specific service: " + r3);
    L7:
        r6.setClassName(r5.getPackageName(), r3);
        goto L26
    }

    static synchronized ServiceStarter b() {
        monitor-enter(ServiceStarter.class);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (f44272e != null) goto L9;
        f44272e = new ServiceStarter();     // Catch: Throwable -> L7
    L9:
        ServiceStarter r3 = f44272e;     // Catch: Throwable -> L7
        monitor-exit(ServiceStarter.class);
        return r3;
    }

    private synchronized String f(Context r4, Intent r5) {
        monitor-enter(this);
        String r3 = this.f44273a;     // Catch: Throwable -> L20
        if (r3 == null) goto L7;
        monitor-exit(this);
        return r3;
    L7:
        ResolveInfo r6 = r4.getPackageManager().resolveService(r5, 0);     // Catch: Throwable -> L20
        if (r6 == null) goto L29;
        ServiceInfo r7 = r6.serviceInfo;     // Catch: Throwable -> L20
        if (r7 == null) goto L29;
        if (r4.getPackageName().equals(r7.packageName) == false) goto L26;
        String r8 = r7.name;     // Catch: Throwable -> L20
        if (r8 == null) goto L26;
        if (r8.startsWith(".") == false) goto L22;
        this.f44273a = r4.getPackageName() + r7.name;     // Catch: Throwable -> L20
    L23:
        String r9 = this.f44273a;     // Catch: Throwable -> L20
        monitor-exit(this);
        return r9;
    L22:
        this.f44273a = r7.name;     // Catch: Throwable -> L20
    L26:
        Log.e("FirebaseMessaging", "Error resolving target intent service, skipping classname enforcement. Resolved service was: " + r7.packageName + "/" + r7.name);     // Catch: Throwable -> L20
        monitor-exit(this);
        return null;
    L29:
        Log.e("FirebaseMessaging", "Failed to resolve target intent service, skipping classname enforcement");     // Catch: Throwable -> L20
        monitor-exit(this);
        return null;
    L20:
        th = move-exception;
        throw th;
    }

    Intent c() {
        return (Intent) this.f44276d.poll();
    }

    boolean d(Context r3) {
        if (this.f44275c != null) goto L10;
        if (r3.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") != 0) goto L7;
        boolean r4 = true;
    L8:
        this.f44275c = Boolean.valueOf(r4);
        goto L10
    L7:
        r4 = false;
    L10:
        if (this.f44274b.booleanValue() == true) goto L15;
        if (Log.isLoggable("FirebaseMessaging", 3) == false) goto L15;
        Log.d("FirebaseMessaging", "Missing Permission: android.permission.ACCESS_NETWORK_STATE this should normally be included by the manifest merger, but may needed to be manually added to your manifest");
    L15:
        return this.f44275c.booleanValue();
    }

    boolean e(Context r3) {
        if (this.f44274b != null) goto L10;
        if (r3.checkCallingOrSelfPermission("android.permission.WAKE_LOCK") != 0) goto L7;
        boolean r4 = true;
    L8:
        this.f44274b = Boolean.valueOf(r4);
        goto L10
    L7:
        r4 = false;
    L10:
        if (this.f44274b.booleanValue() == true) goto L15;
        if (Log.isLoggable("FirebaseMessaging", 3) == false) goto L15;
        Log.d("FirebaseMessaging", "Missing Permission: android.permission.WAKE_LOCK this should normally be included by the manifest merger, but may needed to be manually added to your manifest");
    L15:
        return this.f44274b.booleanValue();
    }

    public int g(Context r3, Intent r4) {
        if (Log.isLoggable("FirebaseMessaging", 3) == false) goto L5;
        Log.d("FirebaseMessaging", "Starting service");
    L5:
        this.f44276d.offer(r4);
        Intent r5 = new Intent("com.google.firebase.MESSAGING_EVENT");
        r5.setPackage(r3.getPackageName());
        return a(r3, r5);
    }
}
