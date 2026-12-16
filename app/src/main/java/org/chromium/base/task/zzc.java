package org.chromium.base.task;

import android.os.AsyncTask;
import cz.msebera.android.httpclient.message.TokenParser;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes7.dex */
final class zzc extends ThreadPoolExecutor implements AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f97659a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f97660b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f97661c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final ThreadFactory f97662d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final BlockingQueue f97663e = null;

    static {
        int r3 = Runtime.getRuntime().availableProcessors();
        f97659a = r3;
        f97660b = Math.max(2, Math.min(r3 - 1, 4));
        f97661c = (r3 + r3) + 1;
        f97662d = new zzb();
        f97663e = new ArrayBlockingQueue(128);
    }

    zzc() {
        super(f97660b, f97661c, 30, TimeUnit.SECONDS, f97663e, f97662d);
        allowCoreThreadTimeOut(true);
    }

    @Override // java.lang.AutoCloseable
    public final /* synthetic */ void close() {
        if (this != ForkJoinPool.commonPool()) goto L6;
        return;
    L6:
        if (isTerminated() == true) goto L24;
        shutdown();
        boolean r3 = false;
        boolean r4 = false;
    L8:
        if (r3 == true) goto L15;
        r3 = awaitTermination(1, TimeUnit.DAYS);     // Catch: InterruptedException -> L11
    L12:
        if (r4 == true) goto L14;
        shutdownNow();
    L14:
        r4 = true;
        goto L8
    L15:
        if (r4 == false) goto L25;
        Thread.currentThread().interrupt();
        return;
    L25:
        return;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public final void execute(Runnable r9) {
        super.execute(r9);     // Catch: RejectedExecutionException -> L4
        return;
    L4:
        e = move-exception;
        HashMap r3 = new HashMap();
        Runnable[] r4 = (Runnable[]) getQueue().toArray(new Runnable[0]);
        int r5 = r4.length;
        int r6 = 0;
    L6:
        if (r6 >= r5) goto L19;
        Runnable r7 = r4[r6];
        Class<?> r8 = r7.getClass();
        if (r8 == zza.class) goto L17;
        if (r8.getEnclosingClass() != AsyncTask.class) goto L12;
        r8 = AsyncTask.class;
    L12:
        String r10 = r8.getName();
        if (r3.containsKey(r10) == false) goto L15;
        int r11 = ((Integer) r3.get(r10)).intValue();
    L16:
        r3.put(r10, Integer.valueOf(r11 + 1));
        r6 = r6 + 1;
        goto L6
    L15:
        r11 = 0;
        goto L16
    L17:
        zza r12 = (zza) r7;
        throw null;
    L19:
        StringBuilder r13 = new StringBuilder();
        Iterator r14 = r3.entrySet().iterator();
    L21:
        if (r14.hasNext() == false) goto L26;
        Map.Entry r15 = (Map.Entry) r14.next();
        if (((Integer) r15.getValue()).intValue() <= 32) goto L21;
        r13.append((String) r15.getKey());
        r13.append(TokenParser.SP);
        goto L21
    L26:
        if (r13.length() != 0) goto L28;
        String r16 = "NO CLASSES FOUND";
    L30:
        throw new RejectedExecutionException("Prominent classes in AsyncTask: ".concat(r16), e);
    L28:
        r16 = r13.toString();
        goto L30
    }
}
