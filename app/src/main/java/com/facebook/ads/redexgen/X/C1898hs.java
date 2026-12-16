package com.facebook.ads.redexgen.X;

import android.view.WindowInsets;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.hs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1898hs {
    public final Object A00;

    public C1898hs(Object r3) {
        this.A00 = r3;
    }

    public static C1898hs A00(Object r3) {
        if (r3 != null) goto L6;
        return null;
    L6:
        return new C1898hs(r3);
    }

    public static Object A01(C1898hs r3) {
        if (r3 != null) goto L6;
        return null;
    L6:
        return r3.A00;
    }

    public final int A02() {
        return ((WindowInsets) this.A00).getSystemWindowInsetBottom();
    }

    public final int A03() {
        return ((WindowInsets) this.A00).getSystemWindowInsetLeft();
    }

    public final int A04() {
        return ((WindowInsets) this.A00).getSystemWindowInsetRight();
    }

    public final int A05() {
        return ((WindowInsets) this.A00).getSystemWindowInsetTop();
    }

    public final C1898hs A06(int r3, int r4, int r5, int r6) {
        return new C1898hs(((WindowInsets) this.A00).replaceSystemWindowInsets(r3, r4, r5, r6));
    }

    public final boolean A07() {
        return ((WindowInsets) this.A00).isConsumed();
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
        C1898hs r6 = (C1898hs) r5;
        if (this.A00 != null) goto L18;
        if (r6.A00 != null) goto L15;
        return true;
    L15:
        return false;
    L18:
        return this.A00.equals(r6.A00);
    }

    public final int hashCode() {
        if (this.A00 != null) goto L7;
        return 0;
    L7:
        return this.A00.hashCode();
    }
}
