package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class Q0 implements ZK {
    public static String[] A02;
    public final long A00;
    public final Z5 A01;

    static {
        A02 = new String[]{"pUODuGoLs0RBc1HRbI4ssTXDTQ3jVfbJ", "j9OkOTgIDXHcW2JsFXJ", "UaUOOqqYQ9", "PFlBLkWaUiZhk4V", "reIPskA1Z6y", "VAzoWSeaxw", "SWcNPeetBjpO7SS", ""};
    }

    public Q0(Z5 r3, long r4) {
        this.A01 = r3;
        this.A00 = r4;
    }

    private ZL A00(long r6, long r8) {
        return new ZL((1000000 * r6) / ((long) this.A01.A07), this.A00 + r8);
    }

    @Override // com.facebook.ads.redexgen.X.ZK
    public final long A8U() {
        return this.A01.A06();
    }

    @Override // com.facebook.ads.redexgen.X.ZK
    public final ZJ A9e(long r11) {
        AbstractC1062Ln.A02(this.A01.A0A);
        long[] r7 = this.A01.A0A.A01;
        long[] r6 = this.A01.A0A.A00;
        int r4 = N1.A0L(r7, this.A01.A07(r11), true, false);
        long r3 = 0;
        if (r4 != (-1)) goto L13;
        long r5 = 0;
    L5:
        if (r4 != (-1)) goto L12;
    L6:
        ZL r8 = A00(r5, r3);
        if (r8.A01 == r11) goto L17;
        int r9 = r7.length;
        if (A02[1].length() != 19) goto L11;
        String[] r10 = A02;
        r10[6] = "PND8aWpeSY3JVnt";
        r10[3] = "FOFlq7HvZMzxxsd";
        if (r4 == (r9 - 1)) goto L17;
        ZL secondSeekPoint = A00(r7[r4 + 1], r6[r4 + 1]);
        return new ZJ(r8, secondSeekPoint);
    L11:
        throw new RuntimeException();
    L17:
        return new ZJ(r8);
    L12:
        r3 = r6[r4];
        goto L6
    L13:
        r5 = r7[r4];
        goto L5
    }

    @Override // com.facebook.ads.redexgen.X.ZK
    public final boolean ABR() {
        return true;
    }
}
