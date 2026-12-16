package com.facebook.ads.redexgen.X;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class RP implements InterfaceC1508bV {
    public final long A00;
    public final AbstractC07539k<C1245Tb> A01;

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.9k != com.google.common.collect.ImmutableList<com.facebook.ads.androidx.media3.common.text.Cue> */
    public RP(long r3, AbstractC07539k<C1245Tb> r4) {
        this.A00 = r3;
        this.A01 = r4;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1508bV
    public final List<C1245Tb> A88(long r4) {
        if (r4 < this.A00) goto L7;
        return this.A01;
    L7:
        return Collections.emptyList();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1508bV
    public final long A8e(int r3) {
        if (r3 != 0) goto L6;
        boolean r4 = true;
    L4:
        AbstractC1062Ln.A07(r4);
        return this.A00;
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
        if (this.A00 <= r4) goto L6;
        return 0;
    L6:
        return -1;
    }
}
