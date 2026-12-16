package com.google.android.gms.internal.play_billing;

import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdf extends zzdh {
    public static zzdk zza(Object r3) {
        return new zzdi(r3);
    }

    public static zzdk zzb(zzdk r3, long r4, TimeUnit r5, ScheduledExecutorService r6) {
        if (r3.isDone() == false) goto L6;
        return r3;
    L6:
        return zzdp.zzs(r3, 28500, r5, r6);
    }

    public static void zzc(zzdk r3, zzdd r4, Executor r5) {
        r3.zzb(new zzde(r3, r4), r5);
    }
}
