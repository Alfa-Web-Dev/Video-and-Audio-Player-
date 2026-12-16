package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class M7 {
    public float A00;
    public int A01;
    public int A02;
    public long A03;

    public M7(int r3, int r4) {
        this.A02 = r3;
        this.A01 = r4;
        this.A00 = 1.0f;
    }

    public final M7 A00(float r3) {
        this.A00 = r3;
        return this;
    }

    public final M8 A01() {
        return new M8(this.A02, this.A01, this.A00, this.A03);
    }
}
