package com.android.billingclient.api;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
final class zzet {
    static synchronized double a(final Context r4) {
        monitor-enter(zzet.class);
        double r3 = ((Double) e(new zzer(r4), Double.valueOf(2.0d))).doubleValue();     // Catch: Throwable -> L7
        monitor-exit(zzet.class);
        return r3;
    L7:
        th = move-exception;
        throw th;
    }

    static synchronized long b(final Context r4) {
        monitor-enter(zzet.class);
        long r3 = ((Long) e(new zzeq(r4), 3L)).longValue();     // Catch: Throwable -> L7
        monitor-exit(zzet.class);
        return r3;
    L7:
        th = move-exception;
        throw th;
    }

    static synchronized long c(final Context r4) {
        monitor-enter(zzet.class);
        long r3 = ((Long) e(new zzeo(r4), 100L)).longValue();     // Catch: Throwable -> L7
        monitor-exit(zzet.class);
        return r3;
    L7:
        th = move-exception;
        throw th;
    }

    static synchronized long d(final Context r4) {
        monitor-enter(zzet.class);
        long r3 = ((Long) e(new zzep(r4), 60000L)).longValue();     // Catch: Throwable -> L7
        monitor-exit(zzet.class);
        return r3;
    L7:
        th = move-exception;
        throw th;
    }

    private static Object e(zzes r3, Object r4) {
        return r3.zza();
    L4:
        e = move-exception;
        com.google.android.gms.internal.play_billing.zzc.zzn("RuntimeFlags", "Fail to get the runtime flags: ".concat(e.toString()));
        return r4;
    }
}
