package com.facebook.ads.redexgen.X;

import android.graphics.Rect;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Gu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C0944Gu {
    public static String[] A02;
    public final Rect A00;
    public final Rect A01;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private boolean A01(C05902k<C2212n2, C2217n7> r4, C2Y r5) {
        float r3 = -1.0f;
        r3 = r5.AAB(r4);     // Catch: IllegalStateException -> L27
    L5:
        if (r3 <= 0.0f) goto L10;
        if (A00(r4) == false) goto L10;
        return true;
    L10:
        if (r4.A06.A00().getGlobalVisibleRect(this.A01) == true) goto L12;
    L16:
        r5.AAA(this.A00);
        r5.A8o(r4, this.A01);
        if ((this.A00.bottom - this.A00.top) > 0) goto L19;
    L26:
        boolean r6 = false;
    L21:
        if (r6 == true) goto L23;
    L25:
        return false;
    L23:
        if (A00(r4) == false) goto L25;
        return true;
    L19:
        if ((this.A01.bottom - this.A00.top) <= 0) goto L26;
        r6 = true;
        goto L21
    L12:
        if ((this.A01.bottom - this.A01.top) <= 0) goto L16;
        if (A00(r4) == false) goto L16;
        return true;
    }

    static {
        A02 = new String[]{"AMQNzlG2eGPOJo74lPpddO6twtMEce", "8uZuLGh3CZSzV4eSaK74M9a8aAW81o1g", "CYs8BZmCr6kO5jRRUq4laItl384RlovT", "PO4hUmmCpilEicL1R3sLdD9hI0Kiey5Z", "WmgRsP13YsLJamj9MMjVCco3tjnpIVCq", "0ErvOAeoLZJf3MJzf6jF5Cw5BrHPqp", "S0kgbIpbc64QMPj8XCJtTK8zDrzNpUnW", "MO6xPizLQkqntlkNHRrNVg7dZ2stU5UP"};
    }

    public C0944Gu() {
        this.A00 = new Rect();
        this.A01 = new Rect();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.2k != com.instagram.common.viewpoint.core.ViewpointData<com.facebook.ads.internal.impressionsecondchannel.model.Impression, com.facebook.ads.internal.impressionsecondchannel.state.ImpressionState> */
    public static boolean A00(C05902k<C2212n2, C2217n7> r3) {
        if (r3.A06.A05() == false) goto L7;
        return r3.A07.A07();
    L7:
        if (r3.A06.A06() == true) goto L10;
        return true;
    L10:
        C2217n7 r4 = r3.A07;
        String[] r5 = A02;
        String r6 = r5[3];
        String r7 = r5[2];
        if (r6.charAt(7) != r7.charAt(7)) goto L13;
        String[] r8 = A02;
        r8[3] = "8O0EOVeCMdEJdeSbYPFIeNjJXhTUSITs";
        r8[2] = "Km62DwbCV8Ma1ecjtuIU72b1y8KakI9d";
        return r4.A06();
    L13:
        throw new RuntimeException();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.2k != com.instagram.common.viewpoint.core.ViewpointData<com.facebook.ads.internal.impressionsecondchannel.model.Impression, com.facebook.ads.internal.impressionsecondchannel.state.ImpressionState> */
    public final void A02(C05902k<C2212n2, C2217n7> r4, C2Y r5) {
        if (r4.A07.A04() == false) goto L8;
        if (A01(r4, r5) == false) goto L8;
        r4.A07.A01();
        r4.A06.A02().ACn(r4.A06.A03(), r4.A06.A04());
    L8:
        if (r4.A07.A05() == true) goto L10;
        return;
    L10:
        if (C2205mv.A1l(r4.A06.A01()) == false) goto L14;
        r4.A07.A02();
        r4.A06.A02().AC9(r4.A06.A03(), r4.A06.A04());
        return;
    }
}
