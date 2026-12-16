package com.facebook.ads.redexgen.X;

import androidx.media3.exoplayer.RendererCapabilities;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract /* synthetic */ class PX {
    public static int A00(int r3) {
        return A06(r3, 0, 0);
    }

    public static int A01(int r3) {
        return r3 & 24;
    }

    public static int A02(int r3) {
        return r3 & RendererCapabilities.DECODER_SUPPORT_MASK;
    }

    public static int A03(int r3) {
        return r3 & 7;
    }

    public static int A04(int r3) {
        return r3 & 64;
    }

    public static int A05(int r3) {
        return r3 & 32;
    }

    public static int A06(int r3, int r4, int r5) {
        return A07(r3, r4, r5, 0, 128);
    }

    public static int A07(int r3, int r4, int r5, int r6, int r7) {
        return (((r3 | r4) | r5) | r6) | r7;
    }
}
