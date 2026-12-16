package com.facebook.ads.redexgen.X;

import com.google.common.primitives.ElementTypesAreNonnullByDefault;
import com.inmobi.media.core.config.models.AdConfig;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.3B, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@ElementTypesAreNonnullByDefault
public abstract class C3B {
    public static byte[] A00;
    public static String[] A01;

    public static String A02(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 58);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A03() {
        byte[] r3 = {24, 34, 35, 119, 56, 49, 119, 37, 54, 57, 48, 50, 109, 119, 114, 36};
        if (A01[0].charAt(22) != '2') goto L5;
        String[] r4 = A01;
        r4[2] = "IfLB8qHPPlsLgBe1W0PvwM0Gpb0HNHVP";
        r4[7] = "RyQ660O2dtPdQHGET8HDLY0E3LznaKIT";
        A00 = r3;
        return;
    L5:
        throw new RuntimeException();
    }

    static {
        A01 = new String[]{"2JWexOJxIb5fEwZmQuoYWf2p11HR2A0p", "GAK6KNrz1gdfUDUz3lOEfM1SfApyvgxT", "6Y2UQkkppvmCej4gXjoGEb9O6sq2p9tP", "Hu6W1M", "O0al11Z5cRGPQ2iJLEuTrw3eGJ0BHpF9", "jYN2locYcliQnskIaskglym2bRSFMWG7", "0C9D6f2YAWYW1V8eXA8NFRKCxyVyToRF", "ZDSWeSvoQtrjkzQqFDUNdKl6phEdSBum"};
        A03();
    }

    public static char A00(byte b3, byte b4) {
        return (char) ((b3 << 8) | (b4 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));
    }

    public static char A01(long value) {
        char r4 = (char) value;
        if (r4 != value) goto L7;
        boolean r3 = true;
    L5:
        WZ.A0H(r3, A02(0, 16, 109), value);
        return r4;
    L7:
        r3 = false;
        goto L5
    }

    public static boolean A04(char[] array, char target) {
        int r3 = array.length;
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L9;
        if (array[r4] == target) goto L6;
        r4 = r4 + 1;
        goto L3
    L6:
        return true;
    L9:
        return false;
    }
}
