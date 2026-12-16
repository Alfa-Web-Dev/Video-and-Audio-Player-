package com.facebook.ads.redexgen.X;

import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.nC, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C2222nC {
    public double A00;
    public EnumC2228nI A01;
    public EnumC2229nJ A02;
    public String A03;
    public String A04;
    public Map<String, String> A05;
    public boolean A06;

    public C2222nC() {
    }

    public final C2222nC A00(double r3) {
        this.A00 = r3;
        return this;
    }

    public final C2222nC A01(EnumC2228nI r3) {
        this.A01 = r3;
        return this;
    }

    public final C2222nC A02(EnumC2229nJ r3) {
        this.A02 = r3;
        return this;
    }

    public final C2222nC A03(String r3) {
        this.A03 = r3;
        return this;
    }

    public final C2222nC A04(String r3) {
        this.A04 = r3;
        return this;
    }

    public final C2222nC A05(Map<String, String> mData) {
        this.A05 = mData;
        return this;
    }

    public final C2222nC A06(boolean r3) {
        this.A06 = r3;
        return this;
    }

    public final C2223nD A07(C2097lA r11) {
        return new C2223nD(r11, this.A04, this.A00, this.A03, this.A05, this.A01, this.A02, this.A06);
    }
}
