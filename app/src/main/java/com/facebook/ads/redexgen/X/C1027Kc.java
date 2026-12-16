package com.facebook.ads.redexgen.X;

import android.util.SparseBooleanArray;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Kc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1027Kc {
    public final SparseBooleanArray A00;

    public C1027Kc(SparseBooleanArray r3) {
        this.A00 = r3;
    }

    public /* synthetic */ C1027Kc(SparseBooleanArray r3, C1025Ka r4) {
        this(r3);
    }

    public final int A00() {
        return this.A00.size();
    }

    public final int A01(int r3) {
        AbstractC1062Ln.A00(r3, 0, A00());
        return this.A00.keyAt(r3);
    }

    public final boolean equals(Object r6) {
        if (this != r6) goto L6;
        return true;
    L6:
        if ((r6 instanceof C1027Kc) == true) goto L8;
        return false;
    L8:
        C1027Kc r7 = (C1027Kc) r6;
        if (N1.A02 >= 24) goto L22;
        if (A00() == r7.A00()) goto L13;
        return false;
    L13:
        int r3 = 0;
    L15:
        if (r3 >= A00()) goto L20;
        if (A01(r3) != r7.A01(r3)) goto L18;
        r3 = r3 + 1;
        goto L15
    L18:
        return false;
    L20:
        return true;
    L22:
        return this.A00.equals(r7.A00);
    }

    public final int hashCode() {
        if (N1.A02 >= 24) goto L10;
        int i3 = A00();
        int r3 = 0;
    L5:
        int hashCode = A00();
        if (r3 >= hashCode) goto L8;
        int hashCode2 = A01(r3);
        i3 = (i3 * 31) + hashCode2;
        r3 = r3 + 1;
        goto L5
    L8:
        return i3;
    L10:
        return this.A00.hashCode();
    }
}
