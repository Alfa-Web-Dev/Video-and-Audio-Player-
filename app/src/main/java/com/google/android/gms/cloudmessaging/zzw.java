package com.google.android.gms.cloudmessaging;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.util.Log;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.common.wrappers.Wrappers;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzw {
    private final Context zza;
    private int zzb;
    private int zzc;

    public zzw(Context r3) {
        this.zzc = 0;
        this.zza = r3;
    }

    public final synchronized int zza() {
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (this.zzb == 0) goto L21;
    L14:
        int r3 = this.zzb;     // Catch: Throwable -> L8
        monitor-exit(this);
        return r3;
    L21:
        PackageInfo r4 = Wrappers.packageManager(this.zza).getPackageInfo("com.google.android.gms", 0);     // Catch: Throwable -> L8 PackageManager.NameNotFoundException -> L10
    L12:
        if (r4 == null) goto L14;
        this.zzb = r4.versionCode;     // Catch: Throwable -> L8
        goto L14
    L10:
        e = move-exception;
        Log.w("Metadata", "Failed to find package ".concat(e.toString()));     // Catch: Throwable -> L8
        r4 = null;
        goto L12
    }

    public final synchronized int zzb() {
        monitor-enter(this);
        int r3 = this.zzc;     // Catch: Throwable -> L12
        if (r3 == 0) goto L7;
        monitor-exit(this);
        return r3;
    L7:
        Context r4 = this.zza;     // Catch: Throwable -> L12
        PackageManager r5 = r4.getPackageManager();     // Catch: Throwable -> L12
        if (Wrappers.packageManager(r4).checkPermission("com.google.android.c2dm.permission.SEND", "com.google.android.gms") != (-1)) goto L14;
        Log.e("Metadata", "Google Play services missing or without correct permission.");     // Catch: Throwable -> L12
        monitor-exit(this);
        return 0;
    L14:
        int r6 = 1;
        if (PlatformVersion.isAtLeastO() == true) goto L21;
        Intent r7 = new Intent("com.google.android.c2dm.intent.REGISTER");     // Catch: Throwable -> L12
        r7.setPackage("com.google.android.gms");     // Catch: Throwable -> L12
        List<ResolveInfo> r8 = r5.queryIntentServices(r7, 0);     // Catch: Throwable -> L12
        if (r8 == null) goto L21;
        if (r8.isEmpty() == true) goto L21;
    L26:
        this.zzc = r6;     // Catch: Throwable -> L12
        monitor-exit(this);
        return r6;
    L21:
        Intent r9 = new Intent("com.google.iid.TOKEN_REQUEST");     // Catch: Throwable -> L12
        r9.setPackage("com.google.android.gms");     // Catch: Throwable -> L12
        List<ResolveInfo> r10 = r5.queryBroadcastReceivers(r9, 0);     // Catch: Throwable -> L12
        if (r10 != null) goto L24;
    L29:
        Log.w("Metadata", "Failed to resolve IID implementation package, falling back");     // Catch: Throwable -> L12
        if (true != PlatformVersion.isAtLeastO()) goto L33;
        r6 = 2;
    L33:
        this.zzc = r6;     // Catch: Throwable -> L12
        monitor-exit(this);
        return r6;
    L24:
        if (r10.isEmpty() == true) goto L29;
        r6 = 2;
    L12:
        th = move-exception;
        throw th;
    }
}
