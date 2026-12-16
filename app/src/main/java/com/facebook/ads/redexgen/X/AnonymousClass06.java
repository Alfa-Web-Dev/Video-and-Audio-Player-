package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.06, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public abstract class AnonymousClass06 extends AnonymousClass08 {
    public static byte[] A00;
    public static String[] A01;

    public static String A03(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 48);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A04() {
        A00 = new byte[]{-118, -62, -74, -73, -63, -116, -58, -53, -65, -68, -55, -81, -79, -92, -91, -88, -73};
    }

    static {
        A01 = new String[]{"Yw1Nq8K0UrbKoLJ9J74LN473TvohxVx2", "EJiOOK72k6DndTP1RC5cyuAHWZhQciAS", "R7SMS6aYTdi6jmFrn", "d2iHTisYFyhKDvNXugePomkoo0yKPI4q", "mjRwUhISjmLTECmFZkqx9Kc9az4qDuWf", "cSWeMH8OSgg2X7i7FplIZ87HhO3QHY3N", "", "oEyGnsin16kOVk0kZ"};
        A04();
    }

    public static final boolean A05(String r4, int r5, String r6, int r7, int r8, boolean r9) {
        C1g.A09(r4, A03(0, 6, 30));
        C1g.A09(r6, A03(6, 5, 39));
        if (r9 == true) goto L7;
        return r4.regionMatches(r5, r6, r7, r8);
    L7:
        return r4.regionMatches(r9, r5, r6, r7, r8);
    }

    public static final boolean A06(String r6, String r7, boolean r8) {
        C1g.A09(r6, A03(0, 6, 30));
        C1g.A09(r7, A03(11, 6, 15));
        if (r8 == false) goto L5;
        int r9 = r7.length();
        String[] r3 = A01;
        String r4 = r3[0];
        String r5 = r3[5];
        if (r4.charAt(5) == r5.charAt(5)) goto L11;
        A01[3] = "QYZ9aV5zdwfBvmJPTZaYDiVf3VRgHrZj";
        return A05(r6, 0, r7, 0, r9, r8);
    L11:
        throw new RuntimeException();
    L5:
        return r6.startsWith(r7);
    }

    public static /* synthetic */ boolean A07(String r3, String r4, boolean r5, int r6, Object r7) {
        if ((r6 & 2) == 0) goto L6;
        r5 = false;
    L6:
        return A06(r3, r4, r5);
    }
}
