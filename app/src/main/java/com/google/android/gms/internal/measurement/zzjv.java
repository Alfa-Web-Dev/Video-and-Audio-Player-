package com.google.android.gms.internal.measurement;

import android.os.Binder;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
interface zzjv {
    static Object zzh(zzju r3) {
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

    @Nullable
    Object zze(String r3);
}
