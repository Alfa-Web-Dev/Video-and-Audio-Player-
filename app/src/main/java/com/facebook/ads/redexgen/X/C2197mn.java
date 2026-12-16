package com.facebook.ads.redexgen.X;

import java.io.IOException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.mn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C2197mn {
    public final int A00;
    public final C2194mk A01;

    public C2197mn(int r3, C2194mk r4) {
        this.A00 = r3;
        this.A01 = r4;
    }

    public final int A00() {
        return this.A00;
    }

    public final int A01() throws IOException {
        return this.A01.A05();
    }

    public final C2185mb A02(int r7, byte[] r8, int r9, int[] r10, int r11) throws IOException {
        return this.A01.A06(r7, r8, r9, r10, r11);
    }

    public final void A03() throws IOException {
        this.A01.A07();
    }

    public final void A04() throws IOException {
        this.A01.A08();
    }

    public final boolean A05(byte[] r3) throws IOException {
        return this.A01.A09(r3);
    }
}
