package com.facebook.ads.redexgen.X;

import androidx.media3.extractor.ts.TsExtractor;
import androidx.media3.muxer.WebmConstants;
import com.inmobi.media.core.config.models.AdConfig;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.l2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2091l2 {
    public static int A00;
    public static int A01;
    public static int A02;
    public static int A03;
    public static int A04;
    public static int A05;
    public static int A06;
    public static int A07;
    public static byte[] A08;
    public static final String A09 = null;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A08, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 62);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A08 = new byte[]{-120, -90, -88, -83, -86, 101, -87, -82, -72, -80, 101, -85, -90, -82, -79, -70, -73, -86, 115, -63, -33, -31, -26, -29, -98, -30, -25, -15, -23, -98, -15, -13, -31, -31, -29, -15, -15, -84, -63, -33, -31, -26, -29, -98, -30, -19, -11, -20, -22, -19, -33, -30, -98, -28, -33, -25, -22, -13, -16, -29, -84, -127, -97, -95, -90, -93, 94, -90, -89, -78, 108, -72, -42, -40, -35, -38, -107, -30, -34, -24, -24, -93, -83, -80, -85, -81, -66, -79, -83, -64, -75, -62, -79, -85, -65, -75, -58, -79, -85, -82, -59, -64, -79, -65, -55, -52, -57, -53, -38, -51, -55, -36, -47, -34, -51, -57, -36, -31, -40, -51, -95, -92, -97, -90, -81, -78, -83, -95, -76, -97, -76, -71, -80, -91, 21, 24, 19, 38, 25, 37, 41, 25, 39, 40, 19, 29, 24, -79, -60, -60, -75, -67, -64, -60, -78, -80, -78, -73, -76, 24, 22, 24, 29, 26, 20, 24, 36, 35, 41, 26, 45, 41, -50, -55, -47, -44, -35, -38, -51, -57, -38, -51, -55, -37, -41, -42, 22, 26, 14, 20, 18, 11, 14, 0, 3, -2, 19, 8, 12, 4, 5, 2, -4};
    }

    static {
        A01();
        A09 = C2091l2.class.getSimpleName();
        A05 = AbstractC2128lf.A0o;
        A06 = AbstractC2128lf.A0s;
        A02 = AbstractC2128lf.A0l;
        A01 = AbstractC2128lf.A0k;
        A03 = AbstractC2128lf.A0m;
        A00 = AbstractC2128lf.A0i;
        A04 = AbstractC2128lf.A0n;
        A07 = AbstractC2128lf.A0t;
    }

    public C2091l2() {
    }

    public static void A02(C2097lA r6, C2081ks r7, int r8, String r9, long r10) {
        if (A06(r6) == true) goto L12;
        return;
    L12:
        JSONObject r5 = new JSONObject();     // Catch: Throwable -> L9
        r5.put(A00(AdConfig.DEFAULT_PING_V2_INTERVAL_NORMAL, 14, 2), r7.A01);     // Catch: Throwable -> L9
        r5.put(A00(134, 13, Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE), r7.A02);     // Catch: Throwable -> L9
        if (r10 <= 0) goto L8;
        long r3 = System.currentTimeMillis() - r10;     // Catch: Throwable -> L9
        r5.put(A00(191, 9, 97), C2418qS.A07(r3));     // Catch: Throwable -> L9
    L8:
        C2129lg r4 = new C2129lg(r9);     // Catch: Throwable -> L9
        r4.A07(r5);     // Catch: Throwable -> L9
        r4.A05(1);     // Catch: Throwable -> L9
        r6.A08().AC0(A00(WebmConstants.MkvEbmlElement.FLAG_INTERLACED, 5, 17), r8, r4);     // Catch: Throwable -> L9
        return;
    L9:
        deLogException = move-exception;
        r6.A08().A4j(deLogException);
    }

    public static void A03(C2097lA r12, C2086kx r13, String r14, int r15, String r16, Long r17, Long r18) {
        if (A06(r12) == true) goto L5;
        return;
    L5:
        A05(r12, r13.A06, r13.A07, r13.A08, A00(WebmConstants.MkvEbmlElement.PIXEL_HEIGHT, 5, 111), r14, r15, r16, r17, r18, null);
    }

    public static void A04(C2097lA r6, C2090l1 r7, boolean r8) {
        if (A06(r6) == true) goto L18;
        return;
    L18:
        JSONObject r3 = new JSONObject();     // Catch: Throwable -> L15
        r3.put(A00(AdConfig.DEFAULT_PING_V2_INTERVAL_NORMAL, 14, 2), r7.A01);     // Catch: Throwable -> L15
        r3.put(A00(134, 13, Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE), r7.A03);     // Catch: Throwable -> L15
        r3.put(A00(104, 16, 42), r7.A02);     // Catch: Throwable -> L15
        r3.put(A00(WebmConstants.MkvEbmlElement.CHANNELS, 13, Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE), r7.A00);     // Catch: Throwable -> L15
        if (C2205mv.A2U(r6) == false) goto L8;
        r3.put(A00(200, 3, 82), r7.A04);     // Catch: Throwable -> L15
    L8:
        if (r8 == false) goto L10;
        String r4 = A00(61, 10, 0);     // Catch: Throwable -> L15
    L11:
        if (r8 == false) goto L13;
        int r5 = A05;     // Catch: Throwable -> L15
    L14:
        C2129lg r9 = new C2129lg(r4);     // Catch: Throwable -> L15
        r9.A07(r3);     // Catch: Throwable -> L15
        r9.A05(1);     // Catch: Throwable -> L15
        r6.A08().AC0(A00(WebmConstants.MkvEbmlElement.FLAG_INTERLACED, 5, 17), r5, r9);     // Catch: Throwable -> L15
        return;
    L13:
        r5 = A06;     // Catch: Throwable -> L15
        goto L14
    L10:
        r4 = A00(71, 11, 55);     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        r6.A08().A4j(th);
    }

    public static void A05(C2097lA r5, String r6, String r7, String r8, String r9, String r10, int r11, String r12, Long r13, Long r14, Integer r15) {
        JSONObject r3 = new JSONObject();     // Catch: Throwable -> L21
        r3.put(A00(AdConfig.DEFAULT_PING_V2_INTERVAL_NORMAL, 14, 2), r6);     // Catch: Throwable -> L21
        r3.put(A00(134, 13, Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE), r7);     // Catch: Throwable -> L21
        r3.put(A00(104, 16, 42), r9);     // Catch: Throwable -> L21
        if (r12 == null) goto L5;
        r3.put(A00(TsExtractor.TS_STREAM_TYPE_AC4, 14, 42), r12);     // Catch: Throwable -> L21
    L5:
        if (r13 == null) goto L7;
        r3.put(A00(82, 22, 14), String.valueOf(r13));     // Catch: Throwable -> L21
    L7:
        if (r14 == null) goto L9;
        r3.put(A00(191, 9, 97), String.valueOf(r14));     // Catch: Throwable -> L21
    L9:
        if (r15 == null) goto L11;
        r3.put(A00(147, 7, 18), String.valueOf(r15));     // Catch: Throwable -> L21
    L11:
        r3.put(A00(WebmConstants.MkvEbmlElement.CHANNELS, 13, Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE), r10);     // Catch: Throwable -> L21
        if (C2205mv.A2U(r5) == false) goto L14;
        r3.put(A00(200, 3, 82), r8);     // Catch: Throwable -> L21
    L14:
        String r4 = A00(19, 19, 64);     // Catch: Throwable -> L21
        if (r11 != A03) goto L19;
        r4 = A00(38, 23, 64);     // Catch: Throwable -> L21
    L17:
        C2129lg r16 = new C2129lg(r4);     // Catch: Throwable -> L21
        r16.A07(r3);     // Catch: Throwable -> L21
        r16.A05(1);     // Catch: Throwable -> L21
        r5.A08().AC0(A00(WebmConstants.MkvEbmlElement.FLAG_INTERLACED, 5, 17), r11, r16);     // Catch: Throwable -> L21
        return;
    L19:
        if (r11 != A01) goto L17;
        r4 = A00(0, 19, 7);     // Catch: Throwable -> L21
    L21:
        th = move-exception;
        r5.A08().A4j(th);
    }

    public static boolean A06(C2097lA r7) {
        if (r7.A05().AB6() == false) goto L8;
        int r3 = 1;
    L6:
        if (r3 != 0) goto L10;
        return false;
    L10:
        if (r3 > 0) goto L12;
        return true;
    L12:
        if (r7.A09().A00() > (1.0d / ((double) r3))) goto L16;
        return true;
    L16:
        return false;
    L8:
        r3 = AbstractC2207mx.A06(r7);
        goto L6
    }
}
