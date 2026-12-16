package com.facebook.ads.redexgen.X;

import android.view.View;
import javax.annotation.Nullable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.jF, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC1981jF {
    public static String[] A00;

    static {
        A00 = new String[]{"UqypfisWbLbbWLDfIVvpiaUsz0iS", "wEiCJDeLGzLJebV", "cX", "dRMEhdR7kDOm9Ob", "SmhGT229bW5LAFpAZzaxeRYqKvMDeGhX", "QcSoUKFtoryhyFMFYIfDI81ChPsDlMu7", "SBvSWfqovIH0ljTVzoffsyrdWCNw", "n"};
    }

    public static int A00(@Nullable C1977jB r4, @Nullable AbstractC1946ig r5, View r6, View r7, AbstractC1962iw r8, boolean r9) {
        if (r8.A1T() != 0) goto L5;
        return 0;
    L5:
        if (r4.A03() == 0) goto L19;
        if (r6 == null) goto L20;
        if (r7 == null) goto L21;
        if (r9 == false) goto L12;
        int r3 = r5.A0D(r7);
        int r10 = r5.A0G(r6);
        String[] r11 = A00;
        String r12 = r11[4];
        String r13 = r11[5];
        if (r12.charAt(28) == r13.charAt(28)) goto L18;
        String[] r14 = A00;
        r14[3] = "xd2oZUwi45Npmqe";
        r14[1] = "1k2xoHfklbXXQiR";
        int extend = r5.A0C();
        return Math.min(extend, r3 - r10);
    L18:
        throw new RuntimeException();
    L12:
        return Math.abs(r8.A1o(r6) - r8.A1o(r7)) + 1;
    L21:
        return 0;
    L20:
        return 0;
    L19:
        return 0;
    }

    public static int A01(@Nullable C1977jB r3, @Nullable AbstractC1946ig r4, View r5, View r6, AbstractC1962iw r7, boolean r8) {
        if (r7.A1T() != 0) goto L5;
        return 0;
    L5:
        if (r3.A03() == 0) goto L15;
        if (r5 == null) goto L16;
        if (r6 == null) goto L17;
        if (r8 == false) goto L12;
        int r9 = r4.A0D(r6) - r4.A0G(r5);
        int r10 = r7.A1o(r5);
        int laidOutArea = r7.A1o(r6);
        float r11 = r9 / (Math.abs(r10 - laidOutArea) + 1);
        int laidOutArea2 = r3.A03();
        return (int) (r11 * laidOutArea2);
    L12:
        return r3.A03();
    L17:
        return 0;
    L16:
        return 0;
    L15:
        return 0;
    }

    public static int A02(@Nullable C1977jB r5, @Nullable AbstractC1946ig r6, View r7, View r8, AbstractC1962iw r9, boolean r10, boolean r11) {
        if (r9.A1T() == 0) goto L12;
        int r4 = r5.A03();
        String[] r3 = A00;
        if (r3[3].length() != r3[1].length()) goto L7;
        String[] r12 = A00;
        r12[6] = "xSzU3PMpL9LC7k2G9V08vNIV3nIP";
        r12[0] = "UsrmTbcEPDcBULmsiiLKltF5MwgK";
        if (r4 == 0) goto L12;
        if (r7 == null) goto L12;
        if (r8 == null) goto L12;
        int maxPosition = Math.min(r9.A1o(r7), r9.A1o(r8));
        int r13 = r9.A1o(r7);
        int minPosition = r9.A1o(r8);
        int r14 = Math.max(r13, minPosition);
        if (r11 == false) goto L18;
        int minPosition2 = r5.A03();
        int laidOutArea = Math.max(0, (minPosition2 - r14) - 1);
    L16:
        if (r10 == true) goto L19;
        return laidOutArea;
    L19:
        int itemsBefore = r6.A0D(r8);
        int minPosition3 = r6.A0G(r7);
        int maxPosition2 = Math.abs(itemsBefore - minPosition3);
        int itemsBefore2 = r9.A1o(r7);
        int minPosition4 = r9.A1o(r8);
        float r15 = laidOutArea * (maxPosition2 / (Math.abs(itemsBefore2 - minPosition4) + 1));
        int itemsBefore3 = r6.A0B();
        int minPosition5 = r6.A0G(r7);
        return Math.round(r15 + (itemsBefore3 - minPosition5));
    L18:
        laidOutArea = Math.max(0, maxPosition);
        goto L16
    L7:
        throw new RuntimeException();
    L12:
        return 0;
    }
}
