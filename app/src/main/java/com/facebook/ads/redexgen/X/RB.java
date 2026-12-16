package com.facebook.ads.redexgen.X;

import android.os.SystemClock;
import java.lang.Exception;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class RB<T extends Exception> {
    public static String[] A03;
    public long A00;
    public T A01;
    public final long A02;

    static {
        A03 = new String[]{"8FywBV3Nq7ZD20BgHf3O25r", "B2JIbJxFw", "Dz3io2BnB0EVqlzDO7PK2c5dFAaKHefg", "DEslKluRK1ut1vmAXa5l8ClO7eaHe5tA", "yNEYcHYwlv9arr5PIN9bGPoBK3SG", "ylqrv0v6Wmz9dqtxiGAiuPaGqKuPsFK9", "xuHXMqi2", "xyNOqPCTCxuKxmD4K4"};
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.RB != com.facebook.ads.androidx.media3.exoplayer.audio.DefaultAudioSink$PendingExceptionHolder<T extends java.lang.Exception> */
    public RB(long r3) {
        this.A02 = r3;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.RB != com.facebook.ads.androidx.media3.exoplayer.audio.DefaultAudioSink$PendingExceptionHolder<T extends java.lang.Exception> */
    public final void A00() {
        this.A01 = null;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.RB != com.facebook.ads.androidx.media3.exoplayer.audio.DefaultAudioSink$PendingExceptionHolder<T extends java.lang.Exception> */
    public final void A01(T r8) throws Exception {
        long r5 = SystemClock.elapsedRealtime();
        if (this.A01 != null) goto L8;
        this.A01 = r8;
        long r3 = this.A02 + r5;
        if (A03[1].length() == 26) goto L16;
        String[] r4 = A03;
        r4[0] = "TZEiRWWbMqr6MWKy4cH61dR";
        r4[3] = "QegbPDxHMChvuOPnc1jETru3YY6D4Msr";
        this.A00 = r3;
        goto L8
    L16:
        throw new RuntimeException();
    L8:
        if (r5 >= this.A00) goto L10;
        return;
    L10:
        if (this.A01 == r8) goto L12;
        this.A01.addSuppressed(r8);
    L12:
        T r6 = this.A01;
        A00();
        throw r6;
    }
}
