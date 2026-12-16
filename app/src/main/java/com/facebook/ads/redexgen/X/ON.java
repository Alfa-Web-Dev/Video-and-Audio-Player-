package com.facebook.ads.redexgen.X;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class ON implements InterfaceC1508bV {
    public final C1547c8 A00;
    public final Map<String, C1554cF> A01;
    public final Map<String, String> A02;
    public final Map<String, C1548c9> A03;
    public final long[] A04;

    public ON(C1547c8 r3, Map<String, C1554cF> r4, Map<String, C1548c9> r5, Map<String, String> imageMap) {
        this.A00 = r3;
        this.A03 = r5;
        this.A02 = imageMap;
        if (r4 == null) goto L7;
        Map<String, C1554cF> r6 = Collections.unmodifiableMap(r4);
    L5:
        this.A01 = r6;
        this.A04 = r3.A0G();
        return;
    L7:
        r6 = Collections.emptyMap();
        goto L5
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1508bV
    public final List<C1245Tb> A88(long r7) {
        return this.A00.A0E(r7, this.A01, this.A03, this.A02);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1508bV
    public final long A8e(int r3) {
        return this.A04[r3];
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1508bV
    public final int A8f() {
        return this.A04.length;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1508bV
    public final int A9D(long r3) {
        int r4 = N1.A0K(this.A04, r3, false, false);
        int index = this.A04.length;
        if (r4 >= index) goto L5;
        return r4;
    L5:
        return -1;
    }
}
