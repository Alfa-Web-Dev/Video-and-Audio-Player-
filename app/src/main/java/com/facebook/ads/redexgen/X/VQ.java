package com.facebook.ads.redexgen.X;

import android.util.SparseArray;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class VQ<V> {
    public static String[] A03;
    public int A00;
    public final SparseArray<V> A01;
    public final InterfaceC1072Ly<V> A02;

    static {
        A03 = new String[]{"1ID6HyhCBLNL3z8CrHbV0VbNVc1FqZl", "vF6BhGY3", "D8hYJOY2lSbfNEYJ2qq1iSQYkwnMs6C4", "BXfixXzOl", "UE", "7rPcq", "t9EqYlTteqd23MQLOZxqmglq9yRl7yB", "EBMYDzLlXolVKycf8g8gBkLBPLDrK2km"};
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.VQ != com.facebook.ads.androidx.media3.exoplayer.source.SpannedData<V> */
    public VQ() {
        this(new RU());
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Ly != com.facebook.ads.androidx.media3.common.util.Consumer<V> */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.VQ != com.facebook.ads.androidx.media3.exoplayer.source.SpannedData<V> */
    public VQ(InterfaceC1072Ly<V> r3) {
        this.A01 = new SparseArray();
        this.A02 = r3;
        this.A00 = -1;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.VQ != com.facebook.ads.androidx.media3.exoplayer.source.SpannedData<V> */
    public final V A00() {
        return this.A01.valueAt(this.A01.size() - 1);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.VQ != com.facebook.ads.androidx.media3.exoplayer.source.SpannedData<V> */
    public final V A01(int r3) {
        if (this.A00 != (-1)) goto L6;
        this.A00 = 0;
    L6:
        if (this.A00 <= 0) goto L11;
        if (r3 >= this.A01.keyAt(this.A00)) goto L11;
        this.A00--;
    L11:
        if (this.A00 >= (this.A01.size() - 1)) goto L16;
        if (r3 < this.A01.keyAt(this.A00 + 1)) goto L16;
        this.A00++;
    L16:
        return this.A01.valueAt(this.A00);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.VQ != com.facebook.ads.androidx.media3.exoplayer.source.SpannedData<V> */
    public final void A02() {
        int r3 = 0;
    L4:
        if (r3 >= this.A01.size()) goto L6;
        this.A02.A3V(this.A01.valueAt(r3));
        r3 = r3 + 1;
        goto L4
    L6:
        this.A00 = -1;
        this.A01.clear();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.VQ != com.facebook.ads.androidx.media3.exoplayer.source.SpannedData<V> */
    public final void A03(int r4) {
        int r3 = this.A01.size() - 1;
    L3:
        if (r3 < 0) goto L8;
        if (r4 >= this.A01.keyAt(r3)) goto L8;
        this.A02.A3V(this.A01.valueAt(r3));
        this.A01.removeAt(r3);
        r3 = r3 - 1;
    L8:
        if (this.A01.size() <= 0) goto L12;
        int r5 = Math.min(this.A00, this.A01.size() - 1);
    L10:
        this.A00 = r5;
        return;
    L12:
        r5 = -1;
        goto L10
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.VQ != com.facebook.ads.androidx.media3.exoplayer.source.SpannedData<V> */
    public final void A04(int r7) {
        int r3 = 0;
    L4:
        if (r3 >= (this.A01.size() - 1)) goto L15;
        if (r7 < this.A01.keyAt(r3 + 1)) goto L21;
        InterfaceC1072Ly<V> r5 = this.A02;
        SparseArray<V> r4 = this.A01;
        if (A03[0].length() == 24) goto L14;
        A03[4] = "eerHBUV8bXwvTxOkWnqjIlZ";
        r5.A3V(r4.valueAt(r3));
        this.A01.removeAt(r3);
        if (this.A00 <= 0) goto L12;
        this.A00--;
    L12:
        r3 = r3 + 1;
        goto L4
    L14:
        throw new RuntimeException();
    L21:
        return;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.VQ != com.facebook.ads.androidx.media3.exoplayer.source.SpannedData<V> */
    public final void A05(int r7, V r8) {
        boolean r3 = false;
        if (this.A00 == (-1)) goto L5;
    L8:
        int r4 = this.A01.size();
        if (A03[1].length() != 8) goto L11;
        A03[6] = "StKyv4BomACzuzUvpFcoz14muVDTEo8";
        if (r4 <= 0) goto L21;
        int r5 = this.A01.keyAt(this.A01.size() - 1);
        if (r7 < r5) goto L18;
        r3 = true;
    L18:
        AbstractC1062Ln.A07(r3);
        if (r5 != r7) goto L21;
        this.A02.A3V(this.A01.valueAt(this.A01.size() - 1));
    L21:
        this.A01.append(r7, r8);
        return;
    L11:
        throw new RuntimeException();
    L5:
        if (this.A01.size() != 0) goto L12;
        boolean r6 = true;
    L7:
        AbstractC1062Ln.A08(r6);
        this.A00 = 0;
        goto L8
    L12:
        r6 = false;
        goto L7
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.VQ != com.facebook.ads.androidx.media3.exoplayer.source.SpannedData<V> */
    public final boolean A06() {
        if (this.A01.size() != 0) goto L6;
        return true;
    L6:
        return false;
    }
}
