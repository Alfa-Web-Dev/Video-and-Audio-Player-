package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class LE {
    public static final int[] A01 = null;
    public final C1026Kb A00;

    static {
        A01 = new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 31, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30};
    }

    public LE() {
        this.A00 = new C1026Kb();
    }

    public final LE A00(int r3) {
        this.A00.A00(r3);
        return this;
    }

    public final LE A01(int r3, boolean r4) {
        this.A00.A01(r3, r4);
        return this;
    }

    public final LE A02(UN r3) {
        this.A00.A02(UN.A00(r3));
        return this;
    }

    public final LE A03(int... r3) {
        this.A00.A03(r3);
        return this;
    }

    public final UN A04() {
        return new UN(this.A00.A04(), null);
    }
}
