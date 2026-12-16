package com.facebook.ads.redexgen.X;

import android.os.Handler;
import com.facebook.ads.androidx.media3.exoplayer.offline.DownloadRequest;
import java.io.IOException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Rs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1210Rs extends Thread implements U2 {
    public long A00;
    public Exception A01;
    public final int A02;
    public final C1262Ts A03;
    public final DownloadRequest A04;
    public final U3 A05;
    public final boolean A06;
    public volatile HandlerC1258To A07;
    public volatile boolean A08;

    public C1210Rs(DownloadRequest r3, U3 r4, C1262Ts r5, boolean r6, int r7, HandlerC1258To r8) {
        this.A04 = r3;
        this.A05 = r4;
        this.A03 = r5;
        this.A06 = r6;
        this.A02 = r7;
        this.A07 = r8;
        this.A00 = -1;
    }

    public /* synthetic */ C1210Rs(DownloadRequest r3, U3 r4, C1262Ts r5, boolean r6, int r7, HandlerC1258To r8, C1255Tl r9) {
        this(r3, r4, r5, r6, r7, r8);
    }

    public static int A00(int r3) {
        return Math.min((r3 - 1) * 1000, 5000);
    }

    public static /* synthetic */ DownloadRequest A01(C1210Rs r3) {
        return r3.A04;
    }

    public static /* synthetic */ Exception A02(C1210Rs r3) {
        return r3.A01;
    }

    public static /* synthetic */ boolean A03(C1210Rs r3) {
        return r3.A06;
    }

    public static /* synthetic */ boolean A04(C1210Rs r3) {
        return r3.A08;
    }

    public final void A05(boolean r3) {
        if (r3 == false) goto L5;
        this.A07 = null;
    L5:
        if (this.A08 == true) goto L8;
        this.A08 = true;
        this.A05.cancel();
        interrupt();
        return;
    }

    @Override // com.facebook.ads.redexgen.X.U2
    public final void AGe(long r5, long r7, float r9) {
        this.A03.A01 = r7;
        this.A03.A00 = r9;
        if (r5 == this.A00) goto L8;
        this.A00 = r5;
        HandlerC1258To r3 = this.A07;
        if (r3 == null) goto L9;
        r3.obtainMessage(10, (int) (r5 >> 32), (int) r5, this).sendToTarget();
        return;
    L9:
        return;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        if (AbstractC2313oi.A02(this) == false) goto L33;
        return;
    L33:
    L30:
        th = move-exception;
        AbstractC2313oi.A00(th, this);
        return;
    L25:
        Thread.currentThread().interrupt();     // Catch: Throwable -> L30
    L26:
        Handler internalHandler = this.A07;     // Catch: Throwable -> L30
        if (internalHandler == null) goto L43;
        internalHandler.obtainMessage(9, this).sendToTarget();     // Catch: Throwable -> L30
        return;
    L43:
        return;
    L23:
        e = move-exception;
        this.A01 = e;     // Catch: Throwable -> L30
        goto L26
    L7:
        if (this.A06 == false) goto L9;
        this.A05.remove();     // Catch: Exception -> L23 InterruptedException -> L25 Throwable -> L30
        goto L26
    L9:
        int r7 = 0;
        long bytesDownloaded = -1;
    L11:
        if (this.A08 == true) goto L26;
        this.A05.A6c(this);     // Catch: IOException -> L13 Exception -> L23 InterruptedException -> L25 Throwable -> L30
    L13:
        e = move-exception;
        if (this.A08 == true) goto L11;
        long r3 = this.A03.A01;     // Catch: Exception -> L23 InterruptedException -> L25 Throwable -> L30
        if (r3 == bytesDownloaded) goto L19;
        bytesDownloaded = r3;
        r7 = 0;
    L19:
        r7 = r7 + 1;     // Catch: Exception -> L23 InterruptedException -> L25 Throwable -> L30
        if (r7 > this.A02) goto L22;
        Thread.sleep(A00(r7));     // Catch: Exception -> L23 InterruptedException -> L25 Throwable -> L30
        goto L11
    L22:
        throw e;     // Catch: Exception -> L23 InterruptedException -> L25 Throwable -> L30
    }
}
