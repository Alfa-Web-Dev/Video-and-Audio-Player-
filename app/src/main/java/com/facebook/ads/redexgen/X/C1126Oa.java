package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Oa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1126Oa implements Comparable<C1126Oa> {
    public int A00;
    public long A01;
    public Object A02;
    public final PS A03;

    public C1126Oa(PS r3) {
        this.A03 = r3;
    }

    private final int A00(C1126Oa r5) {
        if (this.A02 != null) goto L14;
        boolean r3 = true;
    L6:
        if (r5.A02 != null) goto L13;
        boolean r4 = true;
    L8:
        if (r3 == r4) goto L16;
        if (this.A02 == null) goto L23;
        return -1;
    L23:
        return 1;
    L16:
        if (this.A02 != null) goto L18;
        return 0;
    L18:
        int r6 = this.A00 - r5.A00;
        if (r6 == 0) goto L21;
        return r6;
    L21:
        int comparePeriodIndex = N1.A08(this.A01, r5.A01);
        return comparePeriodIndex;
    L13:
        r4 = false;
        goto L8
    L14:
        r3 = false;
        goto L6
    }

    public final void A01(int r3, long r4, Object r5) {
        this.A00 = r3;
        this.A01 = r4;
        this.A02 = r5;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(C1126Oa r3) {
        return A00(r3);
    }
}
