package com.google.firebase.crashlytics.internal.common;

import android.os.Looper;
import androidx.media3.common.C;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes4.dex */
public final class Utils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ExecutorService f42167a = null;

    static {
        f42167a = ExecutorUtils.c("awaitEvenIfOnMainThread task continuation executor");
    }

    public static /* synthetic */ Object a(CountDownLatch r3, Task r4) {
        r3.countDown();
        return null;
    }

    public static Object b(Task r4) {
        final CountDownLatch r3 = new CountDownLatch(1);
        r4.continueWith(f42167a, new u(r3));
        if (Looper.getMainLooper() != Looper.myLooper()) goto L5;
        r3.await(C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS, TimeUnit.MILLISECONDS);
    L7:
        if (r4.isSuccessful() == false) goto L11;
        return r4.getResult();
    L11:
        if (r4.isCanceled() == true) goto L19;
        if (r4.isComplete() == false) goto L17;
        throw new IllegalStateException(r4.getException());
    L17:
        throw new TimeoutException();
    L19:
        throw new CancellationException("Task is already canceled");
    L5:
        r3.await(4000, TimeUnit.MILLISECONDS);
        goto L7
    }

    public static boolean c(CountDownLatch r3, long r4, TimeUnit r6) {
        boolean r5 = false;
        long r7 = r6.toNanos(r4);     // Catch: Throwable -> L9
        long r8 = System.nanoTime() + r7;
    L17:
        boolean r9 = r3.await(r7, TimeUnit.NANOSECONDS);     // Catch: Throwable -> L9 InterruptedException -> L11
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
