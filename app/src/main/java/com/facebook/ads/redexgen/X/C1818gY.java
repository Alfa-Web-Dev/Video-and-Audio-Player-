package com.facebook.ads.redexgen.X;

import java.io.Serializable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.gY, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1818gY implements Serializable {
    public double A00;
    public double A01;
    public double A02;
    public double A03;
    public double A04;
    public double A05;
    public double A06;
    public double A07;
    public double A08;
    public double A09;
    public double A0A;
    public int A0B;

    public C1818gY(double r3) {
        this.A05 = r3;
    }

    public final double A00() {
        return this.A00;
    }

    public final double A01() {
        return this.A03;
    }

    public final double A02() {
        return this.A04;
    }

    public final double A03() {
        return this.A06;
    }

    public final double A04() {
        return this.A07;
    }

    public final double A05() {
        return this.A08;
    }

    public final double A06() {
        if (this.A0B != 0) goto L7;
        return 0.0d;
    L7:
        return this.A09;
    }

    public final void A07() {
        this.A00 = 0.0d;
        this.A02 = 0.0d;
        this.A04 = 0.0d;
        this.A03 = 0.0d;
        this.A06 = 0.0d;
        this.A0B = 0;
        this.A08 = 0.0d;
        this.A09 = 1.0d;
        this.A0A = 0.0d;
    }

    public final void A08() {
        this.A01 = 0.0d;
    }

    public final void A09(double r5, double r7) {
        this.A0B++;
        this.A08 += r5;
        this.A02 = r7;
        this.A0A += r7 * r5;
        this.A00 = this.A0A / this.A08;
        this.A09 = Math.min(this.A09, r7);
        this.A06 = Math.max(this.A06, r7);
        if (r7 < this.A05) goto L6;
        this.A04 += r5;
        this.A01 += r5;
        this.A07 = Math.max(this.A07, this.A01);
        return;
    L6:
        this.A03 += r5;
        this.A01 = 0.0d;
    }
}
