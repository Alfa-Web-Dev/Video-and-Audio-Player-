package com.facebook.ads.redexgen.X;

import com.facebook.ads.AdExperienceType;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.gM, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC1806gM {
    public static byte[] A00;

    static {
        A03();
    }

    public static String A01(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 23);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A03() {
        A00 = new byte[]{-126, -123, -128, -122, -103, -111, -122, -109, -118, -122, -113, -124, -122, -128, -124, -112, -113, -121, -118, -120, -128, -118, -113, -107, -122, -109, -108, -107, -118, -107, -118, -126, -115, -39, -36, -41, -35, -16, -24, -35, -22, -31, -35, -26, -37, -35, -41, -37, -25, -26, -34, -31, -33, -41, -22, -35, -17, -39, -22, -36, -35, -36, -41, -31, -26, -20, -35, -22, -21, -20, -31, -20, -31, -39, -28};
    }

    public static AdExperienceType A00(String r3) {
        if (r3 != null) goto L6;
        return null;
    L6:
        if (A01(0, 33, 10).equals(r3) == false) goto L10;
        return AdExperienceType.AD_EXPERIENCE_TYPE_INTERSTITIAL;
    L10:
        if (A01(33, 42, 97).equals(r3) == false) goto L14;
        return AdExperienceType.AD_EXPERIENCE_TYPE_REWARDED_INTERSTITIAL;
    L14:
        return AdExperienceType.AD_EXPERIENCE_TYPE_REWARDED;
    }

    public static String A02(AdExperienceType r3) {
        return r3.getAdExperienceType();
    }
}
