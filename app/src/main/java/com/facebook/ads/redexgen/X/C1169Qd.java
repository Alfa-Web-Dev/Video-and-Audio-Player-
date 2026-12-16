package com.facebook.ads.redexgen.X;

import android.os.Handler;
import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Qd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1169Qd {
    public final Handler A00;
    public final InterfaceC1170Qe A01;

    public C1169Qd(Handler r3, InterfaceC1170Qe r4) {
        if (r4 == null) goto L7;
        Handler r5 = (Handler) AbstractC1062Ln.A01(r3);
    L5:
        this.A00 = r5;
        this.A01 = r4;
        return;
    L7:
        r5 = null;
        goto L5
    }

    @MetaExoPlayerCustomization
    public final void A00(final int r3) {
        if (this.A00 == null) goto L6;
        this.A00.post(new QP(this, r3));
        return;
    }

    public final void A01(final int r9, final long r10, final long r12) {
        if (this.A00 == null) goto L6;
        this.A00.post(new QT(this, r9, r10, r12));
        return;
    }

    public final /* synthetic */ void A02(int r7, long r8, long r10) {
        ((InterfaceC1170Qe) N1.A0f(this.A01)).AE5(r7, r8, r10);
    }

    public final void A03(final long r3) {
        if (this.A00 == null) goto L6;
        this.A00.post(new QU(this, r3));
        return;
    }

    public final /* synthetic */ void A04(long r3) {
        ((InterfaceC1170Qe) N1.A0f(this.A01)).AE1(r3);
    }

    public final void A05(final C1278Uk r3, final OA r4) {
        if (this.A00 == null) goto L6;
        this.A00.post(new QY(this, r3, r4));
        return;
    }

    public final /* synthetic */ void A06(C1278Uk r3, OA r4) {
        ((InterfaceC1170Qe) N1.A0f(this.A01)).ADz(r3);
        ((InterfaceC1170Qe) N1.A0f(this.A01)).AE0(r3, r4);
    }

    public final void A07(final O7 r3) {
        r3.A02();
        if (this.A00 == null) goto L6;
        this.A00.post(new QW(this, r3));
        return;
    }

    public final void A08(final O7 r3) {
        if (this.A00 == null) goto L6;
        this.A00.post(new RunnableC1168Qc(this, r3));
        return;
    }

    public final /* synthetic */ void A09(O7 r3) {
        r3.A02();
        ((InterfaceC1170Qe) N1.A0f(this.A01)).ADx(r3);
    }

    public final /* synthetic */ void A0A(O7 r3) {
        ((InterfaceC1170Qe) N1.A0f(this.A01)).ADy(r3);
    }

    public final void A0B(final C1172Qg r3) {
        if (this.A00 == null) goto L6;
        this.A00.post(new QS(this, r3));
        return;
    }

    public final void A0C(final C1172Qg r3) {
        if (this.A00 == null) goto L6;
        this.A00.post(new QO(this, r3));
        return;
    }

    public final void A0D(final Exception r3) {
        if (this.A00 == null) goto L6;
        this.A00.post(new QV(this, r3));
        return;
    }

    public final /* synthetic */ void A0E(Exception r3) {
        ((InterfaceC1170Qe) N1.A0f(this.A01)).AE2(r3);
    }

    @MetaExoPlayerCustomization
    public final void A0F(final String r3) {
        if (this.A00 == null) goto L6;
        this.A00.post(new QZ(this, r3));
        return;
    }

    public final void A0G(final String r9, final long r10, final long r12) {
        if (this.A00 == null) goto L6;
        this.A00.post(new QN(this, r9, r10, r12));
        return;
    }

    public final /* synthetic */ void A0H(String r7, long r8, long r10) {
        ((InterfaceC1170Qe) N1.A0f(this.A01)).ADw(r7, r8, r10);
    }

    public final void A0I(final boolean r3) {
        if (this.A00 == null) goto L6;
        this.A00.post(new QR(this, r3));
        return;
    }

    public final /* synthetic */ void A0J(boolean r3) {
        ((InterfaceC1170Qe) N1.A0f(this.A01)).AH6(r3);
    }

    @MetaExoPlayerCustomization
    public final void A0K(final byte[] r3, final long r4) {
        if (this.A00 == null) goto L6;
        this.A00.post(new RunnableC1166Qa(this, r3, r4));
        return;
    }
}
