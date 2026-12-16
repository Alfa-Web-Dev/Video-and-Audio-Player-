package com.google.android.gms.dynamite;

import android.os.Looper;
import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzb {

    @Nullable
    @GuardedBy("DynamiteLoaderV2ClassLoader.class")
    private static ClassLoader zza;

    @Nullable
    @GuardedBy("DynamiteLoaderV2ClassLoader.class")
    private static Thread zzb;

    static {
    }

    @Nullable
    public static synchronized ClassLoader zza() {
        monitor-enter(zzb.class);
    L48:
        th = move-exception;
        throw th;
    L5:
        if (zza != null) goto L64;
        Thread r3 = zzb;     // Catch: Throwable -> L48
        ClassLoader r4 = null;
        if (r3 != null) goto L52;
        ThreadGroup r5 = Looper.getMainLooper().getThread().getThreadGroup();     // Catch: Throwable -> L48
        if (r5 != null) goto L12;
        r3 = null;
    L45:
        zzb = r3;     // Catch: Throwable -> L48
        if (r3 != null) goto L52;
    L60:
        zza = r4;     // Catch: Throwable -> L48
        goto L64
    L12:
        monitor-enter(Void.class);     // Catch: Throwable -> L48
        int r6 = r5.activeGroupCount();     // Catch: Throwable -> L19 SecurityException -> L21
        ThreadGroup[] r7 = new ThreadGroup[r6];     // Catch: Throwable -> L19 SecurityException -> L21
        r5.enumerate(r7);     // Catch: Throwable -> L19 SecurityException -> L21
        int r8 = 0;
        int r9 = 0;
    L14:
        if (r9 >= r6) goto L23;
        ThreadGroup r10 = r7[r9];     // Catch: Throwable -> L19 SecurityException -> L21
        if ("dynamiteLoader".equals(r10.getName()) == true) goto L24;
        r9 = r9 + 1;     // Catch: Throwable -> L19 SecurityException -> L21
    L24:
        if (r10 != null) goto L26;
        r10 = new ThreadGroup(r5, "dynamiteLoader");     // Catch: Throwable -> L19 SecurityException -> L21
    L26:
        int r11 = r10.activeCount();     // Catch: Throwable -> L19 SecurityException -> L21
        Thread[] r12 = new Thread[r11];     // Catch: Throwable -> L19 SecurityException -> L21
        r10.enumerate(r12);     // Catch: Throwable -> L19 SecurityException -> L21
    L27:
        if (r8 >= r11) goto L32;
        Thread r13 = r12[r8];     // Catch: Throwable -> L19 SecurityException -> L21
        if ("GmsDynamite".equals(r13.getName()) == true) goto L33;
        r8 = r8 + 1;
    L33:
        if (r13 == null) goto L72;
    L43:
        monitor-exit(Void.class);     // Catch: Throwable -> L19
        r3 = r13;
        goto L45
    L72:
        zza r14 = new zza(r10, "GmsDynamite");     // Catch: Throwable -> L19 SecurityException -> L39
        r14.setContextClassLoader(null);     // Catch: Throwable -> L19 SecurityException -> L37
        r14.start();     // Catch: Throwable -> L19 SecurityException -> L37
        r13 = r14;
    L37:
        SecurityException e3 = e;
        r13 = r14;
    L42:
        String r15 = e3.getMessage();     // Catch: Throwable -> L19
        StringBuilder r16 = new StringBuilder(String.valueOf(r15).length() + 39);     // Catch: Throwable -> L19
        r16.append("Failed to enumerate thread/threadgroup ");     // Catch: Throwable -> L19
        r16.append(r15);     // Catch: Throwable -> L19
        Log.w("DynamiteLoaderV2CL", r16.toString());     // Catch: Throwable -> L19
    L39:
        e = move-exception;
        e3 = e;
        goto L42
    L32:
        r13 = null;
        goto L33
    L23:
        r10 = null;
    L19:
        th = move-exception;
        throw th;     // Catch: Throwable -> L48
    L21:
        e = move-exception;
        e3 = e;
        r13 = null;
    L52:
        monitor-enter(r3);     // Catch: Throwable -> L48
        r4 = zzb.getContextClassLoader();     // Catch: Throwable -> L55 SecurityException -> L57
    L59:
        monitor-exit(r3);     // Catch: Throwable -> L55
    L55:
        th = move-exception;
        throw th;     // Catch: Throwable -> L48
    L57:
        e = move-exception;
        String r17 = e.getMessage();     // Catch: Throwable -> L55
        StringBuilder r18 = new StringBuilder(String.valueOf(r17).length() + 41);     // Catch: Throwable -> L55
        r18.append("Failed to get thread context classloader ");     // Catch: Throwable -> L55
        r18.append(r17);     // Catch: Throwable -> L55
        Log.w("DynamiteLoaderV2CL", r18.toString());     // Catch: Throwable -> L55
    L64:
        ClassLoader r19 = zza;     // Catch: Throwable -> L48
        monitor-exit(zzb.class);
        return r19;
    }
}
