package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import com.google.common.base.Optional;

/* JADX INFO: loaded from: classes3.dex */
public final class zzka {
    static volatile Optional zza;
    private static final Object zzb = null;

    static {
        zza = Optional.d();
        zzb = new Object();
    }

    public static boolean zza(Context r5, Uri r6) {
        String r7 = r6.getAuthority();
        boolean r3 = false;
        if ("com.google.android.gms.phenotype".equals(r7) == true) goto L7;
        Log.e("PhenotypeClientHelper", String.valueOf(r7).concat(" is an unsupported authority. Only com.google.android.gms.phenotype authority is supported."));
        return false;
    L7:
        if (zza.h() == true) goto L9;
        Object r8 = zzb;
        monitor-enter(r8);
    L17:
        th = move-exception;
        throw th;
    L13:
        if (zza.h() == false) goto L20;
        boolean r9 = ((Boolean) zza.g()).booleanValue();     // Catch: Throwable -> L17
        monitor-exit(r8);     // Catch: Throwable -> L17
        return r9;
    L20:
        if ("com.google.android.gms".equals(r5.getPackageName()) == true) goto L41;
        PackageManager r4 = r5.getPackageManager();     // Catch: Throwable -> L17
        if (Build.VERSION.SDK_INT >= 29) goto L24;
        int r10 = 0;
    L25:
        ProviderInfo r11 = r4.resolveContentProvider("com.google.android.gms.phenotype", r10);     // Catch: Throwable -> L17
        if (r11 != null) goto L28;
    L34:
        zza = Optional.i(Boolean.valueOf(r3));     // Catch: Throwable -> L17
        monitor-exit(r8);     // Catch: Throwable -> L17
        return ((Boolean) zza.g()).booleanValue();
    L28:
        if ("com.google.android.gms".equals(r11.packageName) == false) goto L34;
    L24:
        r10 = 268435456;
    L41:
        if ((r5.getPackageManager().getApplicationInfo("com.google.android.gms", 0).flags & 129) == 0) goto L34;
        r3 = true;
        goto L34
    L9:
        return ((Boolean) zza.g()).booleanValue();
    }
}
