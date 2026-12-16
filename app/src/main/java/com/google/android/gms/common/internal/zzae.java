package com.google.android.gms.common.internal;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.Nullable;
import com.google.android.gms.common.wrappers.Wrappers;

/* JADX INFO: loaded from: classes3.dex */
public final class zzae {
    private static final Object zza = null;
    private static boolean zzb;

    @Nullable
    private static String zzc;
    private static int zzd;

    static {
        zza = new Object();
    }

    @Nullable
    public static String zza(Context r3) {
        zzc(r3);
        return zzc;
    }

    public static int zzb(Context r3) {
        zzc(r3);
        return zzd;
    }

    private static void zzc(Context r3) {
        Object r4 = zza;
        monitor-enter(r4);
    L8:
        th = move-exception;
        throw th;
    L5:
        if (zzb == false) goto L10;
        monitor-exit(r4);     // Catch: Throwable -> L8
        return;
    L10:
        zzb = true;     // Catch: Throwable -> L8
        String r5 = r3.getPackageName();     // Catch: Throwable -> L8
        Bundle r6 = Wrappers.packageManager(r3).getApplicationInfo(r5, 128).metaData;     // Catch: Throwable -> L8 PackageManager.NameNotFoundException -> L18
        if (r6 != null) goto L16;
        monitor-exit(r4);     // Catch: Throwable -> L8
        return;
    L16:
        zzc = r6.getString("com.google.app.id");     // Catch: Throwable -> L8 PackageManager.NameNotFoundException -> L18
        zzd = r6.getInt("com.google.android.gms.version");     // Catch: Throwable -> L8 PackageManager.NameNotFoundException -> L18
    L20:
        monitor-exit(r4);     // Catch: Throwable -> L8
        return;
    L18:
        e = move-exception;
        Log.wtf("MetadataValueReader", "This should never happen.", e);     // Catch: Throwable -> L8
        goto L20
    }
}
