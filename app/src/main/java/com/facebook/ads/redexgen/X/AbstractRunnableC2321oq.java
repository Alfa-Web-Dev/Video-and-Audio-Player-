package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.oq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractRunnableC2321oq implements Runnable {
    public static byte[] A01;
    public static final AtomicBoolean A02 = null;
    public static final AtomicBoolean A03 = null;
    public static final AtomicReference<InterfaceC2311og> A04 = null;
    public final C2309oe A00;

    public static String A02(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A01, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 116);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A03() {
        A01 = new byte[]{124, 91, 64, 64, 79, 76, 66, 75, 14, 77, 92, 75, 79, 90, 75, 74, 0, 14, 122, 70, 92, 75, 79, 74, 20, 14};
    }

    public abstract void A07();

    static {
        A03();
        A02 = new AtomicBoolean();
        A03 = new AtomicBoolean(false);
        A04 = new AtomicReference();
    }

    public AbstractRunnableC2321oq() {
        if (A03.get() == false) goto L6;
        this.A00 = C2326ov.A01(new C2325ou(A02(0, 26, 90) + Thread.currentThread().getName()));
        return;
    L6:
        this.A00 = null;
    }

    public static void A04(boolean r3) {
        A03.set(r3);
    }

    public static void A05(boolean r3, InterfaceC2311og r4) {
        A02.set(r3);
        A04.set(r4);
    }

    public final C2309oe A06() {
        return this.A00;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (AbstractC2313oi.A02(this) == false) goto L24;
        return;
    L24:
    L21:
        th = move-exception;
        AbstractC2313oi.A00(th, this);
        return;
    L7:
        if (A03.get() == false) goto L25;
        C2326ov.A03(this);     // Catch: Throwable -> L21
    L25:
        A07();     // Catch: Throwable -> L10
    L17:
        if (A03.get() == false) goto L27;
        C2326ov.A04(this);     // Catch: Throwable -> L21
        return;
    L27:
        return;
    L10:
        th = move-exception;
        if (A02.get() == false) goto L20;
        AbstractC2328ox.A00().ABf(3301, th);     // Catch: Throwable -> L21
        InterfaceC2311og r3 = A04.get();     // Catch: Throwable -> L21
        if (r3 == null) goto L17;
        r3.AJs(th, this);     // Catch: Throwable -> L21
        goto L17
    L20:
        throw th;     // Catch: Throwable -> L21
    }
}
