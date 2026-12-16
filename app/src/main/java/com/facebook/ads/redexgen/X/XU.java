package com.facebook.ads.redexgen.X;

import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.facebook.ads.androidx.media3.exoplayer.video.DummySurface;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class XU extends HandlerThread implements Handler.Callback {
    public static byte[] A05;
    public Handler A00;
    public M5 A01;
    public DummySurface A02;
    public Error A03;
    public RuntimeException A04;

    static {
        A02();
    }

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A05, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 99);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        A05 = new byte[]{6, 55, 47, 47, 59, 17, 55, 48, 36, 35, 33, 39, 34, 5, 13, 8, 1, 0, 68, 16, 11, 68, 13, 10, 13, 16, 13, 5, 8, 13, 30, 1, 68, 0, 17, 9, 9, 29, 68, 23, 17, 22, 2, 5, 7, 1, 100, 67, 75, 78, 71, 70, 2, 86, 77, 2, 80, 71, 78, 71, 67, 81, 71, 2, 70, 87, 79, 79, 91, 2, 81, 87, 80, 68, 67, 65, 71, 37, 52, 44, 44, 56, 18, 52, 51, 39, 32, 34, 36};
    }

    public XU() {
        super(A00(77, 12, 34));
    }

    private void A01() {
        AbstractC1062Ln.A01(this.A01);
        this.A01.A08();
    }

    private void A03(int r5) {
        AbstractC1062Ln.A01(this.A01);
        this.A01.A09(r5);
        SurfaceTexture r3 = this.A01.A07();
        if (r5 == 0) goto L7;
        boolean r4 = true;
    L5:
        this.A02 = new DummySurface(this, r3, r4, null);
        return;
    L7:
        r4 = false;
        goto L5
    }

    public final DummySurface A04(int r5) {
        start();
        this.A00 = new Handler(getLooper(), this);
        this.A01 = new M5(this.A00);
        boolean r3 = false;
        monitor-enter(this);
        this.A00.obtainMessage(1, r5, 0).sendToTarget();     // Catch: Throwable -> L26
    L6:
        if (this.A02 != null) goto L13;
        if (this.A04 != null) goto L13;
        if (this.A03 != null) goto L13;
        wait();     // Catch: InterruptedException -> L12 Throwable -> L26
    L12:
        r3 = true;
    L13:
        monitor-exit(this);     // Catch: Throwable -> L26
        if (r3 == false) goto L17;
        Thread.currentThread().interrupt();
    L17:
        if (this.A04 != null) goto L25;
        if (this.A03 != null) goto L23;
        return (DummySurface) AbstractC1062Ln.A01(this.A02);
    L23:
        throw this.A03;
    L25:
        throw this.A04;
    L26:
        th = move-exception;
        throw th;
    }

    public final void A05() {
        AbstractC1062Ln.A01(this.A00);
        this.A00.sendEmptyMessage(2);
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message r7) {
        switch(r7.what) {
            case 1: goto L62;
            case 2: goto L60;
            default: goto L4;
        };
    L4:
        return true;
    L60:
        A01();     // Catch: Throwable -> L6
    L8:
        quit();
        return true;
    L6:
        th = move-exception;
        MV.A08(A00(0, 12, 33), A00(46, 31, 65), th);     // Catch: Throwable -> L10
    L10:
        e = move-exception;
        quit();
        throw e;
    L62:
        A03(r7.arg1);     // Catch: Error -> L21 RuntimeException -> L30 Throwable -> L39
        monitor-enter(this);
        notify();     // Catch: Throwable -> L18
        monitor-exit(this);     // Catch: Throwable -> L18
    L57:
        return true;
    L18:
        e = move-exception;
        throw e;
    L21:
        e = move-exception;
        MV.A08(A00(0, 12, 33), A00(12, 34, 7), e);     // Catch: Throwable -> L39
        this.A03 = e;     // Catch: Throwable -> L39
        monitor-enter(this);
        notify();     // Catch: Throwable -> L27
    L27:
        th = move-exception;
        throw th;
    L30:
        e = move-exception;
        MV.A08(A00(0, 12, 33), A00(12, 34, 7), e);     // Catch: Throwable -> L39
        this.A04 = e;     // Catch: Throwable -> L39
        monitor-enter(this);
        notify();     // Catch: Throwable -> L36
    L36:
        th = move-exception;
        throw th;
    L39:
        th = move-exception;
        monitor-enter(this);
        notify();     // Catch: Throwable -> L44
        throw th;
    L44:
        th = move-exception;
        throw th;
    }
}
