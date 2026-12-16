package com.google.common.util.concurrent;

import com.google.common.annotations.GwtCompatible;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
public final class Uninterruptibles {
    public static Object a(Future r3) {
        boolean r4 = false;
    L12:
        Object r5 = r3.get();     // Catch: Throwable -> L7 InterruptedException -> L11
    L4:
        if (r4 == false) goto L6;
        Thread.currentThread().interrupt();
    L6:
        return r5;
    L11:
        r4 = true;
    L7:
        th = move-exception;
        if (r4 == false) goto L10;
        Thread.currentThread().interrupt();
    L10:
        throw th;
    }

    public static Object b(Future r3, long r4, TimeUnit r6) {
        boolean r5 = false;
        long r7 = r6.toNanos(r4);     // Catch: Throwable -> L9
        long r8 = System.nanoTime() + r7;
    L17:
        Object r9 = r3.get(r7, TimeUnit.NANOSECONDS);     // Catch: Throwable -> L9 InterruptedException -> L11
    L6:
        if (r5 == false) goto L8;
        Thread.currentThread().interrupt();
    L8:
        return r9;
    L11:
        r5 = true;
        r7 = r8 - System.nanoTime();
    L9:
        th = move-exception;
        if (r5 == false) goto L16;
        Thread.currentThread().interrupt();
    L16:
        throw th;
    }
}
