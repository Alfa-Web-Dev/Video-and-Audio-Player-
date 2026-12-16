package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ne, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC1104Ne {
    public static byte[] A00;
    public static final Pattern A01 = null;
    public static final Pattern A02 = null;

    public static String A02(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 37);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A04() {
        A00 = new byte[]{27, 19, 47, 47, 43, 14, 47, 50, 55, 8, 47, 34, 46, 47, 50, 40, 50, 53, 36, 47, 53, 97, 41, 36, 32, 37, 36, 51, 50, 97, 26, 34, 25, 18, 15, 7, 18, 20, 3, 18, 19, 87, 52, 24, 25, 3, 18, 25, 3, 90, 59, 18, 25, 16, 3, 31, 87, 44, 108, 87, 92, 65, 73, 92, 90, 77, 92, 93, 25, 122, 86, 87, 77, 92, 87, 77, 20, 107, 88, 87, 94, 92, 25, 98, 62, 78, 51, 72, 119, 108, 97, 112, 102, 53, 61, 42, 47, 61, 42, 47, 73, 113, 62, 56, 73, 113, 62, 60, 105, 73, 63, 60, 58, 61, 73, 113, 62, 60, 43, 48, 61, 44, 58, 105, 97, 21, 45, 98, 96, 100, 97, 21, 45, 98, 96, 102, 97, 118, 115, 21, 45, 98, 53, 21, 99, 96, 66, 89, 84, 69, 83, 29};
    }

    static {
        A04();
        A02 = Pattern.compile(A02(Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE, 28, 108));
        A01 = Pattern.compile(A02(88, 30, 48));
    }

    public static long A00(String r4) {
        if (TextUtils.isEmpty(r4) == false) goto L5;
        return -1;
    L5:
        Matcher r3 = A01.matcher(r4);
        if (r3.matches() == true) goto L8;
        return -1;
    L8:
        return Long.parseLong((String) AbstractC1062Ln.A01(r3.group(1)));
    }

    public static long A01(String r10, String r11) {
        long r3 = -1;
        boolean r7 = TextUtils.isEmpty(r10);
        String r6 = A02(84, 1, 70);
        String r5 = A02(1, 8, Sdk.SDKError.Reason.ASSET_FAILED_INSUFFICIENT_SPACE_VALUE);
        if (r7 == true) goto L7;
        r3 = Long.parseLong(r10);     // Catch: NumberFormatException -> L5
    L5:
        MV.A05(r5, A02(31, 27, 82) + r10 + r6);
    L7:
        if (TextUtils.isEmpty(r11) == true) goto L23;
        Matcher r8 = A02.matcher(r11);
        if (r8.matches() == true) goto L21;
        return r3;
    L21:
        long r4 = (Long.parseLong((String) AbstractC1062Ln.A01(r8.group(2))) - Long.parseLong((String) AbstractC1062Ln.A01(r8.group(1)))) + 1;     // Catch: NumberFormatException -> L17
        if (r3 >= 0) goto L15;
        return r4;
    L15:
        if (r3 == r4) goto L26;
        MV.A07(r5, A02(9, 22, 100) + r10 + A02(85, 3, 54) + r11 + r6);     // Catch: NumberFormatException -> L17
        r3 = Math.max(r3, r4);     // Catch: NumberFormatException -> L17
        return r3;
    L26:
        return r3;
    L17:
        MV.A05(r5, A02(58, 26, 28) + r11 + r6);
        return r3;
    L23:
        return r3;
    }

    public static String A03(long r6, long r8) {
        if (r6 == 0) goto L5;
    L8:
        StringBuilder r3 = new StringBuilder();
        r3.append(A02(146, 6, 5));
        r3.append(r6);
        r3.append(A02(0, 1, 19));
        if (r8 == (-1)) goto L12;
        r3.append((r6 + r8) - 1);
    L12:
        return r3.toString();
    L5:
        if (r8 != (-1)) goto L8;
        return null;
    }
}
