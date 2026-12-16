package com.facebook.ads.redexgen.X;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Choreographer;
import com.inmobi.media.core.config.models.AdConfig;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class Xv implements Choreographer.FrameCallback, Handler.Callback {
    public static byte[] A05;
    public static String[] A06;
    public static final Xv A07 = null;
    public int A00;
    public Choreographer A01;
    public final Handler A02;
    public final HandlerThread A03;
    public volatile long A04;

    public static String A01(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A05, r4, r4 + r5);
        int r8 = 0;
    L4:
        if (r8 >= r7.length) goto L11;
        int r3 = r7[r8] ^ r6;
        String[] r9 = A06;
        String r10 = r9[2];
        String r11 = r9[1];
        if (r10.length() == r11.length()) goto L9;
        A06[3] = "6u6SI75SPp0WS";
        r7[r8] = (byte) (r3 ^ 95);
        r8 = r8 + 1;
        goto L4
    L9:
        throw new RuntimeException();
    L11:
        return new String(r7);
    }

    public static void A05() {
        A05 = new byte[]{100, 79, 72, 85, 66, 72, 64, 85, 70, 87, 79, 66, 85, 104, 80, 73, 66, 85, 29, 111, 70, 73, 67, 75, 66, 85};
    }

    static {
        A06 = new String[]{"4gnm1DPIFeC", "fhlTAR", "qASII7nnscR34fgQoZ2", "Bv6ddBp0tMQFj", "K2N605CJzjul5Z3Fdn512F5R3z", "QDGJBXO2qPmT9Tn", "8SBY5jLGIONcdQ2BaD6uGK5IC7e1Mm", "iE5i5jisM4fcZg1vIEmAMwZ"};
        A05();
        A07 = new Xv();
    }

    public Xv() {
        this.A04 = -9223372036854775807L;
        this.A03 = new HandlerThread(A01(0, 26, AdConfig.DEFAULT_PING_V2_INTERVAL_NORMAL));
        this.A03.start();
        this.A02 = N1.A0c(this.A03.getLooper(), this);
        this.A02.sendEmptyMessage(0);
    }

    public static Xv A00() {
        return A07;
    }

    private void A02() {
        if (this.A01 != null) goto L5;
        return;
    L5:
        this.A00++;
        if (this.A00 != 1) goto L9;
        this.A01.postFrameCallback(this);
        return;
    }

    private void A03() {
        this.A01 = Choreographer.getInstance();     // Catch: RuntimeException -> L3
        return;
    L3:
        this.A01 = null;
    }

    private void A04() {
        if (this.A01 != null) goto L5;
        return;
    L5:
        this.A00--;
        if (this.A00 != 0) goto L9;
        this.A01.removeFrameCallback(this);
        this.A04 = -9223372036854775807L;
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
        this.A01.postFrameCallbackDelayed(this, 500);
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
