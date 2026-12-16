package com.facebook.ads.redexgen.X;

import android.media.MediaCodec;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.No, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1114No {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public byte[] A04;
    public byte[] A05;
    public int[] A06;
    public int[] A07;
    public final MediaCodec.CryptoInfo A08;
    public final C1113Nn A09;

    public C1114No() {
        this.A08 = new MediaCodec.CryptoInfo();
        C1113Nn r3 = null;
        if (N1.A02 < 24) goto L5;
        r3 = new C1113Nn(this.A08, null);
    L5:
        this.A09 = r3;
    }

    public final MediaCodec.CryptoInfo A00() {
        return this.A08;
    }

    public final void A01(int r4) {
        if (r4 != 0) goto L5;
        return;
    L5:
        if (this.A06 != null) goto L7;
        this.A06 = new int[1];
        MediaCodec.CryptoInfo r3 = this.A08;
        r3.numBytesOfClearData = this.A06;
    L7:
        int[] r5 = this.A06;
        r5[0] = r5[0] + r4;
    }

    public final void A02(int r3, int[] r4, int[] r5, byte[] r6, byte[] r7, int r8, int r9, int r10) {
        this.A03 = r3;
        this.A06 = r4;
        this.A07 = r5;
        this.A05 = r6;
        this.A04 = r7;
        this.A02 = r8;
        this.A01 = r9;
        this.A00 = r10;
        this.A08.numSubSamples = r3;
        this.A08.numBytesOfClearData = r4;
        this.A08.numBytesOfEncryptedData = r5;
        this.A08.key = r6;
        this.A08.iv = r7;
        this.A08.mode = r8;
        if (N1.A02 < 24) goto L6;
        C1113Nn.A01((C1113Nn) AbstractC1062Ln.A01(this.A09), r9, r10);
        return;
    }
}
