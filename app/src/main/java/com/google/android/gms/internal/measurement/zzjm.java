package com.google.android.gms.internal.measurement;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Process;
import android.os.UserManager;
import android.util.Log;
import androidx.annotation.ChecksSdkIntAtLeast;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes3.dex */
public final class zzjm {

    @Nullable
    @GuardedBy("DirectBootUtils.class")
    private static UserManager zza;
    private static volatile boolean zzb;

    static {
        zzb = !zza();
    }

    private zzjm() {
    }

    @ChecksSdkIntAtLeast(api = 24)
    public static boolean zza() {
        return true;
    }

    public static boolean zzb(Context r3) {
        if (zza() == true) goto L5;
        return false;
    L5:
        if (zzd(r3) == true) goto L10;
        return true;
    L10:
        return false;
    }

    public static boolean zzc(Context r3) {
        if (zza() == true) goto L5;
        return true;
    L5:
        if (zzd(r3) == true) goto L11;
        return false;
    L11:
        return true;
    }

    @RequiresApi(24)
    @TargetApi(24)
    private static boolean zzd(Context r7) {
        if (zzb == false) goto L6;
        return true;
    L6:
        monitor-enter(zzjm.class);
    L11:
        th = move-exception;
        throw th;
    L8:
        if (zzb == false) goto L13;
        monitor-exit(zzjm.class);     // Catch: Throwable -> L11
        return true;
    L13:
        int r3 = 1;
    L14:
        boolean r5 = false;
        if (r3 > 2) goto L29;
        if (zza != null) goto L19;
        zza = (UserManager) r7.getSystemService(UserManager.class);     // Catch: Throwable -> L11
    L19:
        UserManager r4 = zza;     // Catch: Throwable -> L11
        if (r4 == null) goto L21;
    L27:
        e = move-exception;
        Log.w("DirectBootUtils", "Failed to check if user is unlocked.", e);     // Catch: Throwable -> L11
        zza = null;     // Catch: Throwable -> L11
        r3 = r3 + 1;     // Catch: Throwable -> L11
        goto L14
    L23:
        if (r4.isUserUnlocked() == true) goto L26;
    L25:
        if (r4.isUserRunning(Process.myUserHandle()) == true) goto L29;
    L26:
        r5 = true;
        goto L29
    L21:
        r5 = true;
    L31:
        if (r5 == false) goto L33;
        zzb = true;     // Catch: Throwable -> L11
    L33:
        monitor-exit(zzjm.class);     // Catch: Throwable -> L11
        return r5;
    L29:
        if (r5 == false) goto L31;
        zza = null;     // Catch: Throwable -> L11
        goto L31
    }
}
