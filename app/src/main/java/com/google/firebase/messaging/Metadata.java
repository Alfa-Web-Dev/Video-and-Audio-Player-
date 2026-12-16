package com.google.firebase.messaging;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.util.Log;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.firebase.FirebaseApp;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
class Metadata {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f44260a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f44261b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f44262c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f44263d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f44264e;

    Metadata(Context r3) {
        this.f44264e = 0;
        this.f44260a = r3;
    }

    static String c(FirebaseApp r3) {
        String r4 = r3.n().e();
        if (r4 == null) goto L5;
        return r4;
    L5:
        String r5 = r3.n().c();
        if (r5.startsWith("1:") == true) goto L8;
        return r5;
    L8:
        String[] r6 = r5.split(":");
        if (r6.length >= 2) goto L11;
        return null;
    L11:
        String r7 = r6[1];
        if (r7.isEmpty() == false) goto L14;
        return null;
    L14:
        return r7;
    }

    private PackageInfo f(String r3) {
        return this.f44260a.getPackageManager().getPackageInfo(r3, 0);
    L4:
        e = move-exception;
        Log.w("FirebaseMessaging", "Failed to find package " + e);
        return null;
    }

    private synchronized void h() {
        monitor-enter(this);
        PackageInfo r3 = f(this.f44260a.getPackageName());     // Catch: Throwable -> L7
        if (r3 == null) goto L9;
        this.f44261b = Integer.toString(r3.versionCode);     // Catch: Throwable -> L7
        this.f44262c = r3.versionName;     // Catch: Throwable -> L7
    L9:
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    synchronized String a() {
        monitor-enter(this);
    L6:
        th = move-exception;
        throw th;
    L4:
        if (this.f44261b != null) goto L8;
        h();     // Catch: Throwable -> L6
    L8:
        String r3 = this.f44261b;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    }

    synchronized String b() {
        monitor-enter(this);
    L6:
        th = move-exception;
        throw th;
    L4:
        if (this.f44262c != null) goto L8;
        h();     // Catch: Throwable -> L6
    L8:
        String r3 = this.f44262c;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    }

    synchronized int d() {
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (this.f44263d != 0) goto L10;
        PackageInfo r3 = f("com.google.android.gms");     // Catch: Throwable -> L8
        if (r3 == null) goto L10;
        this.f44263d = r3.versionCode;     // Catch: Throwable -> L8
    L10:
        int r4 = this.f44263d;     // Catch: Throwable -> L8
        monitor-exit(this);
        return r4;
    }

    synchronized int e() {
        monitor-enter(this);
        int r3 = this.f44264e;     // Catch: Throwable -> L12
        if (r3 == 0) goto L7;
        monitor-exit(this);
        return r3;
    L7:
        PackageManager r4 = this.f44260a.getPackageManager();     // Catch: Throwable -> L12
        if (r4.checkPermission("com.google.android.c2dm.permission.SEND", "com.google.android.gms") != (-1)) goto L15;
        Log.e("FirebaseMessaging", "Google Play services missing or without correct permission.");     // Catch: Throwable -> L12
        monitor-exit(this);
        return 0;
    L15:
        if (PlatformVersion.isAtLeastO() == true) goto L23;
        Intent r5 = new Intent("com.google.android.c2dm.intent.REGISTER");     // Catch: Throwable -> L12
        r5.setPackage("com.google.android.gms");     // Catch: Throwable -> L12
        List<ResolveInfo> r6 = r4.queryIntentServices(r5, 0);     // Catch: Throwable -> L12
        if (r6 == null) goto L23;
        if (r6.size() <= 0) goto L23;
        this.f44264e = 1;     // Catch: Throwable -> L12
        monitor-exit(this);
        return 1;
    L23:
        Intent r7 = new Intent("com.google.iid.TOKEN_REQUEST");     // Catch: Throwable -> L12
        r7.setPackage("com.google.android.gms");     // Catch: Throwable -> L12
        List<ResolveInfo> r8 = r4.queryBroadcastReceivers(r7, 0);     // Catch: Throwable -> L12
        if (r8 != null) goto L26;
    L30:
        Log.w("FirebaseMessaging", "Failed to resolve IID implementation package, falling back");     // Catch: Throwable -> L12
        if (PlatformVersion.isAtLeastO() == false) goto L33;
        this.f44264e = 2;     // Catch: Throwable -> L12
    L34:
        int r9 = this.f44264e;     // Catch: Throwable -> L12
        monitor-exit(this);
        return r9;
    L33:
        this.f44264e = 1;     // Catch: Throwable -> L12
        goto L34
    L26:
        if (r8.size() <= 0) goto L30;
        this.f44264e = 2;     // Catch: Throwable -> L12
        monitor-exit(this);
        return 2;
    L12:
        th = move-exception;
        throw th;
    }

    boolean g() {
        if (e() == 0) goto L6;
        return true;
    L6:
        return false;
    }
}
