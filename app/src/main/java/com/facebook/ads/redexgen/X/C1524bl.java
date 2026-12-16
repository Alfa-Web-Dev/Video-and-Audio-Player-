package com.facebook.ads.redexgen.X;

import android.util.SparseArray;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1524bl {
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final int A06;
    public final int A07;
    public final int A08;
    public final SparseArray<C1525bm> A09;
    public final boolean A0A;

    public C1524bl(int r3, boolean r4, int r5, int r6, int r7, int r8, int r9, int r10, int r11, int r12, SparseArray<C1525bm> r13) {
        this.A03 = r3;
        this.A0A = r4;
        this.A08 = r5;
        this.A02 = r6;
        this.A04 = r7;
        this.A01 = r8;
        this.A00 = r9;
        this.A07 = r10;
        this.A06 = r11;
        this.A05 = r12;
        this.A09 = r13;
    }

    public final void A00(C1524bl r6) {
        SparseArray<C1525bm> r4 = r6.A09;
        int r3 = 0;
    L4:
        if (r3 >= r4.size()) goto L6;
        SparseArray<C1525bm> r5 = this.A09;
        int i3 = r4.keyAt(r3);
        r5.put(i3, r4.valueAt(r3));
        r3 = r3 + 1;
        goto L4
    }
}
