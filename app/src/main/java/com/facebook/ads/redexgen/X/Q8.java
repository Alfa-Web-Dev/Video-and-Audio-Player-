package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class Q8 implements ZK {
    public static String[] A07;
    public final int A00;
    public final int A01;
    public final long A02;
    public final long A03;
    public final long A04;
    public final long A05;
    public final boolean A06;

    static {
        A07 = new String[]{"GjHk8AWD2TVOOT2jzpbBbJCRhJebhizv", "xag7ZNs6pnTFqwsqqCU4vJccMl7uKzc9", "jHCbHsWHYM", "W1Yr7F6G3yN", "LQhjbBK4i1zal798rqHgfqclDGuP4QwW", "cCY1vXvWaCqTjOJCeB85QatA3tFfX9", "36a7g9cT3N2JrCp5DqWCsPonKG1SnRAU", "zEdflmCq3MxboQA8nKGj5PFSmrtJUo"};
    }

    public Q8(long r4, long r6, int r8, int r9, boolean r10) {
        this.A05 = r4;
        this.A04 = r6;
        if (r9 != (-1)) goto L5;
        r9 = 1;
    L5:
        this.A01 = r9;
        this.A00 = r8;
        this.A06 = r10;
        if (r4 != (-1)) goto L9;
        this.A02 = -1;
        this.A03 = -9223372036854775807L;
        return;
    L9:
        this.A02 = r4 - r6;
        this.A03 = A01(r4, r6, r8);
    }

    private long A00(long r9) {
        long r3 = (((long) this.A00) * r9) / 8000000;
        long positionOffset = this.A01;
        long r4 = r3 / positionOffset;
        long positionOffset2 = this.A01;
        long positionOffset3 = r4 * positionOffset2;
        if (this.A02 == (-1)) goto L5;
        positionOffset3 = Math.min(positionOffset3, this.A02 - ((long) this.A01));
    L5:
        long positionOffset4 = Math.max(positionOffset3, 0);
        long positionOffset5 = this.A04;
        return positionOffset5 + positionOffset4;
    }

    public static long A01(long r3, long r4, int r6) {
        return ((Math.max(0, r3 - r4) * 8) * 1000000) / ((long) r6);
    }

    public final long A02(long r4) {
        return A01(r4, this.A04, this.A00);
    }

    @Override // com.facebook.ads.redexgen.X.ZK
    public final long A8U() {
        return this.A03;
    }

    @Override // com.facebook.ads.redexgen.X.ZK
    public final ZJ A9e(long r11) {
        if (this.A02 == (-1)) goto L5;
    L8:
        long r3 = A00(r11);
        long seekFramePosition = A02(r3);
        ZL seekPoint = new ZL(seekFramePosition, r3);
        long seekTimeUs = this.A02;
        if (seekTimeUs == (-1)) goto L19;
        if (A07[2].length() != 10) goto L13;
        String[] r4 = A07;
        r4[4] = "8VNUp8lITnRFwilcp6aSSMQppGyl7Yyy";
        r4[6] = "PLanBe1dSws00f3URpCBY0aU2G5amB5J";
        if (seekFramePosition >= r11) goto L19;
        long r7 = ((long) this.A01) + r3;
        long seekTimeUs2 = this.A05;
        if (r7 >= seekTimeUs2) goto L19;
        long seekTimeUs3 = this.A01;
        long seekTimeUs4 = seekTimeUs3 + r3;
        long secondSeekPosition = A02(seekTimeUs4);
        return new ZJ(seekPoint, new ZL(secondSeekPosition, seekTimeUs4));
    L13:
        throw new RuntimeException();
    L19:
        return new ZJ(seekPoint);
    L5:
        if (this.A06 == true) goto L8;
        return new ZJ(new ZL(0, this.A04));
    }

    @Override // com.facebook.ads.redexgen.X.ZK
    public final boolean ABR() {
        if (this.A02 != (-1)) goto L10;
        boolean r3 = this.A06;
        String[] r4 = A07;
        String r5 = r4[1];
        String r6 = r4[0];
        if (r5.charAt(21) != r6.charAt(21)) goto L7;
        String[] r7 = A07;
        r7[5] = "iEAUFAvoGZhInLjeBAgFCvvoNjOp2T";
        r7[7] = "A5KK25RiIaIibNsKr12s0KQxIB2DJA";
        if (r3 == true) goto L10;
        return false;
    L7:
        throw new RuntimeException();
    L10:
        return true;
    }
}
