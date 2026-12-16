package com.facebook.ads.redexgen.X;

import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9I, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class C9I implements T8 {
    public static String[] A04;
    public int A00;
    public NX A01;
    public final ArrayList<InterfaceC1108Ni> A02;
    public final boolean A03;

    @Override // com.facebook.ads.redexgen.X.T8
    public /* synthetic */ Map A9W() {
        return NM.A00(this);
    }

    static {
        A04 = new String[]{"isuZk4LYvPtzcJmYXN55NQD4bjZcpqJn", "6Js", "4Hvb7CdVaEKj9bi8gEJZKIBZaVtBBdMl", "YCKTvsMXz3llo15twFpneIfIj1hgPSnw", "UeqJ4HHO1DLcEUC6RLoigQ09", "r2W4uoxvkTEWcf6mnFycXLGKFVJU", "wE1NNsV0QTEKxapJX1OFponH", "nRXIAIHDX3jmS6ZOUJ00SCHf0iMD"};
    }

    public C9I(boolean r3) {
        this.A03 = r3;
        this.A02 = new ArrayList(1);
    }

    @MetaExoPlayerCustomization
    private final void A0D(NX r4, boolean r5) {
        this.A01 = r4;
        int r3 = 0;
    L3:
        int i3 = this.A00;
        if (r3 >= i3) goto L6;
        this.A02.get(r3).AHR(this, r4, this.A03, r5);
        r3 = r3 + 1;
        goto L3
    }

    public final void A0E() {
        NX r3 = (NX) N1.A0f(this.A01);
        int r4 = 0;
    L4:
        if (r4 >= this.A00) goto L6;
        this.A02.get(r4).AHQ(this, r3, this.A03);
        r4 = r4 + 1;
        goto L4
    L6:
        this.A01 = null;
    }

    public final void A0F(int r7) {
        NX r4 = (NX) N1.A0f(this.A01);
        int r3 = 0;
    L3:
        int r5 = this.A00;
        String[] r6 = A04;
        String r8 = r6[0];
        String r9 = r6[2];
        int i3 = r8.charAt(12);
        if (i3 == r9.charAt(12)) goto L10;
        A04[1] = "0wB";
        if (r3 >= r5) goto L8;
        this.A02.get(r3).AEI(this, r4, this.A03, r7);
        r3 = r3 + 1;
        goto L3
    L8:
        return;
    L10:
        throw new RuntimeException();
    }

    public final void A0G(NX r3) {
        int r4 = 0;
    L3:
        int i3 = this.A00;
        if (r4 >= i3) goto L6;
        this.A02.get(r4);
        r4 = r4 + 1;
        goto L3
    }

    public final void A0H(NX r3) {
        A0D(r3, false);
    }

    @Override // com.facebook.ads.redexgen.X.T8
    public final void A4T(InterfaceC1108Ni r3) {
        AbstractC1062Ln.A01(r3);
        if (this.A02.contains(r3) == true) goto L6;
        this.A02.add(r3);
        this.A00++;
        return;
    }
}
