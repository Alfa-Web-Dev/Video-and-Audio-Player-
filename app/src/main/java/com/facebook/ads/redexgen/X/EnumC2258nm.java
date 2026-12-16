package com.facebook.ads.redexgen.X;

import com.facebook.ads.VideoAutoplayBehavior;
import java.util.Arrays;
import javax.annotation.Nullable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.nm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final enum EnumC2258nm extends Enum<EnumC2258nm> {
    public static byte[] A00;
    public static String[] A01;
    public static final /* synthetic */ EnumC2258nm[] A02 = null;
    public static final EnumC2258nm A03 = null;
    public static final EnumC2258nm A04 = null;
    public static final EnumC2258nm A05 = null;

    public static String A01(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 116);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        A00 = new byte[]{-57, -56, -55, -60, -40, -49, -41, -11, -20, -20, 22, 21};
    }

    static {
        A01 = new String[]{"Gjwy6cOcQ9K2s9TECvKSb1UBI6p92tWs", "MkJKTqDYMAzsSL3ogCclj8aQMOEn3Zaf", "eTpSOjZOB", "ux", "6lFNHDDwy35cZQ5ctUwn46ZPa5FkYtAF", "2ZxEJa2ax0wS4G", "Utm", "f4eG1TG9uZ10lRPR3hza"};
        A02();
        A03 = new EnumC2258nm(A01(0, 7, 15), 0);
        A05 = new EnumC2258nm(A01(10, 2, 83), 1);
        A04 = new EnumC2258nm(A01(7, 3, 50), 2);
        A02 = A03();
    }

    public EnumC2258nm(String r3, int r4) {
        super(r3, r4);
    }

    public static VideoAutoplayBehavior A00(@Nullable EnumC2258nm r3) {
        if (r3 != null) goto L6;
        return VideoAutoplayBehavior.DEFAULT;
    L6:
        switch(r3.ordinal()) {
            case 0: goto L22;
            case 1: goto L15;
            case 2: goto L14;
            default: goto L7;
        };
    L7:
        VideoAutoplayBehavior r4 = VideoAutoplayBehavior.DEFAULT;
        if (A01[1].charAt(9) == 'M') goto L12;
        A01[5] = "KWBYg9gUO";
        return r4;
    L12:
        throw new RuntimeException();
    L15:
        VideoAutoplayBehavior r5 = VideoAutoplayBehavior.ON;
        String[] r6 = A01;
        String r7 = r6[0];
        String r8 = r6[4];
        if (r7.charAt(5) == r8.charAt(5)) goto L19;
        String[] r9 = A01;
        r9[0] = "jNXTJSXFaHaCK7i5lqJo4GmnkgAhCocQ";
        r9[4] = "apiAoBnIaWOp8nG5E1dZaMbzfZqR1u59";
        return r5;
    L19:
        A01[2] = "D4DDJWMfk";
        return r5;
    L14:
        return VideoAutoplayBehavior.OFF;
    L22:
        return VideoAutoplayBehavior.DEFAULT;
    }

    public static /* synthetic */ EnumC2258nm[] A03() {
        return new EnumC2258nm[]{A03, A05, A04};
    }

    public static EnumC2258nm valueOf(String r3) {
        return (EnumC2258nm) Enum.valueOf(EnumC2258nm.class, r3);
    }

    public static EnumC2258nm[] values() {
        EnumC2258nm[] r3 = A02;
        if (A01[1].charAt(9) == 'M') goto L7;
        String[] r4 = A01;
        r4[6] = "qrA";
        r4[3] = "mB";
        return (EnumC2258nm[]) r3.clone();
    L7:
        throw new RuntimeException();
    }
}
