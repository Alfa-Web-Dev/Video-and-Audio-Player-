package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1532bt {
    public static byte[] A05;
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;

    static {
        A02();
    }

    public static String A01(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A05, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 8);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        A05 = new byte[]{19, 39, 14, 19, 12, 0, 21, 91, 55, 60, 54, 41, 46, 59, 40, 46, 48, 55, 58, 47, 38, 42, 59, 38, 42};
    }

    public C1532bt(int r3, int r4, int r5, int r6, int r7) {
        this.A02 = r3;
        this.A00 = r4;
        this.A03 = r5;
        this.A04 = r6;
        this.A01 = r7;
    }

    public static C1532bt A00(String r11) {
        int r7 = -1;
        int r8 = -1;
        int r9 = -1;
        int r10 = -1;
        String r3 = A01(1, 7, 105);
        AbstractC1062Ln.A07(r11.startsWith(r3));
        int startTimeIndex = r3.length();
        String[] keys = TextUtils.split(r11.substring(startTimeIndex), A01(0, 1, 55));
        int i3 = 0;
    L3:
        int startTimeIndex2 = keys.length;
        int textIndex = -1;
        if (i3 >= startTimeIndex2) goto L25;
        String r6 = AbstractC1335Wu.A01(keys[i3].trim());
        int startTimeIndex3 = r6.hashCode();
        switch(startTimeIndex3) {
            case 100571: goto L23;
            case 3556653: goto L20;
            case 109757538: goto L17;
            case 109780401: goto L14;
            default: goto L7;
        };
    L7:
        switch(textIndex) {
            case 0: goto L12;
            case 1: goto L11;
            case 2: goto L10;
            case 3: goto L9;
            default: goto L8;
        };
    L9:
        r10 = i3;
        goto L8
    L10:
        r9 = i3;
        goto L8
    L11:
        r8 = i3;
        goto L8
    L12:
        r7 = i3;
    L8:
        i3 = i3 + 1;
        goto L3
    L14:
        if (r6.equals(A01(16, 5, 75)) == false) goto L7;
        textIndex = 2;
        goto L7
    L17:
        if (r6.equals(A01(11, 5, 82)) == false) goto L7;
        textIndex = 0;
        goto L7
    L20:
        if (r6.equals(A01(21, 4, 86)) == false) goto L7;
        textIndex = 3;
        goto L7
    L23:
        if (r6.equals(A01(8, 3, 90)) == false) goto L7;
        textIndex = 1;
        goto L7
    L25:
        if (r7 == (-1)) goto L30;
        if (r8 == (-1)) goto L30;
        if (r10 == (-1)) goto L30;
        return new C1532bt(r7, r8, r9, r10, keys.length);
    L30:
        return null;
    }
}
