package com.google.android.gms.common.wrappers;

import ads_mobile_sdk.hm4;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.util.PlatformVersion;

/* JADX INFO: loaded from: classes3.dex */
@KeepForSdk
public class InstantApps {
    private static Context zza;

    @Nullable
    private static Boolean zzb;

    public InstantApps() {
    }

    @KeepForSdk
    public static synchronized boolean isInstantApp(@NonNull Context r4) {
        monitor-enter(InstantApps.class);
        Context r3 = r4.getApplicationContext();     // Catch: Throwable -> L13
        Context r5 = zza;     // Catch: Throwable -> L13
        if (r5 == null) goto L16;
        Boolean r6 = zzb;     // Catch: Throwable -> L13
        if (r6 == null) goto L16;
        if (r5 != r3) goto L16;
        boolean r7 = r6.booleanValue();     // Catch: Throwable -> L13
        monitor-exit(InstantApps.class);
        return r7;
    L16:
        zzb = null;     // Catch: Throwable -> L13
        if (PlatformVersion.isAtLeastO() == false) goto L29;
        zzb = Boolean.valueOf(hm4.a(r3.getPackageManager()));     // Catch: Throwable -> L13
    L23:
        zza = r3;     // Catch: Throwable -> L13
        boolean r8 = zzb.booleanValue();     // Catch: Throwable -> L13
        monitor-exit(InstantApps.class);
        return r8;
    L29:
        r4.getClassLoader().loadClass("com.google.android.instantapps.supervisor.InstantAppsRuntime");     // Catch: Throwable -> L13 ClassNotFoundException -> L22
        zzb = Boolean.TRUE;     // Catch: Throwable -> L13 ClassNotFoundException -> L22
    L22:
        zzb = Boolean.FALSE;     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        throw th;
    }
}
