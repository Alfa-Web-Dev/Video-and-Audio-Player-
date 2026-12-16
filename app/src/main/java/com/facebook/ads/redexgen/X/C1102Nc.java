package com.facebook.ads.redexgen.X;

import androidx.media3.exoplayer.audio.SilenceSkippingAudioProcessor;
import androidx.media3.extractor.ts.TsExtractor;
import java.io.IOException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Nc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1102Nc implements InterfaceC1377Yn {
    public static String[] A04;
    public final int A00;
    public final int A01;
    public final C1084Mk A02;
    public final C1092Ms A03;

    static {
        A04 = new String[]{"RLAlGP8S1DSoS72DYU8wZ8AX45", "A6eaT6jJa", "2mFwODVwh52i5QBvOlEgNE4ybkDRDOCf", "KuOsktzp3x818lDv5uDr6lC4YF", "wVqU5ZkhhGLQ1t8pizd9XHSKop", "2RKV86AtSMgi18RmHH4LwO1qcK", "HA", "JlThFtiPrXA6USExEli2F6rd93zikkV3"};
    }

    public C1102Nc(int r3, C1092Ms r4, int r5) {
        this.A00 = r3;
        this.A03 = r4;
        this.A01 = r5;
        this.A02 = new C1084Mk();
    }

    private C1375Yl A00(C1084Mk r18, long r19, long r21) {
        int r10 = r18.A0A();
        long r3 = -1;
        long r4 = -1;
        long lastPcrTimeUsInRange = -9223372036854775807L;
    L4:
        if (r18.A07() < 188) goto L8;
        int r9 = AbstractC1605d4.A00(r18.A0l(), r18.A09(), r10);
        int r8 = r9 + TsExtractor.TS_PACKET_SIZE;
        if (r8 > r10) goto L8;
        long r5 = AbstractC1605d4.A01(r18, r9, this.A00);
        if (r5 == (-9223372036854775807L)) goto L26;
        long r6 = this.A03.A06(r5);
        if (A04[1].length() == 15) goto L36;
        String[] r15 = A04;
        r15[2] = "erK58Snr16wV4tgsNlP4CY6fSs4SFCk6";
        r15[7] = "bez4joxev592tBuTsloFEwMQX3bGJ8tl";
        if (r6 > r19) goto L18;
        long endOfLastPacketPositionInStream = r6 + SilenceSkippingAudioProcessor.DEFAULT_MINIMUM_SILENCE_DURATION_US;
        if (endOfLastPacketPositionInStream > r19) goto L24;
        r3 = r9;
        lastPcrTimeUsInRange = r6;
        goto L26
    L24:
        return C1375Yl.A03(((long) r9) + r21);
    L18:
        if (lastPcrTimeUsInRange == (-9223372036854775807L)) goto L20;
        long r7 = r21 + r3;
        String[] r11 = A04;
        if (r11[2].charAt(17) != r11[7].charAt(17)) goto L32;
        String[] r12 = A04;
        r12[4] = "rdKAfEqj9LG96MS1peXmFhiWHg";
        r12[0] = "OVbZe2Ml1jCzI6iN57G5dXZdr2";
        return C1375Yl.A03(r7);
    L32:
        throw new RuntimeException();
    L20:
        return C1375Yl.A04(r6, r21);
    L36:
        throw new RuntimeException();
    L26:
        r18.A0f(r8);
        r4 = r8;
    L8:
        if (lastPcrTimeUsInRange == (-9223372036854775807L)) goto L28;
        return C1375Yl.A05(lastPcrTimeUsInRange, r21 + r4);
    L28:
        return C1375Yl.A03;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1377Yn
    public final void AH0() {
        this.A02.A0i(N1.A07);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1377Yn
    public final C1375Yl AKF(Q3 r7, long r8) throws IOException {
        long r4 = r7.A9Q();
        int r3 = (int) Math.min(this.A01, r7.A90() - r4);
        this.A02.A0d(r3);
        r7.AI7(this.A02.A0l(), 0, r3);
        return A00(this.A02, r8, r4);
    }
}
