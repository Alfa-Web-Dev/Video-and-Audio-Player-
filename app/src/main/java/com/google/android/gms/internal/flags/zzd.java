package com.google.android.gms.internal.flags;

import android.os.StrictMode;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzd {
    public static <T> T zza(Callable<T> r3) throws Exception {
        StrictMode.ThreadPolicy r4 = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(StrictMode.ThreadPolicy.LAX);     // Catch: Throwable -> L6
        T r5 = r3.call();     // Catch: Throwable -> L6
        StrictMode.setThreadPolicy(r4);
        return r5;
    L6:
        th = move-exception;
        StrictMode.setThreadPolicy(r4);
        throw th;
    }
}
