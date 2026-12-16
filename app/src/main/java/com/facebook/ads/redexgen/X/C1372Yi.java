package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Yi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1372Yi {
    public long A00;
    public long A01;
    public long A02;
    public long A03;
    public long A04;
    public final long A05;
    public final long A06;
    public final long A07;

    public C1372Yi(long r16, long r18, long r20, long r22, long r24, long r26, long r28) {
        this.A06 = r16;
        this.A07 = r18;
        this.A03 = r20;
        this.A01 = r22;
        this.A02 = r24;
        this.A00 = r26;
        this.A05 = r28;
        this.A04 = A05(r18, r20, r22, r24, r26, r28);
    }

    private long A00() {
        return this.A00;
    }

    private long A01() {
        return this.A02;
    }

    private long A02() {
        return this.A04;
    }

    private long A03() {
        return this.A06;
    }

    private long A04() {
        return this.A07;
    }

    public static long A05(long r13, long r15, long r17, long bytesToSkip, long confidenceInterval, long r23) {
        if ((bytesToSkip + 1) < confidenceInterval) goto L5;
    L6:
        return bytesToSkip;
    L5:
        if ((r15 + 1) >= r17) goto L6;
        long r3 = (long) ((r13 - r15) * ((confidenceInterval - bytesToSkip) / (r17 - r15)));
        return N1.A0T(((bytesToSkip + r3) - r23) - (r3 / 20), bytesToSkip, confidenceInterval - 1);
    }

    public static /* synthetic */ long A06(C1372Yi r3) {
        return r3.A03();
    }

    public static /* synthetic */ long A07(C1372Yi r3) {
        return r3.A01();
    }

    public static /* synthetic */ long A08(C1372Yi r3) {
        return r3.A00();
    }

    public static /* synthetic */ long A09(C1372Yi r3) {
        return r3.A02();
    }

    public static /* synthetic */ long A0A(C1372Yi r3) {
        return r3.A04();
    }

    private void A0B() {
        this.A04 = A05(this.A07, this.A03, this.A01, this.A02, this.A00, this.A05);
    }

    private void A0C(long r3, long r4) {
        this.A01 = r3;
        this.A00 = r4;
        A0B();
    }

    private void A0D(long r3, long r4) {
        this.A03 = r3;
        this.A02 = r4;
        A0B();
    }

    public static /* synthetic */ void A0E(C1372Yi r3, long r4, long r5) {
        r3.A0C(r4, r5);
    }

    public static /* synthetic */ void A0F(C1372Yi r3, long r4, long r5) {
        r3.A0D(r4, r5);
    }
}
