package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import com.inmobi.media.core.config.models.AdConfig;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.oP, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC2295oP {
    public static byte[] A00;
    public static String[] A01;
    public static final AtomicReference<String> A02 = null;
    public static final AtomicReference<String> A03 = null;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 88);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A09() {
        A00 = new byte[]{118, 98, 123, 116, 126, 116, 120, 126, 116, 121, 125, 116, 116, 122, 116, 125, 124, 98, 47, 56, 42, 62, 72, 6, 3, 9, 16, 56, 11, 8, 0, 0, 14, 9, 0, 72, 12, 66, 71, 77, 84, 124, 80, 90, 77, 64, 17, 111, 46, 37, 52, 55, 47, 50, 43, 31, 33, 36, 51, 31, 35, 47, 45, 45, 47, 46, 88, 68, 68, 64, 67, 10, 31, 31, 87, 66, 81, 64, 88, 21, 67, 30, 86, 81, 83, 85, 82, 95, 95, 91, 30, 83, 95, 93, 4, 24, 24, 28, 31, 86, 67, 67, 27, 27, 27, 73, 31, 66, 10, 13, 15, 9, 14, 3, 3, 7, 66, 15, 3, 1, 83, 83, 83};
    }

    static {
        A01 = new String[]{"DRlsPwjpEwtNoZv5ySnxf", "lqEqsXUgP0JMZJfgrKxewN2wIWHzYKcc", "dBjDOWAGvP7mSKAaP52zl", "ype", "mP5mKraLiX8XnVkHST8LkS5AYOMnukgh", "WxiRHArz5NNbCsZRJT7jzOWIY3Iz", "jBZrwNF22PwjCa8Ii6ulb8rFZ5hC5AS6", "qRbUwr6kgq5VO8gbp3xyKAMHfEJZ"};
        A09();
        A02 = new AtomicReference();
        A03 = new AtomicReference();
    }

    public static String A01(C2097lA r3) {
        return A05(r3) + A00(47, 19, 24);
    }

    public static String A02(C2097lA r3) {
        String loggingEndpointPrefix = C2205mv.A0V(r3);
        StringBuilder r4 = new StringBuilder().append(A07(r3, loggingEndpointPrefix));
        String loggingEndpointPrefix2 = A00(22, 14, 63);
        return r4.append(loggingEndpointPrefix2).toString();
    }

    public static String A03(C2097lA r3) {
        return A05(r3) + A00(1, 21, 21);
    }

    public static String A04(C2097lA r3) {
        String syncEndpointPrefix = C2205mv.A0W(r3);
        StringBuilder r4 = new StringBuilder().append(A07(r3, syncEndpointPrefix));
        String syncEndpointPrefix2 = A00(36, 11, Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE);
        return r4.append(syncEndpointPrefix2).toString();
    }

    public static String A05(C2097lA r3) {
        String r4 = A02.get();
        if (TextUtils.isEmpty(r4) == true) goto L5;
        return r4;
    L5:
        String urlOverride = A00(66, 28, 104);
        return A06(r3, urlOverride);
    }

    public static String A06(C2097lA r6, String r7) {
        String r5 = r6.A05().AA3();
        Locale r4 = Locale.US;
        if (TextUtils.isEmpty(r5) == false) goto L9;
        String r8 = A00(0, 0, 29);
    L5:
        Object[] r9 = new Object[1];
        if (A01[4].charAt(27) == 'a') goto L11;
        A01[1] = "Rtsd39h1DjNUt9rd7OM3RjcgvmtBKqBR";
        r9[0] = r8;
        String prefix = String.format(r4, r7, r9);
        return prefix;
    L11:
        throw new RuntimeException();
    L9:
        StringBuilder r3 = new StringBuilder();
        String prefix2 = A00(0, 1, 0);
        r8 = r3.append(prefix2).append(r5).toString();
        goto L5
    }

    public static String A07(C2097lA r3, String r4) {
        String r5 = A03.get();
        if (TextUtils.isEmpty(r5) == true) goto L5;
        return r5;
    L5:
        String urlOverride = A00(94, 26, 52);
        return A08(A06(r3, urlOverride), r4);
    }

    public static String A08(String r3, String r4) {
        if (TextUtils.isEmpty(r4) == false) goto L6;
        return r3;
    L6:
        return r3.replace(A00(AdConfig.DEFAULT_PING_V2_INTERVAL_NORMAL, 3, Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE), r4);
    }
}
