package com.google.android.gms.common.util;

import android.os.Build;
import android.os.Process;
import android.os.StrictMode;
import com.apm.insight.l.o;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.common.zzi;
import com.google.android.gms.internal.common.zzj;
import com.google.android.gms.internal.common.zzx;
import com.google.android.gms.internal.common.zzy;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@KeepForSdk
public class ProcessUtils {

    @Nullable
    private static String zza;
    private static int zzb;

    @Nullable
    private static Boolean zzc;

    static {
    }

    private ProcessUtils() {
    }

    @androidx.annotation.Nullable
    @KeepForSdk
    public static String getMyProcessName() {
        if (zza != null) goto L30;
        if (Build.VERSION.SDK_INT < 28) goto L7;
        zza = o.a();
        goto L30
    L7:
        int r3 = zzb;
        if (r3 != 0) goto L10;
        r3 = Process.myPid();
        zzb = r3;
    L10:
        String r4 = null;
        r4 = null;
        r4 = null;
        BufferedReader r5 = null;
        if (r3 > 0) goto L34;
    L28:
        zza = r4;
        goto L30
    L34:
        StringBuilder r6 = new StringBuilder(String.valueOf(r3).length() + 14);     // Catch: Throwable -> L20 IOException -> L27
        r6.append("/proc/");     // Catch: Throwable -> L20 IOException -> L27
        r6.append(r3);     // Catch: Throwable -> L20 IOException -> L27
        r6.append("/cmdline");     // Catch: Throwable -> L20 IOException -> L27
        String r7 = r6.toString();     // Catch: Throwable -> L20 IOException -> L27
        StrictMode.ThreadPolicy r8 = StrictMode.allowThreadDiskReads();     // Catch: Throwable -> L20 IOException -> L27
        BufferedReader r9 = new BufferedReader(new FileReader(r7));     // Catch: Throwable -> L22
        StrictMode.setThreadPolicy(r8);     // Catch: Throwable -> L20 IOException -> L27
        String r10 = r9.readLine();     // Catch: IOException -> L31 Throwable -> L18
        Preconditions.checkNotNull(r10);     // Catch: IOException -> L31 Throwable -> L18
        r4 = r10.trim();     // Catch: IOException -> L31 Throwable -> L18
    L18:
        th = th;
        r5 = r9;
    L25:
        IOUtils.closeQuietly(r5);
        throw th;
    L17:
        IOUtils.closeQuietly(r9);
        goto L28
    L22:
        th = move-exception;
        StrictMode.setThreadPolicy(r8);     // Catch: Throwable -> L20 IOException -> L27
        throw th;     // Catch: Throwable -> L20 IOException -> L27
    L27:
        r9 = null;
    L20:
        th = th;
    L30:
        return zza;
    }

    public static boolean zza() {
        Boolean r3 = zzc;
        if (r3 != null) goto L15;
        if (PlatformVersion.isAtLeastP() == false) goto L16;
        r3 = Boolean.valueOf(a.a());
    L13:
        zzc = r3;
        goto L15
    L16:
        Object r4 = zzj.zza(Process.class, "isIsolated", new zzi[0]);     // Catch: ReflectiveOperationException -> L12
        Object[] r5 = new Object[0];     // Catch: ReflectiveOperationException -> L12
        if (r4 == null) goto L11;
        r3 = (Boolean) r4;     // Catch: ReflectiveOperationException -> L12
        goto L13
    L11:
        throw new zzy(zzx.zza("expected a non-null reference", r5));     // Catch: ReflectiveOperationException -> L12
    L12:
        r3 = Boolean.FALSE;
    L15:
        return r3.booleanValue();
    }
}
