package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bA, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1487bA {
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final long A04;
    public final long A05;
    public final long A06;
    public final C1278Uk A07;
    public final long[] A08;
    public final long[] A09;
    public final C1488bB[] A0A;

    public C1487bA(int r3, int r4, long r5, long r6, long r7, C1278Uk r9, int r10, C1488bB[] r11, int r12, long[] r13, long[] r14) {
        this.A00 = r3;
        this.A03 = r4;
        this.A06 = r5;
        this.A05 = r6;
        this.A04 = r7;
        this.A07 = r9;
        this.A02 = r10;
        this.A0A = r11;
        this.A01 = r12;
        this.A08 = r13;
        this.A09 = r14;
    }

    public final C1488bB A00(int r3) {
        if (this.A0A != null) goto L7;
        return null;
    L7:
        return this.A0A[r3];
    }
}
