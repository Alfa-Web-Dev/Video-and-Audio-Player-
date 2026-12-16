package com.google.android.gms.internal.cast;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes3.dex */
public final class zzqu {
    public static zzqp zza(ExecutorService r3) {
        if ((r3 instanceof zzqp) == false) goto L7;
        return (zzqp) r3;
    L7:
        if ((r3 instanceof ScheduledExecutorService) == false) goto L11;
        return new zzqt((ScheduledExecutorService) r3);
    L11:
        return new zzqq(r3);
    }
}
