package com.facebook.ads.redexgen.X;

import com.inmobi.media.core.config.models.AdConfig;
import java.util.Arrays;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.oG, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC2286oG {
    public static boolean A00;
    public static byte[] A01;
    public static String[] A02;
    public static final Map<String, Long> A03 = null;
    public static final Map<String, Long> A04 = null;
    public static final Map<String, String> A05 = null;

    public static String A01(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A01, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 64);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A04() {
        A01 = new byte[]{-35, 43, -14, -35, 43, -14, -35, 28, -14, -35, 28, -14, -35, 28, -21, 21, -22, -20, -21, -22, -23, 26, -20, 10, 0, 5, -2, -73, 3, -8, 10, 11, -73, -8, -5, -73, 9, -4, 10, 7, 6, 5, 10, -4, 5, 3, 18, -22, -1, 17, 18, -16, 3, 17, 14, 13, 12, 17, 3};
    }

    static {
        A02 = new String[]{"WcKxqk7L6BbuUQ1o7qmtmX6WSmYBceUW", "BgR1wHMut0LLHWxcn1vNnqjOmnDpA7yk", "nofrFHfyJT7pmG0QketyEOeNZ4PDBNqx", "tJ6rTzDc1vJYhzSuFM6hiX1fKi0tAXSV", "zeDIr51bIn8XcOdXOM6dVjfvh9EOKJZZ", "x4ZdmXYSSnH60B6WOaypztUTceO04NF4", "XXJyOaEVU", "eLFDRkAKNxNhqN4Dib4JBju5Hz9f2MYZ"};
        A04();
        A04 = new ConcurrentHashMap();
        A03 = new ConcurrentHashMap();
        A05 = new ConcurrentHashMap();
        A00 = false;
    }

    public static long A00(String r3, EnumC2267nx r4) {
        if (A04.containsKey(r3) == false) goto L7;
        return A04.get(r3).longValue();
    L7:
        switch(C2285oF.A00[r4.ordinal()]) {
            case 1: goto L10;
            case 2: goto L10;
            case 3: goto L10;
            case 4: goto L10;
            default: goto L8;
        };
    L8:
        return -1000;
    L10:
        return 15000;
    }

    public static String A02(C2287oH r5) {
        String r4 = A01(22, 22, 87);
        String r3 = A01(14, 8, 116);
        AbstractC2275o5.A05(A01(44, 15, 94), r4, r3);
        return A05.get(A03(r5));
    }

    public static String A03(C2287oH r9) {
        Locale r4 = Locale.US;
        String r8 = r9.A09();
        EnumC2267nx r7 = r9.A07();
        if (r9.A08() != null) goto L11;
        int r3 = 0;
    L5:
        Integer r5 = Integer.valueOf(r3);
        if (r9.A08() != null) goto L10;
        int r6 = 0;
    L9:
        return String.format(r4, A01(0, 14, AdConfig.DEFAULT_PING_V2_INTERVAL_NORMAL), new Object[]{r8, r7, r5, Integer.valueOf(r6), Integer.valueOf(r9.A04())});
    L10:
        r6 = r9.A08().A01();
        goto L9
    L11:
        r3 = r9.A08().A00();
        goto L5
    }

    public static void A05(long r3, C2287oH r5) {
        A04.put(A03(r5), Long.valueOf(r3));
    }

    public static void A06(C2287oH r4) {
        A03.put(A03(r4), Long.valueOf(System.currentTimeMillis()));
    }

    public static void A07(String r3, C2287oH r4) {
        A05.put(A03(r4), r3);
    }

    public static boolean A08(C2287oH r8) {
        if (A00 == false) goto L5;
        return false;
    L5:
        String r4 = A03(r8);
        if (A03.containsKey(r4) == true) goto L8;
        return false;
    L8:
        Long r3 = A03.get(r4);
        if (A02[3].charAt(17) != 'M') goto L11;
        A02[6] = "HNdF4hlEpt9Mz";
        long r5 = r3.longValue();
        long r6 = A00(r4, r8.A07());
        if ((System.currentTimeMillis() - r5) >= r6) goto L16;
        return true;
    L16:
        return false;
    L11:
        throw new RuntimeException();
    }
}
