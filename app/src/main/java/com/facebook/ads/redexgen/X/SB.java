package com.facebook.ads.redexgen.X;

import androidx.media3.extractor.AacUtil;
import androidx.media3.extractor.Ac3Util;
import androidx.media3.extractor.Ac4Util;
import androidx.media3.extractor.DtsUtil;
import androidx.media3.extractor.MpegAudioUtil;
import androidx.media3.extractor.OpusUtil;
import java.math.RoundingMode;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class SB implements R4 {
    public static String[] A06;
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final int A05;

    static {
        A06 = new String[]{"vVoc5jcdJe2LFOFlAirLALNERYvZ", "DPCZBvkIhTWcn2GI8rqdpX8BFDsy3eq4", "HiiLLUtP6tI8QxYT4tmnS0JrICDK6dk7", "fBHaVoXc674rH5GSwFfIC1ARKs84JuJK", "6OtP1Rm2JuYqTNiTJGDHmmDJE1qpGXzT", "gX0MsemDdUduU6ozFSe6nLCHbSkQOWJi", "oYgRL2moXUWAzw8fTfKC6KPOnPaR16wM", "iHkxWo"};
    }

    public SB(RE r3) {
        this.A02 = RE.A00(r3);
        this.A01 = RE.A01(r3);
        this.A05 = RE.A02(r3);
        this.A04 = RE.A03(r3);
        this.A03 = RE.A04(r3);
        this.A00 = RE.A05(r3);
    }

    public static int A00(int r3) {
        switch(r3) {
            case 5: goto L33;
            case 6: goto L28;
            case 7: goto L25;
            case 8: goto L23;
            case 9: goto L21;
            case 10: goto L19;
            case 11: goto L17;
            case 12: goto L15;
            case 13: goto L4;
            case 14: goto L13;
            case 15: goto L11;
            case 16: goto L9;
            case 17: goto L7;
            case 18: goto L28;
            case 19: goto L4;
            case 20: goto L5;
            default: goto L4;
        };
    L5:
        return OpusUtil.MAX_BYTES_PER_SECOND;
    L7:
        return Ac4Util.MAX_RATE_BYTES_PER_SECOND;
    L9:
        return AacUtil.AAC_XHE_MAX_RATE_BYTES_PER_SECOND;
    L11:
        return 8000;
    L13:
        return Ac3Util.TRUEHD_MAX_RATE_BYTES_PER_SECOND;
    L15:
        return 7000;
    L17:
        return AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND;
    L19:
        return 100000;
    L21:
        return MpegAudioUtil.MAX_RATE_BYTES_PER_SECOND;
    L23:
        return DtsUtil.DTS_HD_MAX_RATE_BYTES_PER_SECOND;
    L25:
        return DtsUtil.DTS_MAX_RATE_BYTES_PER_SECOND;
    L33:
        return Ac3Util.AC3_MAX_RATE_BYTES_PER_SECOND;
    L4:
        throw new IllegalArgumentException();
    L28:
        if (A06[7].length() == 8) goto L32;
        A06[2] = "uPw02FGMQS2L9yJBYxI8Noq2zCvZ632B";
        return 768000;
    L32:
        throw new RuntimeException();
    }

    private final int A01(int r5) {
        int r3 = A00(r5);
        int maxByteRate = this.A03;
        return AnonymousClass18.A02((((long) maxByteRate) * ((long) r3)) / 1000000);
    }

    private final int A02(int r5, int r6) {
        int r3 = this.A04;
        if (r5 != 5) goto L6;
        int bufferSizeUs = this.A00;
        r3 = r3 * bufferSizeUs;
    L6:
        if (r6 == (-1)) goto L10;
        int bufferSizeUs2 = C3D.A00(r6, 8, RoundingMode.CEILING);
    L9:
        return AnonymousClass18.A02((((long) r3) * ((long) bufferSizeUs2)) / 1000000);
    L10:
        bufferSizeUs2 = A00(r5);
        goto L9
    }

    public static int A03(int r3, int r4, int r5) {
        return AnonymousClass18.A02(((((long) r3) * ((long) r4)) * ((long) r5)) / 1000000);
    }

    private final int A04(int r4, int r5, int r6) {
        int maxAppBufferSize = this.A05 * r4;
        int targetBufferSize = this.A02;
        int minAppBufferSize = A03(targetBufferSize, r5, r6);
        int targetBufferSize2 = this.A01;
        return N1.A07(maxAppBufferSize, minAppBufferSize, A03(targetBufferSize2, r5, r6));
    }

    private final int A05(int r3, int r4, int r5, int r6, int r7, int r8) {
        switch(r5) {
            case 0: goto L10;
            case 1: goto L8;
            case 2: goto L6;
            default: goto L4;
        };
    L4:
        throw new IllegalArgumentException();
    L6:
        return A02(r4, r8);
    L8:
        return A01(r4);
    L10:
        return A04(r3, r7, r6);
    }

    @Override // com.facebook.ads.redexgen.X.R4
    public final int A7f(int r4, int r5, int r6, int r7, int r8, int r9, double r10) {
        int bufferSize = A05(r4, r5, r6, r7, r8, r9);
        return (((Math.max(r4, (int) (((double) bufferSize) * r10)) + r7) - 1) / r7) * r7;
    }
}
