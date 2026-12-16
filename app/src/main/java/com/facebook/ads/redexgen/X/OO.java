package com.facebook.ads.redexgen.X;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class OO implements InterfaceC1508bV {
    public final long[] A00;
    public final C1245Tb[] A01;

    public OO(C1245Tb[] r3, long[] r4) {
        this.A01 = r3;
        this.A00 = r4;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1508bV
    public final List<C1245Tb> A88(long r4) {
        int r3 = N1.A0L(this.A00, r4, true, false);
        if (r3 == (-1)) goto L7;
        if (this.A01[r3] == C1245Tb.A0J) goto L7;
        return Collections.singletonList(this.A01[r3]);
    L7:
        return Collections.emptyList();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1508bV
    public final long A8e(int r3) {
        boolean r4 = true;
        if (r3 < 0) goto L10;
        boolean r5 = true;
    L5:
        AbstractC1062Ln.A07(r5);
        if (r3 >= this.A00.length) goto L9;
    L7:
        AbstractC1062Ln.A07(r4);
        return this.A00[r3];
    L9:
        r4 = false;
        goto L7
    L10:
        r5 = false;
        goto L5
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1508bV
    public final int A8f() {
        return this.A00.length;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1508bV
    public final int A9D(long r3) {
        int r4 = N1.A0K(this.A00, r3, false, false);
        int index = this.A00.length;
        if (r4 >= index) goto L5;
        return r4;
    L5:
        return -1;
    }
}
