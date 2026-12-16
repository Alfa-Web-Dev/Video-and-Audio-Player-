package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class Py implements ZK {
    public final long A00;
    public final boolean A01;
    public final long[] A02;
    public final long[] A03;

    public Py(long[] r9, long[] r10, long r11) {
        if (r9.length != r10.length) goto L17;
        boolean r3 = true;
    L5:
        AbstractC1062Ln.A07(r3);
        int r4 = r10.length;
        if (r4 <= 0) goto L16;
        boolean r5 = true;
    L8:
        this.A01 = r5;
        if (this.A01 == true) goto L11;
    L15:
        this.A02 = r9;
        this.A03 = r10;
    L13:
        this.A00 = r11;
        return;
    L11:
        if (r10[0] <= 0) goto L15;
        int length = r4 + 1;
        this.A02 = new long[length];
        int length2 = r4 + 1;
        this.A03 = new long[length2];
        System.arraycopy(r9, 0, this.A02, 1, r4);
        System.arraycopy(r10, 0, this.A03, 1, r4);
        goto L13
    L16:
        r5 = false;
        goto L8
    L17:
        r3 = false;
        goto L5
    }

    @Override // com.facebook.ads.redexgen.X.ZK
    public final long A8U() {
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.X.ZK
    public final ZJ A9e(long r9) {
        if (this.A01 == false) goto L5;
        int r7 = N1.A0L(this.A03, r9, true, true);
        ZL r6 = new ZL(this.A03[r7], this.A02[r7]);
        if (r6.A01 == r9) goto L11;
        int targetIndex = this.A03.length;
        if (r7 == (targetIndex - 1)) goto L11;
        int targetIndex2 = r7 + 1;
        long r4 = this.A03[targetIndex2];
        int targetIndex3 = r7 + 1;
        ZL rightSeekPoint = new ZL(r4, this.A02[targetIndex3]);
        return new ZJ(r6, rightSeekPoint);
    L11:
        return new ZJ(r6);
    L5:
        return new ZJ(ZL.A03);
    }

    @Override // com.facebook.ads.redexgen.X.ZK
    public final boolean ABR() {
        return this.A01;
    }
}
