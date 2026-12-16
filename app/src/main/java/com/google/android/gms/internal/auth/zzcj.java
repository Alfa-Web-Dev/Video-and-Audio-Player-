package com.google.android.gms.internal.auth;

import android.os.Binder;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class zzcj {
    public static Object zza(zzck r3) {
        return r3.zza();
    L4:
        long r4 = Binder.clearCallingIdentity();
        Object r5 = r3.zza();     // Catch: Throwable -> L8
        Binder.restoreCallingIdentity(r4);
        return r5;
    L8:
        th = move-exception;
        Binder.restoreCallingIdentity(r4);
        throw th;
    }
}
