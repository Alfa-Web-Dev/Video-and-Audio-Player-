package com.facebook.ads.redexgen.X;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class OP implements InterfaceC1508bV {
    public final List<Long> A00;
    public final List<List<C1245Tb>> A01;

    public OP(List<List<C1245Tb>> r3, List<Long> cueTimesUs) {
        this.A01 = r3;
        this.A00 = cueTimesUs;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1508bV
    public final List<C1245Tb> A88(long r5) {
        int r3 = N1.A0H(this.A00, Long.valueOf(r5), true, false);
        if (r3 != (-1)) goto L7;
        return Collections.emptyList();
    L7:
        return this.A01.get(r3);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1508bV
    public final long A8e(int r3) {
        boolean r4 = true;
        if (r3 < 0) goto L10;
        boolean r5 = true;
    L5:
        AbstractC1062Ln.A07(r5);
        if (r3 >= this.A00.size()) goto L9;
    L7:
        AbstractC1062Ln.A07(r4);
        return this.A00.get(r3).longValue();
    L9:
        r4 = false;
        goto L7
    L10:
        r5 = false;
        goto L5
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1508bV
    public final int A8f() {
        return this.A00.size();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1508bV
    public final int A9D(long r4) {
        int r3 = N1.A0G(this.A00, Long.valueOf(r4), false, false);
        int index = this.A00.size();
        if (r3 >= index) goto L5;
        return r3;
    L5:
        return -1;
    }
}
