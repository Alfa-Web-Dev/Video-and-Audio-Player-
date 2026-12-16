package com.facebook.ads.redexgen.X;

import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.8i, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class C8i implements InterfaceC1182Qq {
    public int A00;

    @MetaExoPlayerCustomization
    public boolean A01;
    public final int A02;
    public final long[] A03;
    public final C1278Uk[] A04;
    public final int A05;
    public final C1268Tz A06;
    public final int[] A07;

    public C8i(C1268Tz r5, int[] r6, int r7) {
        if (r6.length <= 0) goto L9;
        boolean r3 = true;
    L5:
        AbstractC1062Ln.A08(r3);
        this.A02 = r7;
        this.A06 = (C1268Tz) AbstractC1062Ln.A01(r5);
        this.A05 = r6.length;
        this.A04 = new C1278Uk[this.A05];
        int r4 = 0;
    L6:
        int i3 = r6.length;
        if (r4 >= i3) goto L10;
        C1278Uk[] r8 = this.A04;
        int i4 = r6[r4];
        r8[r4] = r5.A08(i4);
        r4 = r4 + 1;
        goto L6
    L10:
        Arrays.sort(this.A04, new WH());
        this.A07 = new int[this.A05];
        int r9 = 0;
    L11:
        int i5 = this.A05;
        if (r9 >= i5) goto L14;
        int[] r10 = this.A07;
        int i6 = r5.A07(this.A04[r9]);
        r10[r9] = i6;
        r9 = r9 + 1;
        goto L11
    L14:
        int i7 = this.A05;
        this.A03 = new long[i7];
        this.A01 = false;
        return;
    L9:
        r3 = false;
        goto L5
    }

    public static /* synthetic */ int A07(C1278Uk r3, C1278Uk r4) {
        return r4.A05 - r3.A05;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1182Qq
    public void A6W() {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1182Qq
    public void A6t() {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1318Wc
    public final C1278Uk A8m(int r3) {
        return this.A04[r3];
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1318Wc
    public final int A8t(int r3) {
        return this.A07[r3];
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1182Qq
    public final C1278Uk A9f() {
        return this.A04[A9g()];
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1318Wc
    public final C1268Tz A9y() {
        return this.A06;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1318Wc
    public final int AAk(int r3) {
        int r4 = 0;
    L3:
        int i3 = this.A05;
        if (r4 >= i3) goto L9;
        int i4 = this.A07[r4];
        if (i4 == r3) goto L7;
        r4 = r4 + 1;
        goto L3
    L7:
        return r4;
    L9:
        return -1;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1182Qq
    public void AGP(float r3) {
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
        C8i r6 = (C8i) r5;
        if (this.A06 == r6.A06) goto L13;
    L15:
        return false;
    L13:
        if (Arrays.equals(this.A07, r6.A07) == false) goto L15;
        return true;
    }

    public final int hashCode() {
        if (this.A00 != 0) goto L6;
        this.A00 = (System.identityHashCode(this.A06) * 31) + Arrays.hashCode(this.A07);
    L6:
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1318Wc
    public final int length() {
        return this.A07.length;
    }
}
