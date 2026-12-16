package com.facebook.ads.redexgen.X;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class OJ implements InterfaceC1508bV {
    public final List<C1566cR> A00;
    public final long[] A01;
    public final long[] A02;

    public OJ(List<C1566cR> r8) {
        this.A00 = Collections.unmodifiableList(new ArrayList(r8));
        this.A01 = new long[r8.size() * 2];
        int r6 = 0;
    L3:
        int cueIndex = r8.size();
        if (r6 >= cueIndex) goto L6;
        C1566cR r5 = r8.get(r6);
        int r4 = r6 * 2;
        this.A01[r4] = r5.A01;
        int arrayIndex = r4 + 1;
        this.A01[arrayIndex] = r5.A00;
        r6 = r6 + 1;
        goto L3
    L6:
        this.A02 = Arrays.copyOf(this.A01, this.A01.length);
        Arrays.sort(this.A02);
    }

    public static /* synthetic */ int A00(C1566cR r3, C1566cR r4) {
        return Long.compare(r3.A01, r4.A01);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1508bV
    public final List<C1245Tb> A88(long r8) {
        ArrayList r4 = new ArrayList();
        ArrayList r3 = new ArrayList();
        int r6 = 0;
    L4:
        if (r6 >= this.A00.size()) goto L14;
        if (this.A01[r6 * 2] > r8) goto L12;
        if (r8 >= this.A01[(r6 * 2) + 1]) goto L12;
        C1566cR r5 = this.A00.get(r6);
        if (r5.A02.A01 != (-3.4028235E38f)) goto L13;
        r3.add(r5);
        goto L12
    L13:
        r4.add(r5.A02);
    L12:
        r6 = r6 + 1;
        goto L4
    L14:
        Collections.sort(r3, new C1576cb());
        int i3 = 0;
    L16:
        if (i3 >= r3.size()) goto L18;
        r4.add(((C1566cR) r3.get(i3)).A02.A02().A07((-1) - i3, 1).A0H());
        i3 = i3 + 1;
        goto L16
    L18:
        return r4;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1508bV
    public final long A8e(int r3) {
        boolean r4 = true;
        if (r3 < 0) goto L10;
        boolean r5 = true;
    L5:
        AbstractC1062Ln.A07(r5);
        if (r3 >= this.A02.length) goto L9;
    L7:
        AbstractC1062Ln.A07(r4);
        return this.A02[r3];
    L9:
        r4 = false;
        goto L7
    L10:
        r5 = false;
        goto L5
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1508bV
    public final int A8f() {
        return this.A02.length;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1508bV
    public final int A9D(long r3) {
        int r4 = N1.A0K(this.A02, r3, false, false);
        int index = this.A02.length;
        if (r4 >= index) goto L5;
        return r4;
    L5:
        return -1;
    }
}
