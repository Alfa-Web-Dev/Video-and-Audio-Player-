package com.facebook.ads.redexgen.X;

import java.io.Serializable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.fi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1767fi implements Serializable {
    public static final long serialVersionUID = 42;
    public final int A00;
    public final String A01;
    public final String A02;
    public final String A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final String A09;
    public final String A0A;
    public final String A0B;

    public C1767fi(C1766fh r3) {
        this.A07 = C1766fh.A01(r3);
        this.A0B = C1766fh.A02(r3);
        this.A09 = C1766fh.A05(r3);
        this.A08 = C1766fh.A06(r3);
        this.A04 = C1766fh.A07(r3);
        this.A03 = C1766fh.A08(r3);
        this.A06 = C1766fh.A09(r3);
        this.A00 = C1766fh.A00(r3);
        this.A0A = C1766fh.A0A(r3);
        this.A05 = C1766fh.A0B(r3);
        this.A02 = C1766fh.A03(r3);
        this.A01 = C1766fh.A04(r3);
    }

    public /* synthetic */ C1767fi(C1766fh r3, C1765fg r4) {
        this(r3);
    }

    public final int A00() {
        return this.A00;
    }

    public final String A01() {
        return this.A01;
    }

    public final String A02() {
        return this.A02;
    }

    public final String A03() {
        if (this.A03 != null) goto L5;
        return "";
    L5:
        return this.A03;
    }

    public final String A04() {
        if (this.A04 != null) goto L5;
        return "";
    L5:
        return this.A04;
    }

    public final String A05() {
        return this.A05;
    }

    public final String A06() {
        return this.A06;
    }

    public final String A07() {
        return this.A07;
    }

    public final String A08() {
        if (this.A08 != null) goto L5;
        return "";
    L5:
        return this.A08;
    }

    public final String A09() {
        if (this.A09 != null) goto L5;
        return "";
    L5:
        return this.A09;
    }

    public final String A0A() {
        return this.A0A;
    }
}
