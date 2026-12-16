package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.eR, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1689eR {
    public final long A00;
    public final long A01;

    public C1689eR(long r3, long r4) {
        this.A01 = r3;
        this.A00 = r4;
    }

    public final boolean A00(long r8, long r10) {
        if (this.A00 != (-1)) goto L9;
        if (r8 < this.A01) goto L7;
        return true;
    L7:
        return false;
    L9:
        if (r10 != (-1)) goto L12;
        return false;
    L12:
        if (this.A01 <= r8) goto L14;
    L16:
        return false;
    L14:
        if ((r8 + r10) > (this.A01 + this.A00)) goto L16;
        return true;
    }

    public final boolean A01(long r7, long r9) {
        if (this.A01 > r7) goto L11;
        if (this.A00 != (-1)) goto L7;
    L8:
        return true;
    L7:
        if ((this.A01 + this.A00) > r7) goto L8;
        return false;
    L11:
        if (r9 != (-1)) goto L13;
    L14:
        return true;
    L13:
        if ((r7 + r9) > this.A01) goto L14;
        return false;
    }
}
