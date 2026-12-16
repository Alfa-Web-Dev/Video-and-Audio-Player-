package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcf {
    private static final ThreadLocal zza = null;

    static {
        zza = new zzce();
    }

    public static SharedPreferences zza(Context r3, String r4, int r5, zzca r6) {
        zzbv.zza();
        if (r4.equals("") == false) goto L5;
        zzcd r7 = new zzcd();
    L6:
        if (r7 == null) goto L8;
        return r7;
    L8:
        ThreadLocal r8 = zza;
        Preconditions.d(((Boolean) r8.get()).booleanValue());
        r8.set(Boolean.FALSE);
        SharedPreferences r9 = r3.getSharedPreferences(r4, 0);     // Catch: Throwable -> L12
        r8.set(Boolean.TRUE);
        return r9;
    L12:
        th = move-exception;
        zza.set(Boolean.TRUE);
        throw th;
    L5:
        r7 = null;
        goto L6
    }
}
