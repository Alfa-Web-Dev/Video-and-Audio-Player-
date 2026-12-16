package com.facebook.ads.redexgen.X;

import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.az, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1476az {
    public int A00;
    public int A01;
    public int A02;
    public InterfaceC1505bS A03;
    public Map<String, String> A04;
    public final int A05;
    public final int A06;

    public C1476az(int r3, int r4, int r5, int r6, int r7, Map<String, String> requestHeaders, InterfaceC1505bS r8) {
        this.A06 = r3;
        this.A00 = r4;
        this.A02 = r5;
        this.A05 = r6;
        this.A01 = r7;
        this.A04 = requestHeaders;
        this.A03 = r8;
    }

    public /* synthetic */ C1476az(int r3, int r4, int r5, int r6, int r7, Map r8, InterfaceC1505bS r9, C1482b5 r10) {
        this(r3, r4, r5, r6, r7, r8, r9);
    }

    public final int A00() {
        return this.A00;
    }

    public final int A01() {
        return this.A01;
    }

    public final int A02() {
        return this.A02;
    }

    public final int A03() {
        return this.A05;
    }

    public final int A04() {
        return this.A06;
    }

    public final InterfaceC1505bS A05() {
        return this.A03;
    }

    public final Map<String, String> A06() {
        return this.A04;
    }
}
