package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.os.AsyncTask;
import android.os.Looper;
import java.util.Arrays;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.qh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class ExecutorC2433qh implements Executor {
    public static int A03;
    public static byte[] A04;
    public static String[] A05;
    public static final Executor A06 = null;
    public static final Executor A07 = null;
    public static final Executor A08 = null;
    public static final Executor A09 = null;
    public static final ExecutorService A0A = null;
    public static final ExecutorService A0B = null;
    public static final ExecutorService A0C = null;
    public static final AtomicBoolean A0D = null;
    public static final AtomicBoolean A0E = null;
    public Executor A00;
    public ThreadPoolExecutor A01;
    public final int A02;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A04, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 58);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A04() {
        A04 = new byte[]{32, 50, 56, 47, 34, 125, 123, 124, 119, 102, 101, 125, 96, 121, 112, 74, 89, 70, 3, 30, 3, 64, 117, 103, 127, 103, 52, 101, 97, 113, 97, 113, 52, 96, 123, 123, 52, 120, 123, 122, 115, 58, 70, 68, 79, 68, 83, 72, 66};
    }

    static {
        A05 = new String[]{"dqRa11pwCIxD9G", "Prl4kldBaiKkX", "x63WXgOLaV3", "ISgeAY0wdrDCT1ale0N91K8aXfWfv0tW", "LCKhovWaUpSA3noBlHvNtEEMnkYTagBf", "4iBL7X4rSmnE5Q6mVAm5IE9McxSQzo1J", "Gaojjwe04e5jqq3nowZJFAyYK", "ekobvqODjhkADWqsAO3q6OJDBrcRvo3h"};
        A04();
        A08 = new ExecutorC2433qh(A00(7, 7, 8), 0);
        A06 = new ExecutorC2433qh(A00(0, 5, 91), 0);
        A07 = new ExecutorC2433qh(A00(5, 2, 3), 0);
        A03 = 32;
        A0C = Executors.newSingleThreadExecutor();
        A0B = Executors.newFixedThreadPool(5);
        A0D = new AtomicBoolean();
        A0E = new AtomicBoolean();
        A0A = Executors.newCachedThreadPool(new ThreadFactoryC2431qf());
        A09 = new ThreadPoolExecutor(1, 1, 0, TimeUnit.MILLISECONDS, new LinkedBlockingQueue());
    }

    public ExecutorC2433qh(String r13, int r14) {
        this.A02 = r14;
        int CPU_COUNT = Runtime.getRuntime().availableProcessors();
        this.A01 = new ThreadPoolExecutor(Math.max(2, Math.min(CPU_COUNT - 1, 4)), (CPU_COUNT * 2) + 1, 30, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC2432qg(this, r13));
        this.A01.allowCoreThreadTimeOut(true);
    }

    public static Executor A01() {
        AtomicBoolean r3 = A0E;
        if (A05[6].length() == 10) goto L11;
        A05[7] = "uTbwdcOZXJtEr7HfAL7lQlSS6oe88jWw";
        if (r3.get() == false) goto L9;
        return A0A;
    L9:
        return A09;
    L11:
        throw new RuntimeException();
    }

    public static ExecutorService A02() {
        if (A0D.get() == true) goto L5;
        ExecutorService r3 = A0B;
        if (A05[7].charAt(6) != 'O') goto L9;
        A05[1] = "2M7uNo";
        return r3;
    L9:
        throw new RuntimeException();
    L5:
        return A0A;
    }

    public static ExecutorService A03() {
        if (A0D.get() == false) goto L7;
        return A0A;
    L7:
        return A0C;
    }

    public static void A05(Context r3) {
        A0D.set(C2205mv.A2v(r3));
        A0E.set(C2205mv.A2u(r3));
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable r11) {
        if (this.A00 != null) goto L8;
        if (Looper.myLooper() != Looper.getMainLooper()) goto L8;
        this.A00 = AsyncTask.THREAD_POOL_EXECUTOR;
    L8:
        if ((this.A00 instanceof ThreadPoolExecutor) == true) goto L10;
    L13:
        int r3 = this.A01.getQueue().size();
        monitor-enter(ExecutorC2433qh.class);
        int r8 = A03;     // Catch: Throwable -> L22
        int reservedExecutorQueueSize = A03;     // Catch: Throwable -> L22
        if (r3 != reservedExecutorQueueSize) goto L20;
        int reservedExecutorQueueSize2 = A03;     // Catch: Throwable -> L22
        A03 = reservedExecutorQueueSize2 * 2;     // Catch: Throwable -> L22
        C0951Hb r4 = AbstractC2096l9.A00();     // Catch: Throwable -> L22
        if (r4 == null) goto L20;
        r4.A08().ABz(A00(42, 7, 27), AbstractC2128lf.A1d, new C2129lg(A00(21, 21, 46), A00(14, 7, 25) + r8));     // Catch: Throwable -> L22
    L20:
        monitor-exit(ExecutorC2433qh.class);     // Catch: Throwable -> L22
        this.A01.execute(r11);
        return;
    L22:
        th = move-exception;
        throw th;
    L10:
        if (((ThreadPoolExecutor) this.A00).getQueue().size() >= this.A02) goto L13;
        this.A00.execute(r11);
    }
}
