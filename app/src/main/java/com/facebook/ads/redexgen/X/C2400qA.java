package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.qA, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2400qA {
    public static byte[] A02;
    public long A00;
    public long A01;

    static {
        A01();
    }

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A02, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 88);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A02 = new byte[]{9, 46, 54, 33, 44, 41, 36, 96, 46, 53, 45, 34, 37, 50, 96, 47, 38, 96, 46, 33, 46, 47, 51, 37, 35, 47, 46, 36, 51, 96, 38, 47, 50, 96, 52, 40, 37, 96, 52, 41, 45, 37, 50, 122, 96, 101, 36};
    }

    public C2400qA(long r6) {
        if (r6 < 0) goto L7;
        this.A01 = r6;
        this.A00 = System.nanoTime() + r6;
        return;
    L7:
        throw new IllegalArgumentException(String.format(Locale.US, A00(0, 47, 24), new Object[]{Long.valueOf(r6)}));
    }

    public final synchronized void A02() {
        monitor-enter(this);
        this.A00 = System.nanoTime();     // Catch: Throwable -> L6
        notifyAll();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void A03() {
        monitor-enter(this);
        this.A00 = System.nanoTime() + this.A01;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void A04() throws InterruptedException {
        monitor-enter(this);
    L11:
    L8:
        th = move-exception;
        throw th;
    L4:
        if (A05() == true) goto L6;
        long r5 = Math.max(this.A00 - System.nanoTime(), 1);     // Catch: Throwable -> L8
        wait(r5 / 1000000, (int) (r5 % 1000000));     // Catch: Throwable -> L8
        goto L11
    L6:
        monitor-exit(this);
    }

    public final synchronized boolean A05() {
        monitor-enter(this);
        if (System.nanoTime() >= this.A00) goto L7;
        boolean r3 = false;
    L8:
        monitor-exit(this);
        return r3;
    L7:
        r3 = true;
    L10:
        th = move-exception;
        throw th;
    }
}
