package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cW, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1571cW implements Comparable<C1571cW> {
    public final int A00;
    public final C1562cN A01;

    public C1571cW(int r3, C1562cN r4) {
        this.A00 = r3;
        this.A01 = r4;
    }

    private final int A00(C1571cW r3) {
        return Integer.compare(this.A00, r3.A00);
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(C1571cW r3) {
        return A00(r3);
    }
}
