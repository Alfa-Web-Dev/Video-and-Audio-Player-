package com.facebook.ads.redexgen.X;

import com.google.common.base.ElementTypesAreNonnullByDefault;
import cz.msebera.android.httpclient.message.TokenParser;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@ElementTypesAreNonnullByDefault
public abstract class A6 implements WW<Character> {
    public static byte[] A00;
    public static String[] A01;

    public static String A06(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A00, r4, r4 + r5);
        int r8 = 0;
    L4:
        if (r8 >= r7.length) goto L11;
        byte r3 = r7[r8];
        if (A01[2].length() != 25) goto L8;
        A01[3] = "GCNct8dUKS5Qw929iXaDghOlI4Hpgmaf";
        r7[r8] = (byte) ((r3 - r6) - 81);
        r8 = r8 + 1;
        goto L4
    L8:
        throw new RuntimeException();
    L11:
        return new String(r7);
    }

    public static void A07() {
        if (A01[5].charAt(4) != 'd') goto L5;
        A01[6] = "gmMuhJyoJZysiropfk5zNccQaZAT";
        A00 = new byte[]{-80, -79, -78, -77, -76, -75, -74, -73, -72, -71, -63, -62, -61, -60, -59, -58};
        return;
    L5:
        throw new RuntimeException();
    }

    public abstract boolean A09(char c3);

    static {
        A01 = new String[]{"GbcfrjLUfp8w0P4gurnefu7qqJ2fGe9p", "yZ1NnIxY3LoDyA1KO25v72kmehW0q22Y", "L6NFLAYfXYXn5jEnCXJVfFMiQ", "fY4zR4wEiUBpjmhWA1NTXgXmQ84pakDY", "aTyjwYRMxP0NkQJYC0w1a11gRifCCOxe", "LAyOdbAMCUXjcKWk9nmscGtooQ76avY5", "8nSriA", "PMSIAx8or4nEOrwH6tq0a7y2ifOPTvto"};
        A07();
    }

    public A6() {
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.facebook.ads.redexgen.X.3e] */
    public static C06093e A02(final char match) {
        return new C06093e(match);
    }

    public static A6 A03() {
        return C3R.A02;
    }

    public static String A04(char c3) {
        String r5 = A06(0, 16, 47);
        char[] r4 = {TokenParser.ESCAPE, 'u', 0, 0, 0, 0};
        int r3 = 0;
    L3:
        String[] r6 = A01;
        String r7 = r6[0];
        String r8 = r6[7];
        if (r7.charAt(15) == r8.charAt(15)) goto L11;
        A01[3] = "6RTpnGqE8iNrYUS4KrMQUlhRqtIpsCCp";
        if (r3 >= 4) goto L8;
        r4[5 - r3] = r5.charAt(c3 & 15);
        c3 = (char) (c3 >> 4);
        r3 = r3 + 1;
        goto L3
    L8:
        String hex = String.copyValueOf(r4);
        return hex;
    L11:
        throw new RuntimeException();
    }

    public static /* synthetic */ String A05(char r3) {
        return A04(r3);
    }

    public int A08(CharSequence sequence, int start) {
        int i3 = sequence.length();
        WZ.A01(start, i3);
    L3:
        if (start >= i3) goto L8;
        if (A09(sequence.charAt(start)) == true) goto L6;
        start = start + 1;
        goto L3
    L6:
        return start;
    L8:
        return -1;
    }

    @Deprecated
    public boolean A0A(Character character) {
        return A09(character.charValue());
    }
}
