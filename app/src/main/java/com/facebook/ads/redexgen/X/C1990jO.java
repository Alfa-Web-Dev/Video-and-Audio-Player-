package com.facebook.ads.redexgen.X;

import android.os.Debug;
import android.os.Handler;
import android.os.Looper;
import com.facebook.ads.internal.api.BuildConfigApi;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.jO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1990jO extends Thread {
    public static byte[] A07;
    public static String[] A08;
    public static final String A09 = null;
    public final int A00;
    public final Handler A01;
    public final C1992jQ A02;
    public final C0952Hc A03;
    public final Runnable A04;
    public volatile long A05;
    public volatile boolean A06;

    public static String A01(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A07, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 116);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        A07 = new byte[]{97, 101, 10, 102, 105, 117, 10, 99, 66, 83, 66, 68, 83, 72, 85, 103, 101, 110, 101, 114, 105, 99};
    }

    static {
        A08 = new String[]{"22scehDHoaCOvZMprlsBZA8XDImDmfKB", "weKghC0VptQmI5ngiGaEXX", "Hf9H6", "FJiPG4ANJnN6", "MZm2fX9OE1lWAQp9g7i9e16yKVjr6LaO", "qv5p39sFFmKE2Upe5HhwzyNbLjT31UC6", "BSHanWyHkNGNXcGKwO9o06mFf", "6OihQTIk4xH7HyNYKpu4LMiaEL1fh7ec"};
        A02();
        A09 = C1990jO.class.getName();
    }

    public C1990jO(C0952Hc r3, C1992jQ r4) {
        this(r3, r4, C2205mv.A06(r3));
    }

    public C1990jO(C0952Hc r4, C1992jQ r5, int r6) {
        this.A01 = new Handler(Looper.getMainLooper());
        this.A04 = new RunnableC1989jN(this);
        this.A05 = 0;
        this.A06 = false;
        setName(A01(0, 15, 83));
        this.A00 = r6;
        this.A03 = r4;
        this.A02 = r5;
    }

    public static /* synthetic */ long A00(C1990jO r3, long r4) {
        r3.A05 = r4;
        return r4;
    }

    public static /* synthetic */ boolean A03(C1990jO r3, boolean r4) {
        r3.A06 = r4;
        return r4;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        if (AbstractC2313oi.A02(this) == false) goto L39;
        return;
    L39:
        long r5 = this.A00;     // Catch: Throwable -> L36
    L8:
        if (isInterrupted() == true) goto L35;
        long r3 = this.A05;     // Catch: Throwable -> L36
        String[] r4 = A08;
        if (r4[1].length() == r4[2].length()) goto L34;
        String[] r6 = A08;
        r6[3] = "QDJRY7exkP3l";
        r6[6] = "zyOVtGNErBmKt3HrtbWcAlOC0";
        if (r3 != 0) goto L15;
        boolean r7 = true;
    L16:
        this.A05 = r5;     // Catch: Throwable -> L36
        if (r7 == false) goto L41;
        this.A01.post(this.A04);     // Catch: Throwable -> L36
    L41:
        Thread.sleep(r5);     // Catch: InterruptedException -> L31 Throwable -> L36
    L21:
        if (this.A05 == 0) goto L8;
        if (this.A06 == true) goto L8;
        if (Debug.isDebuggerConnected() == true) goto L8;
        String r9 = this.A02.A03();     // Catch: Throwable -> L36
        if (r9 == null) goto L30;
        this.A03.A08().ABz(A01(15, 7, 116), AbstractC2128lf.A1D, new C2129lg(this.A02.A04(r9)));     // Catch: Throwable -> L36
    L30:
        this.A06 = true;     // Catch: Throwable -> L36
    L31:
        BuildConfigApi.isDebug();     // Catch: Throwable -> L36
        return;
    L15:
        r7 = false;
        goto L16
    L34:
        throw new RuntimeException();
    L35:
        return;
    L36:
        th = move-exception;
        AbstractC2313oi.A00(th, this);
    }
}
