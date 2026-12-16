package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class OA {
    public final int A00;
    public final int A01;
    public final C1278Uk A02;
    public final C1278Uk A03;
    public final String A04;

    public OA(String r3, C1278Uk r4, C1278Uk r5, int r6, int r7) {
        if (r6 == 0) goto L5;
        if (r7 == 0) goto L5;
        boolean r8 = false;
    L6:
        AbstractC1062Ln.A07(r8);
        this.A04 = AbstractC1062Ln.A05(r3);
        this.A03 = (C1278Uk) AbstractC1062Ln.A01(r4);
        this.A02 = (C1278Uk) AbstractC1062Ln.A01(r5);
        this.A01 = r6;
        this.A00 = r7;
        return;
    L5:
        r8 = true;
        goto L6
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L9:
        return false;
    L8:
        if (getClass() != r5.getClass()) goto L9;
        OA r6 = (OA) r5;
        if (this.A01 == r6.A01) goto L13;
    L21:
        return false;
    L13:
        if (this.A00 != r6.A00) goto L21;
        if (this.A04.equals(r6.A04) == false) goto L21;
        if (this.A03.equals(r6.A03) == false) goto L21;
        if (this.A02.equals(r6.A02) == false) goto L21;
        return true;
    }

    public final int hashCode() {
        int hashCode = this.A01;
        int hashCode2 = ((((17 * 31) + hashCode) * 31) + this.A00) * 31;
        int hashCode3 = this.A04.hashCode();
        int hashCode4 = (((hashCode2 + hashCode3) * 31) + this.A03.hashCode()) * 31;
        int hashCode5 = this.A02.hashCode();
        return hashCode4 + hashCode5;
    }
}
