package com.facebook.ads.redexgen.X;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class OM implements InterfaceC1508bV {
    public static final OM A01 = null;
    public final List<C1245Tb> A00;

    static {
        A01 = new OM();
    }

    public OM() {
        this.A00 = Collections.emptyList();
    }

    public OM(C1245Tb r3) {
        this.A00 = Collections.singletonList(r3);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1508bV
    public final List<C1245Tb> A88(long r4) {
        if (r4 < 0) goto L7;
        return this.A00;
    L7:
        return Collections.emptyList();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1508bV
    public final long A8e(int r3) {
        if (r3 != 0) goto L6;
        boolean r4 = true;
    L4:
        AbstractC1062Ln.A07(r4);
        return 0;
    L6:
        r4 = false;
        goto L4
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1508bV
    public final int A8f() {
        return 1;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1508bV
    public final int A9D(long r4) {
        if (r4 >= 0) goto L6;
        return 0;
    L6:
        return -1;
    }
}
