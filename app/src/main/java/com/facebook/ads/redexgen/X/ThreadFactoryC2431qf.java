package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.qf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class ThreadFactoryC2431qf implements ThreadFactory {
    public static byte[] A02;
    public int A00;
    public final AtomicLong A01;

    static {
        A02();
    }

    public static String A01(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A02, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 103);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        A02 = new byte[]{94, 82, 80, 19, 91, 92, 94, 88, 95, 82, 82, 86, 19, 92, 89, 78, 29, 73, 85, 79, 88, 92, 89, 16, 24, 89, 29, 24, 73, 123, 29, 24, 1, 73, 105, 50, 46, 52, 35, 39, 34, 53, 25, 37, 41, 51, 40, 50, 35, 52, 25, 53, 34, 45, 25, 32, 39, 37, 50, 41, 52, 63};
    }

    public ThreadFactoryC2431qf() {
        this.A01 = new AtomicLong();
        this.A00 = Thread.currentThread().getPriority();
    }

    private final String A00() {
        return String.format(Locale.US, A01(0, 35, 90), new Object[]{Long.valueOf(this.A01.incrementAndGet()), Long.valueOf(System.currentTimeMillis())});
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable r8) {
        AbstractC2134ll.A00(A01(35, 27, 33));
        Thread r3 = new Thread(null, r8, A00(), 0);
        r3.setPriority(this.A00);
        return r3;
    }
}
