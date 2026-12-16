package com.facebook.ads.redexgen.X;

import android.os.Handler;
import android.os.SystemClock;
import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class YB {
    public final Handler A00;
    public final YC A01;

    public YB(Handler r3, YC r4) {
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

    public final void A00(final int r3, final long r4) {
        if (this.A00 == null) goto L6;
        this.A00.post(new Y7(this, r3, r4));
        return;
    }

    public final void A01(final int r3, final long r4) {
        if (this.A00 == null) goto L6;
        this.A00.post(new RunnableC1362Xy(this, r3, r4));
        return;
    }

    public final /* synthetic */ void A02(int r3, long r4) {
        ((YC) N1.A0f(this.A01)).AEV(r3, r4);
    }

    public final /* synthetic */ void A03(int r3, long r4) {
        ((YC) N1.A0f(this.A01)).AEn(r3, r4);
    }

    @MetaExoPlayerCustomization
    public final void A04(int r3, C1278Uk r4) {
        if (this.A01 == null) goto L6;
        this.A00.post(new YA(this, r3, r4));
        return;
    }

    public final void A05(final C1278Uk r3, final OA r4) {
        if (this.A00 == null) goto L6;
        this.A00.post(new Y4(this, r3, r4));
        return;
    }

    public final /* synthetic */ void A06(C1278Uk r3, OA r4) {
        ((YC) N1.A0f(this.A01)).AHf(r3);
        ((YC) N1.A0f(this.A01)).AHg(r3, r4);
    }

    public final void A07(final C1247Td r3) {
        if (this.A00 == null) goto L6;
        this.A00.post(new Y6(this, r3));
        return;
    }

    public final /* synthetic */ void A08(C1247Td r3) {
        ((YC) N1.A0f(this.A01)).AHm(r3);
    }

    public final void A09(final O7 r3) {
        r3.A02();
        if (this.A00 == null) goto L6;
        this.A00.post(new Y8(this, r3));
        return;
    }

    public final void A0A(final O7 r3) {
        if (this.A00 == null) goto L6;
        this.A00.post(new Y2(this, r3));
        return;
    }

    public final /* synthetic */ void A0B(O7 r3) {
        r3.A02();
        ((YC) N1.A0f(this.A01)).AHZ(r3);
    }

    public final /* synthetic */ void A0C(O7 r3) {
        ((YC) N1.A0f(this.A01)).AHa(r3);
    }

    public final void A0D(final Object r5) {
        if (this.A00 == null) goto L6;
        final long r3 = SystemClock.elapsedRealtime();
        this.A00.post(new Y3(this, r5, r3));
        return;
    }

    public final /* synthetic */ void A0E(Object r3, long r4) {
        ((YC) N1.A0f(this.A01)).AGn(r3, r4);
    }

    @MetaExoPlayerCustomization
    public final void A0F(final String r3) {
        if (this.A00 == null) goto L6;
        this.A00.post(new Y5(this, r3));
        return;
    }

    public final void A0G(final String r9, final long r10, final long r12) {
        if (this.A00 == null) goto L6;
        this.A00.post(new Y1(this, r9, r10, r12));
        return;
    }

    public final /* synthetic */ void A0H(String r7, long r8, long r10) {
        ((YC) N1.A0f(this.A01)).AHY(r7, r8, r10);
    }
}
