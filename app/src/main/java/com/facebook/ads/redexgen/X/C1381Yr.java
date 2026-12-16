package com.facebook.ads.redexgen.X;

import java.lang.reflect.Constructor;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Yr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1381Yr {
    public static byte[] A02;
    public final InterfaceC1380Yq A00;
    public final AtomicBoolean A01;

    static {
        A02();
    }

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A02, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 54);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        A02 = new byte[]{37, 18, 18, 15, 18, 64, 9, 14, 19, 20, 1, 14, 20, 9, 1, 20, 9, 14, 7, 64, 5, 24, 20, 5, 14, 19, 9, 15, 14, 38, 29, 22, 11, 3, 22, 16, 7, 22, 23, 83, 22, 1, 1, 28, 1, 83, 16, 1, 22, 18, 7, 26, 29, 20, 83, 22, 11, 7, 1, 18, 16, 7, 28, 1};
    }

    public C1381Yr(InterfaceC1380Yq r3) {
        this.A00 = r3;
        this.A01 = new AtomicBoolean(false);
    }

    private Constructor<? extends InterfaceC1385Yv> A01() {
        AtomicBoolean r4 = this.A01;
        monitor-enter(r4);
    L17:
        th = move-exception;
        throw th;
    L5:
        if (this.A01.get() == false) goto L21;
        monitor-exit(r4);     // Catch: Throwable -> L17
        return null;
    L21:
        Constructor<? extends InterfaceC1385Yv> r3 = this.A00.A82();     // Catch: Exception -> L11 ClassNotFoundException -> L14 Throwable -> L17
        monitor-exit(r4);     // Catch: Throwable -> L17
        return r3;
    L14:
        this.A01.set(true);     // Catch: Throwable -> L17
        return null;
    L11:
        e = move-exception;
        throw new RuntimeException(A00(0, 29, 86), e);     // Catch: Throwable -> L17
    }

    public final InterfaceC1385Yv A03(Object... r5) {
        Constructor<? extends InterfaceC1385Yv> r3 = A01();
        if (r3 != null) goto L11;
        return null;
    L11:
        return r3.newInstance(r5);
    L8:
        e = move-exception;
        throw new IllegalStateException(A00(29, 35, 69), e);
    }
}
