package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.jJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1985jJ {
    public static String[] A02;
    public C1982jG A00;
    public final InterfaceC1983jH A01;

    static {
        A02 = new String[]{"m3GQXqMIPLmV90", "GJHyDe1taa8sHfj0RdGpKE", "t", "zKiEjVGqR6UxWk3mC7l5flqkwPkxbPZ9", "lYl1u7brtSi69pWajNdkV6Hph567Zy88", "N", "zHwy1NdKzCctMJy4ad", "VUD"};
    }

    public C1985jJ(InterfaceC1983jH r3) {
        this.A01 = r3;
        this.A00 = new C1982jG();
    }

    public final View A00(int r9, int r10, int r11, int r12) {
        int r3 = this.A01.A9K();
        int next = this.A01.A9J();
        if (r10 <= r9) goto L17;
        int childEnd = 1;
    L5:
        View r6 = null;
    L6:
        if (r9 == r10) goto L18;
        View r4 = this.A01.A7s(r9);
        int r5 = this.A01.A7v(r4);
        int i3 = this.A01.A7u(r4);
        this.A00.A03(r3, next, r5, i3);
        if (r11 == 0) goto L12;
        this.A00.A01();
        this.A00.A02(r11);
        if (this.A00.A04() == false) goto L12;
        return r4;
    L12:
        if (r12 == 0) goto L16;
        this.A00.A01();
        this.A00.A02(r12);
        if (this.A00.A04() == false) goto L16;
        r6 = r4;
    L16:
        r9 = r9 + childEnd;
        goto L6
    L18:
        return r6;
    L17:
        childEnd = -1;
        goto L5
    }

    public final boolean A01(View r6, int r7) {
        this.A00.A03(this.A01.A9K(), this.A01.A9J(), this.A01.A7v(r6), this.A01.A7u(r6));
        if (r7 == 0) goto L10;
        this.A00.A01();
        this.A00.A02(r7);
        C1982jG r3 = this.A00;
        String[] r4 = A02;
        String r5 = r4[2];
        String r8 = r4[5];
        if (r5.length() != r8.length()) goto L7;
        String[] r9 = A02;
        r9[4] = "CcDsiz54oXOGEpv23ROy12CWsbWYVe77";
        r9[3] = "dAE2WpjUb7j7qwunRRlMht4isYwoMM8P";
        return r3.A04();
    L7:
        throw new RuntimeException();
    L10:
        return false;
    }
}
