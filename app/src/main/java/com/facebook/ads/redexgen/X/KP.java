package com.facebook.ads.redexgen.X;

import com.facebook.ads.androidx.media3.common.ColorInfo;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class KP {
    public int A00;
    public int A01;
    public int A02;
    public byte[] A03;

    public KP() {
        this.A01 = -1;
        this.A00 = -1;
        this.A02 = -1;
    }

    public KP(ColorInfo r3) {
        this.A01 = r3.A02;
        this.A00 = r3.A01;
        this.A02 = r3.A03;
        this.A03 = r3.A04;
    }

    public /* synthetic */ KP(ColorInfo r3, KO r4) {
        this(r3);
    }

    public final KP A00(int r3) {
        this.A00 = r3;
        return this;
    }

    public final KP A01(int r3) {
        this.A01 = r3;
        return this;
    }

    public final KP A02(int r3) {
        this.A02 = r3;
        return this;
    }

    public final ColorInfo A03() {
        return new ColorInfo(this.A01, this.A00, this.A02, this.A03);
    }
}
