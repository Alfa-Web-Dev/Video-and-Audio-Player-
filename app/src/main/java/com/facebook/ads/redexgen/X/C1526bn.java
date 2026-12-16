package com.facebook.ads.redexgen.X;

import android.util.SparseArray;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1526bn {
    public C1520bh A00;
    public C1522bj A01;
    public final int A02;
    public final int A03;
    public final SparseArray<C1519bg> A04;
    public final SparseArray<C1521bi> A05;
    public final SparseArray<C1519bg> A06;
    public final SparseArray<C1521bi> A07;
    public final SparseArray<C1524bl> A08;

    public C1526bn(int r3, int r4) {
        this.A03 = r3;
        this.A02 = r4;
        this.A08 = new SparseArray();
        this.A06 = new SparseArray();
        this.A07 = new SparseArray();
        this.A04 = new SparseArray();
        this.A05 = new SparseArray();
    }

    public final void A00() {
        this.A08.clear();
        this.A06.clear();
        this.A07.clear();
        this.A04.clear();
        this.A05.clear();
        this.A00 = null;
        this.A01 = null;
    }
}
