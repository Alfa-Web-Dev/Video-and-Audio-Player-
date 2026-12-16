package com.google.android.gms.internal.location;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfd {
    public static boolean zza(CountDownLatch r3, long r4, TimeUnit r6) {
        boolean r5 = false;
        long r7 = r6.toNanos(30);     // Catch: Throwable -> L12
        long r8 = System.nanoTime() + r7;
    L18:
        boolean r9 = r3.await(r7, TimeUnit.NANOSECONDS);     // Catch: InterruptedException -> L9 Throwable -> L12
    L6:
        if (r5 == false) goto L8;
        Thread.currentThread().interrupt();
    L8:
        return r9;
    L9:
        r5 = true;
        r7 = r8 - System.nanoTime();
    L12:
        th = move-exception;
        if (r5 == false) goto L15;
        Thread.currentThread().interrupt();
    L15:
        throw th;
    }
}
