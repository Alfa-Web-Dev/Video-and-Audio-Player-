package com.facebook.ads.redexgen.X;

import android.media.MediaCodec;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Nn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1113Nn {
    public final MediaCodec.CryptoInfo.Pattern A00;
    public final MediaCodec.CryptoInfo A01;

    public C1113Nn(MediaCodec.CryptoInfo r3) {
        this.A01 = r3;
        this.A00 = new MediaCodec.CryptoInfo.Pattern(0, 0);
    }

    public /* synthetic */ C1113Nn(MediaCodec.CryptoInfo r3, C1112Nm r4) {
        this(r3);
    }

    private void A00(int r3, int r4) {
        this.A00.set(r3, r4);
        this.A01.setPattern(this.A00);
    }

    public static /* synthetic */ void A01(C1113Nn r3, int r4, int r5) {
        r3.A00(r4, r5);
    }
}
