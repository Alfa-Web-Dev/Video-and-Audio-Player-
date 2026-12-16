package com.facebook.ads.redexgen.X;

import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import java.util.Locale;
import org.chromium.net.NetError;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.q7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC2397q7 {
    public static byte[] A00;
    public static String[] A01;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) + NetError.ERR_SSL_BAD_RECORD_MAC_ALERT);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        A00 = new byte[]{9, 18, 22, 74, -29, -27, -27, 61, -5, -18};
    }

    static {
        A01 = new String[]{"ALJ1zZNxKg2cm5XBVz8Qvan3LdINNR", "FrhJoP4b8S8XNnYs", "E80rxgNI", "IclNy8kieg3vtyicoO1BFqMxHvI1x8Xz", "VOW9zI4C5aAHlLrFYMkK7GkI5vE3pxLD", "HFbodM1TM", "8DinB8eMfdaXiJmxwNrU", "5q4sG9SLRv9vF1YhmTWFZWswNdogaztK"};
        A02();
    }

    public static String A01(long r10) {
        String r4 = A00(0, 0, 86);
        if (r10 >= 1000) goto L9;
        String r3 = r10 + r4;
    L5:
        String r5 = A00(4, 3, 55);
        if (r3.contains(r5) == true) goto L8;
        return r3;
    L8:
        return r3.replace(r5, r4);
    L9:
        String r7 = A00(0, 4, 102);
        if (r10 >= 1000000) goto L12;
        StringBuilder r6 = new StringBuilder();
        String formattedNumber = String.format(Locale.US, r7, new Object[]{Double.valueOf(r10 / 1000.0d)});
        StringBuilder r8 = r6.append(formattedNumber);
        String formattedNumber2 = A00(8, 1, 50);
        r3 = r8.append(formattedNumber2).toString();
        goto L5
    L12:
        String formattedNumber3 = A01[1];
        if (formattedNumber3.length() != 16) goto L15;
        A01[1] = "6iqYU8dOs8cCB24l";
        if (r10 >= 1000000000) goto L19;
        StringBuilder r9 = new StringBuilder();
        String formattedNumber4 = String.format(Locale.US, r7, new Object[]{Double.valueOf(r10 / 1000000.0d)});
        StringBuilder r11 = r9.append(formattedNumber4);
        String formattedNumber5 = A00(9, 1, 35);
        r3 = r11.append(formattedNumber5).toString();
        goto L5
    L19:
        StringBuilder r12 = new StringBuilder();
        String formattedNumber6 = String.format(Locale.US, r7, new Object[]{Double.valueOf(r10 / 1.0E9d)});
        StringBuilder r13 = r12.append(formattedNumber6);
        String formattedNumber7 = A00(7, 1, Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE);
        r3 = r13.append(formattedNumber7).toString();
        goto L5
    L15:
        throw new RuntimeException();
    }
}
