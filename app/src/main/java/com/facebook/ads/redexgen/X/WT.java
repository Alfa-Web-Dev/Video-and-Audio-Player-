package com.facebook.ads.redexgen.X;

import com.facebook.ads.redexgen.X.WT;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class WT<T extends WT<T>> {
    public final int A00;
    public final int A01;
    public final C1278Uk A02;
    public final C1268Tz A03;

    public abstract int A08();

    public abstract boolean A09(T r3);

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.WT != com.facebook.ads.androidx.media3.exoplayer.trackselection.DefaultTrackSelector$TrackInfo<T extends com.facebook.ads.redexgen.X.WT<T>> */
    public WT(int r3, C1268Tz r4, int r5) {
        this.A00 = r3;
        this.A03 = r4;
        this.A01 = r5;
        this.A02 = r4.A08(r5);
    }
}
