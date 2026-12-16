package com.facebook.ads.redexgen.X;

import java.util.Set;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.b9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1486b9 {
    public C1476az A00;
    public Set<String> A01;
    public Set<String> A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;

    public C1486b9() {
        this.A04 = true;
    }

    public final C1486b9 A00(C1476az r3) {
        this.A00 = r3;
        return this;
    }

    public final C1486b9 A01(Set<String> pinnedCertificates) {
        this.A01 = pinnedCertificates;
        return this;
    }

    public final C1486b9 A02(Set<String> pinnedPublicKeys) {
        this.A02 = pinnedPublicKeys;
        return this;
    }

    public final C1486b9 A03(boolean r3) {
        this.A04 = r3;
        return this;
    }

    public final C1486b9 A04(boolean r3) {
        this.A03 = r3;
        return this;
    }

    public final C1486b9 A05(boolean r3) {
        this.A05 = r3;
        return this;
    }

    public final C1483b6 A06() {
        return new C1483b6(this.A00, this.A04, this.A02, this.A01, this.A03, this.A05, null);
    }
}
