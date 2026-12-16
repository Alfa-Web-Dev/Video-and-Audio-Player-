package com.facebook.ads.redexgen.X;

import com.facebook.ads.androidx.media3.common.Timeline;
import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class PO {
    public static final C1194Rc A0E = null;
    public final int A00;
    public final long A01;
    public final long A02;
    public final Timeline A03;
    public final C1194Rc A04;
    public final C1194Rc A05;
    public final RS A06;
    public final C1325Wj A07;

    @MetaExoPlayerCustomization
    public final EnumC1347Xh A08;

    @MetaExoPlayerCustomization
    public final boolean A09;
    public final boolean A0A;
    public volatile long A0B;
    public volatile long A0C;
    public volatile long A0D;

    static {
        A0E = new C1194Rc(new Object());
    }

    public PO(Timeline r21, long r22, RS r24, C1325Wj r25) {
        this(r21, A0E, r22, -9223372036854775807L, 1, false, r24, r25, A0E, r22, r22, r22, EnumC1347Xh.A09, false);
    }

    @MetaExoPlayerCustomization
    public PO(Timeline r21, C1194Rc r22, long r23, long r25, int r27, boolean r28, RS r29, C1325Wj r30, C1194Rc r31, long r32, long r34, long r36) {
        this(r21, r22, r23, r25, r27, r28, r29, r30, r31, r32, r34, r36, EnumC1347Xh.A09, false);
    }

    @MetaExoPlayerCustomization
    public PO(@MetaExoPlayerCustomization(type = {"NEW_METHOD_ARGS"}) Timeline r4, @MetaExoPlayerCustomization(type = {"NEW_METHOD_ARGS"}) C1194Rc r5, long r6, long r8, int r10, boolean r11, RS r12, C1325Wj r13, C1194Rc r14, long r15, long r17, long r19, EnumC1347Xh r21, boolean r22) {
        this.A03 = r4;
        this.A05 = r5;
        this.A02 = r6;
        this.A01 = r8;
        this.A0C = r6;
        this.A00 = r10;
        this.A0A = r11;
        this.A06 = r12;
        this.A07 = r13;
        this.A04 = r14;
        this.A0B = r15;
        this.A0D = r17;
        this.A0C = r19;
        this.A08 = r21;
        this.A09 = r22;
    }

    public static void A00(PO r3, PO r4) {
        r4.A0C = r3.A0C;
        r4.A0B = r3.A0B;
        r4.A0D = r3.A0D;
    }

    public final PO A01(int r38) {
        PO r10 = new PO(this.A03, this.A05, this.A02, this.A01, r38, this.A0A, this.A06, this.A07, this.A04, this.A0B, this.A0D, this.A0C, this.A08, this.A09);
        A00(this, r10);
        return r10;
    }

    @MetaExoPlayerCustomization
    public final PO A02(int r38, EnumC1347Xh r39, boolean r40) {
        PO r12 = new PO(this.A03, this.A05, this.A02, this.A01, r38, this.A0A, this.A06, this.A07, this.A04, this.A0B, this.A0D, this.A0C, r39, r40);
        A00(this, r12);
        return r12;
    }

    @MetaExoPlayerCustomization
    public final PO A03(int r37, boolean r38) {
        PO r11 = new PO(this.A03, this.A05, this.A02, this.A01, r37, this.A0A, this.A06, this.A07, this.A04, this.A0B, this.A0D, this.A0C, this.A08, r38);
        A00(this, r11);
        return r11;
    }

    public final PO A04(Timeline r37) {
        PO r10 = new PO(r37, this.A05, this.A02, this.A01, this.A00, this.A0A, this.A06, this.A07, this.A04, this.A0B, this.A0D, this.A0C, this.A08, this.A09);
        A00(this, r10);
        return r10;
    }

    public final PO A05(C1194Rc r38) {
        return new PO(this.A03, this.A05, this.A02, this.A01, this.A00, this.A0A, this.A06, this.A07, r38, this.A0B, this.A0D, this.A0C, this.A08, this.A09);
    }

    public final PO A06(C1194Rc r21, long r22, long r24, long r26) {
        long r7 = r24;
        Timeline r3 = this.A03;
        if (r21.A00() == true) goto L5;
        r7 = -9223372036854775807L;
    L5:
        return new PO(r3, r21, r22, r7, this.A00, this.A0A, this.A06, this.A07, this.A04, this.A0B, r26, r22);
    }

    public final PO A07(RS r37, C1325Wj r38) {
        PO r11 = new PO(this.A03, this.A05, this.A02, this.A01, this.A00, this.A0A, r37, r38, this.A04, this.A0B, this.A0D, this.A0C, this.A08, this.A09);
        A00(this, r11);
        return r11;
    }

    public final PO A08(boolean r39) {
        PO r10 = new PO(this.A03, this.A05, this.A02, this.A01, this.A00, r39, this.A06, this.A07, this.A04, this.A0B, this.A0D, this.A0C, this.A08, this.A09);
        A00(this, r10);
        return r10;
    }
}
