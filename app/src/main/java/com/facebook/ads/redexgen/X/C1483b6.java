package com.facebook.ads.redexgen.X;

import java.util.Set;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.b6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1483b6 {
    public C1476az A00;
    public Set<String> A01;
    public Set<String> A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;

    public C1483b6(C1476az r3, boolean r4, Set<String> pinnedPublicKeys, Set<String> pinnedCertificates, boolean r5, boolean r6) {
        this.A00 = r3;
        this.A04 = r4;
        this.A02 = pinnedPublicKeys;
        this.A01 = pinnedCertificates;
        this.A03 = r5;
        this.A05 = r6;
    }

    public /* synthetic */ C1483b6(C1476az r3, boolean r4, Set r5, Set r6, boolean r7, boolean r8, C1492bF r9) {
        this(r3, r4, r5, r6, r7, r8);
    }

    public final C1476az A00() {
        return this.A00;
    }

    public final Set<String> A01() {
        return this.A01;
    }

    public final Set<String> A02() {
        return this.A02;
    }

    public final boolean A03() {
        return this.A04;
    }

    public final boolean A04() {
        return this.A03;
    }

    public final boolean A05() {
        return this.A05;
    }
}
