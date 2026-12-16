package com.facebook.ads.redexgen.X;

import java.io.Serializable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.gZ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1819gZ implements Serializable {
    public C1818gY A00;
    public C1818gY A01;

    public C1819gZ() {
        this(0.5d, 0.5d);
    }

    public C1819gZ(double r3) {
        this(r3, 0.5d);
    }

    public C1819gZ(double r3, double r4) {
        this.A00 = new C1818gY(r3);
        this.A01 = new C1818gY(r4);
        A02();
    }

    public final C1818gY A00() {
        return this.A00;
    }

    public final C1818gY A01() {
        return this.A01;
    }

    public final void A02() {
        this.A00.A07();
        this.A01.A07();
    }

    public final void A03() {
        this.A00.A08();
        this.A01.A08();
    }

    public final void A04(double r3, double r4) {
        this.A00.A09(r3, r4);
    }

    public final void A05(double r3, double r4) {
        this.A01.A09(r3, r4);
    }
}
