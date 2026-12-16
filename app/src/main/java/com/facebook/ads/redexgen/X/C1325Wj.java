package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Wj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1325Wj {
    public final int A00;
    public final C1249Tf A01;
    public final Object A02;
    public final C1156Ph[] A03;
    public final InterfaceC1182Qq[] A04;

    public C1325Wj(C1156Ph[] r3, InterfaceC1182Qq[] r4, C1249Tf r5, Object r6) {
        this.A03 = r3;
        this.A04 = (InterfaceC1182Qq[]) r4.clone();
        this.A01 = r5;
        this.A02 = r6;
        this.A00 = r3.length;
    }

    public final boolean A00(int r3) {
        if (this.A03[r3] == null) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean A01(C1325Wj r4, int r5) {
        if (r4 != null) goto L6;
        return false;
    L6:
        if (N1.A1E(this.A03[r5], r4.A03[r5]) == true) goto L8;
        return false;
    L8:
        if (N1.A1E(this.A04[r5], r4.A04[r5]) == false) goto L12;
        return true;
    L12:
        return false;
    }
}
