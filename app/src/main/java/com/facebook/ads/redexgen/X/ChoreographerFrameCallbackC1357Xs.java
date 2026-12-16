package com.facebook.ads.redexgen.X;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.view.Choreographer;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Xs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class ChoreographerFrameCallbackC1357Xs implements Choreographer.FrameCallback, Handler.Callback {
    public static byte[] A05;
    public static final ChoreographerFrameCallbackC1357Xs A06 = null;
    public int A00;
    public Choreographer A01;
    public final Handler A02;
    public final HandlerThread A03;
    public volatile long A04;

    public static String A01(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A05, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 110);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A05() {
        A05 = new byte[]{122, 71, 80, 111, 83, 94, 70, 90, 77, 5, 121, 77, 94, 82, 90, 109, 90, 83, 90, 94, 76, 90, 124, 87, 80, 77, 90, 80, 88, 77, 94, 79, 87, 90, 77, 104, 87, 90, 91, 81, 120, 76, 95, 83, 91, 108, 91, 82, 91, 95, 77, 91, 118, 91, 82, 78, 91, 76, 104, 77, 71, 80, 93, 30, 77, 95, 83, 78, 82, 87, 80, 89, 30, 90, 87, 77, 95, 92, 82, 91, 90, 30, 90, 75, 91, 30, 74, 81, 30, 78, 82, 95, 74, 88, 81, 76, 83, 30, 91, 76, 76, 81, 76};
    }

    static {
        A05();
        A06 = new ChoreographerFrameCallbackC1357Xs();
    }

    public ChoreographerFrameCallbackC1357Xs() {
        this.A04 = -9223372036854775807L;
        this.A03 = new HandlerThread(A01(0, 35, 81));
        this.A03.start();
        this.A02 = N1.A0c((Looper) AbstractC1062Ln.A01(this.A03.getLooper()), this);
        this.A02.sendEmptyMessage(0);
        this.A01 = null;
    }

    public static ChoreographerFrameCallbackC1357Xs A00() {
        return A06;
    }

    private void A02() {
        if (this.A01 == null) goto L8;
        this.A00++;
        if (this.A00 != 1) goto L9;
        this.A01.postFrameCallback(this);
        return;
    L9:
        return;
    }

    private void A03() {
        this.A01 = Choreographer.getInstance();     // Catch: RuntimeException -> L3
        return;
    L3:
        e = move-exception;
        MV.A0A(A01(35, 23, 80), A01(58, 45, 80), e);
    }

    private void A04() {
        if (this.A01 == null) goto L8;
        this.A00--;
        if (this.A00 != 0) goto L9;
        this.A01.removeFrameCallback(this);
        this.A04 = -9223372036854775807L;
        return;
    L9:
        return;
    }

    public final void A06() {
        this.A02.sendEmptyMessage(1);
    }

    public final void A07() {
        this.A02.sendEmptyMessage(2);
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long r4) {
        this.A04 = r4;
        ((Choreographer) AbstractC1062Ln.A01(this.A01)).postFrameCallbackDelayed(this, 500);
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message r3) {
        switch(r3.what) {
            case 0: goto L10;
            case 1: goto L8;
            case 2: goto L6;
            default: goto L4;
        };
    L4:
        return false;
    L6:
        A04();
        return true;
    L8:
        A02();
        return true;
    L10:
        A03();
        return true;
    }
}
