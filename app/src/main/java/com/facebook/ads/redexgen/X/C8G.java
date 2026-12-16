package com.facebook.ads.redexgen.X;

import androidx.media3.exoplayer.audio.SilenceSkippingAudioProcessor;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.8G, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C8G implements PA {
    public long A00;
    public final long A01;
    public final MW A02;
    public final MW A03;

    public C8G(long r4, long r6, long r8) {
        this.A00 = r4;
        this.A01 = r8;
        this.A03 = new MW();
        this.A02 = new MW();
        this.A03.A04(0);
        this.A02.A04(r6);
    }

    public final void A00(long r3) {
        this.A00 = r3;
    }

    public final void A01(long r3, long r4) {
        if (A02(r3) == false) goto L5;
        return;
    L5:
        this.A03.A04(r3);
        this.A02.A04(r4);
    }

    public final boolean A02(long r5) {
        long lastIndexedTimeUs = this.A03.A03(this.A03.A02() - 1);
        if ((r5 - lastIndexedTimeUs) >= SilenceSkippingAudioProcessor.DEFAULT_MINIMUM_SILENCE_DURATION_US) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.PA
    public final long A8K() {
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.X.ZK
    public final long A8U() {
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.X.ZK
    public final ZJ A9e(long r9) {
        int r7 = N1.A0C(this.A03, r9, true, true);
        ZL r6 = new ZL(this.A03.A03(r7), this.A02.A03(r7));
        if (r6.A01 == r9) goto L7;
        int targetIndex = this.A03.A02();
        if (r7 == (targetIndex - 1)) goto L7;
        int targetIndex2 = r7 + 1;
        long r4 = this.A03.A03(targetIndex2);
        int targetIndex3 = r7 + 1;
        ZL nextSeekPoint = new ZL(r4, this.A02.A03(targetIndex3));
        return new ZJ(r6, nextSeekPoint);
    L7:
        return new ZJ(r6);
    }

    @Override // com.facebook.ads.redexgen.X.PA
    public final long A9u(long r3) {
        int r4 = N1.A0C(this.A02, r3, true, true);
        return this.A03.A03(r4);
    }

    @Override // com.facebook.ads.redexgen.X.ZK
    public final boolean ABR() {
        return true;
    }
}
