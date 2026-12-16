package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.e5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1667e5 {
    public static final C1667e5 A02 = null;
    public byte A00;
    public boolean A01;

    static {
        A02 = new C1667e5();
    }

    public C1667e5() {
        this.A00 = 3;
        this.A01 = true;
    }

    public final boolean equals(Object r4) {
        if (r4 != this) goto L6;
        return true;
    L6:
        if (r4 != null) goto L9;
        return false;
    L9:
        if ((r4 instanceof C1667e5) == false) goto L16;
        C1667e5 r5 = (C1667e5) r4;
        if (this.A00 == r5.A00) goto L13;
    L15:
        return false;
    L13:
        if (this.A01 != r5.A01) goto L15;
        return true;
    L16:
        return false;
    }

    public final int hashCode() {
        return new Byte(this.A00).hashCode() + new Boolean(this.A01).hashCode();
    }
}
