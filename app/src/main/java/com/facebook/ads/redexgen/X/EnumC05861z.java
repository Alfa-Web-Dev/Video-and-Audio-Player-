package com.facebook.ads.redexgen.X;

import androidx.media3.muxer.WebmConstants;
import com.facebook.internal.FacebookRequestErrorClassification;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.1z, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final enum EnumC05861z extends Enum<EnumC05861z> {
    public static byte[] A01;
    public static final /* synthetic */ EnumC05861z[] A02 = null;
    public static final EnumC05861z A03 = null;
    public static final EnumC05861z A04 = null;
    public static final EnumC05861z A05 = null;
    public static final EnumC05861z A06 = null;
    public static final EnumC05861z A07 = null;
    public static final EnumC05861z A08 = null;
    public static final EnumC05861z A09 = null;
    public static final EnumC05861z A0A = null;
    public static final EnumC05861z A0B = null;
    public static final EnumC05861z A0C = null;
    public static final EnumC05861z A0D = null;
    public static final EnumC05861z A0E = null;
    public static final EnumC05861z A0F = null;
    public static final EnumC05861z A0G = null;
    public static final EnumC05861z A0H = null;
    public static final EnumC05861z A0I = null;
    public static final EnumC05861z A0J = null;
    public static final EnumC05861z A0K = null;
    public static final EnumC05861z A0L = null;
    public static final EnumC05861z A0M = null;
    public static final EnumC05861z A0N = null;
    public static final EnumC05861z A0O = null;
    public static final EnumC05861z A0P = null;
    public static final EnumC05861z A0Q = null;
    public final String A00;

    public static String A01(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A01, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 92);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        A01 = new byte[]{-21, -12, -9, -5, -19, 7, -22, -6, -9, -1, -5, -19, -6, -45, -36, -33, -29, -43, -17, -25, -47, -28, -45, -40, -17, -47, -34, -44, -17, -46, -30, -33, -25, -29, -43, -82, -81, -84, -65, -79, -26, -21, -11, -29, -28, -18, -25, 1, -28, -29, -27, -19, 1, -28, -9, -10, -10, -15, -16, -40, -31, -44, -43, -33, -40, -14, -43, -44, -42, -34, -14, -43, -24, -25, -25, -30, -31, -13, 0, 0, -3, 0, 22, 37, 28, 28, 35, 19, 34, 21, 21, 30, -43, -28, -35, -35, -44, -37, -62, -69, -56, -66, -58, -65, -39, -67, -50, -69, 20, 13, 26, 16, 24, 17, 43, 18, 14, 30, 34, 20, 21, 16, 17, 43, 34, 21, 16, 17, 27, 22, 26, 29, 31, 18, 32, 32, 22, 28, 27, -22, -33, -13, -20, -31, -26, -3, -33, -30, -3, -16, -29, -18, -19, -16, -14, -25, -20, -27, -31, -28, -36, -34, -26, -27, -42, -16, -25, -38, -43, -42, -32, -25, -34, -16, -8, -33, -18, -25, -25, -34, -27, -32, -31, -42, -33, -16, -35, -38, -33, -36, -20, -35, -15, -17, -31, -5, -14, -27, -32, -31, -21, 26, 22, 11, 35, 41, 32, 19, 14, 15, 25, -2, -15, -19, -16, 11, -1, 0, -2, -11, -6, -13, -76, -89, -71, -93, -76, -90, -63, -91, -79, -81, -78, -82, -89, -74, -89, -38, -46, -48, -41, -26, -35, -48, -53, -52, -42, -39, -46, -49, -46, -45, -37, -46, -1, -6, -15, -4, -19, 7, -5, -4, -6, -15, -10, -17, -63, -54, -51, -47, -61, -67, -64, -48, -51, -43, -47, -61, -48, -46, -37, -34, -30, -44, -50, -26, -48, -29, -46, -41, -50, -48, -35, -45, -50, -47, -31, -34, -26, -30, -44, 41, 42, 39, 58, 44, -63, -58, -48, -66, -65, -55, -62, -68, -65, -66, -64, -56, -68, -65, -46, -47, -47, -52, -53, 18, 27, 14, 15, 25, 18, 12, 15, 14, 16, 24, 12, 15, 34, 33, 33, 28, 27, -50, -37, -37, -40, -37, 31, 46, 39, 39, 30, 37, 23, 16, 29, 19, 27, 20, 14, 18, 35, 16, -21, -28, -15, -25, -17, -24, -30, -23, -27, -11, -7, 36, 37, 32, 33, 27, 50, 37, 32, 33, 43, -47, -43, -40, -38, -51, -37, -37, -47, -41, -42, -36, -47, -27, -34, -45, -40, -49, -47, -44, -49, -30, -43, -32, -33, -30, -28, -39, -34, -41, -49, -42, -36, -33, -25, -42, -39, -47, -39, -31, -32, -47, -53, -30, -43, -48, -47, -37, 67, 58, 76, 52, 59, 74, 67, 67, 58, 65, -15, -14, -25, -16, -31, -18, -21, -16, -19, -32, -47, -27, -29, -43, -49, -26, -39, -44, -43, -33, -41, -45, -56, -32, -58, -35, -48, -53, -52, -42, 67, 69, 56, 70, 56, 65, 71, 50, 57, 72, 63, 63, 70, 54, 69, 56, 56, 65, -46, -59, -63, -60, -65, -45, -44, -46, -55, -50, -57, 52, 39, 57, 35, 52, 38, 33, 37, 49, 47, 50, 46, 39, 54, 39, -2, -10, -12, -5, -22, 1, -12, -17, -16, -6, 70, 65, 56, 67, 52, 46, 66, 67, 65, 56, 61, 54};
    }

    static {
        A02();
        String r3 = A01(354, 10, 83);
        A0B = new EnumC05861z(A01(98, 10, 30), 0, r3);
        String r4 = A01(395, 24, 20);
        A0F = new EnumC05861z(A01(139, 19, 66), 1, r4);
        String r5 = A01(266, 13, 2);
        A03 = new EnumC05861z(A01(0, 13, 76), 2, r5);
        String r6 = A01(279, 22, 19);
        A04 = new EnumC05861z(A01(13, 22, 52), 3, r6);
        String r7 = A01(Sdk.SDKError.Reason.EMBEDDED_BROWSER_PRESENTATION_FAILED_VALUE, 18, 81);
        A07 = new EnumC05861z(A01(59, 18, 55), 4, r7);
        String r8 = A01(306, 19, 1);
        A06 = new EnumC05861z(A01(40, 19, 70), 5, r8);
        String r9 = A01(385, 10, 12);
        A0E = new EnumC05861z(A01(129, 10, Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE), 6, r9);
        String r10 = A01(419, 3, 14);
        A0G = new EnumC05861z(A01(158, 3, 57), 7, r10);
        String r11 = A01(301, 5, 105);
        A05 = new EnumC05861z(A01(35, 5, 14), 8, r11);
        String r12 = A01(348, 6, 93);
        A0A = new EnumC05861z(A01(92, 6, 51), 9, r12);
        String r13 = A01(432, 10, Sdk.SDKError.Reason.TPAT_ERROR_VALUE);
        A0I = new EnumC05861z(A01(WebmConstants.MkvEbmlElement.PREV_SIZE, 10, 61), 10, r13);
        String r14 = A01(501, 15, 102);
        A0N = new EnumC05861z(A01(Sdk.SDKError.Reason.INVALID_WATERFALL_PLACEMENT_ID_VALUE, 15, 6), 11, r14);
        String r15 = A01(343, 5, 13);
        A08 = new EnumC05861z(A01(77, 5, 82), 12, r15);
        String r16 = A01(422, 10, 16);
        A0H = new EnumC05861z(A01(WebmConstants.MkvEbmlElement.BLOCK, 10, 53), 13, r16);
        String r17 = A01(375, 10, 96);
        A0D = new EnumC05861z(A01(Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE, 10, Sdk.SDKError.Reason.ASSET_REQUEST_ERROR_VALUE), 14, r17);
        String r18 = A01(516, 10, 47);
        A0O = new EnumC05861z(A01(237, 10, 43), 15, r18);
        String r19 = A01(462, 10, 11);
        A0L = new EnumC05861z(A01(201, 10, 110), 16, r19);
        String r20 = A01(451, 11, 20);
        A0K = new EnumC05861z(A01(FacebookRequestErrorClassification.EC_INVALID_TOKEN, 11, 64), 17, r20);
        String r21 = A01(526, 12, Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE);
        A0Q = new EnumC05861z(A01(254, 12, 76), 18, r21);
        String r22 = A01(490, 11, 4);
        A0M = new EnumC05861z(A01(211, 11, 80), 19, r22);
        String r23 = A01(364, 11, 39);
        A0C = new EnumC05861z(A01(108, 11, Sdk.SDKError.Reason.ASSET_REQUEST_ERROR_VALUE), 20, r23);
        String r24 = A01(472, 18, Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE);
        A09 = new EnumC05861z(A01(82, 10, 116), 21, r24);
        String r25 = A01(442, 9, 38);
        A0J = new EnumC05861z(A01(WebmConstants.MkvEbmlElement.SAMPLING_FREQUENCY, 9, 53), 22, r25);
        String r26 = A01(0, 0, 107);
        A0P = new EnumC05861z(A01(WebmConstants.MkvEbmlElement.CUE_TRACK, 7, 40), 23, r26);
        A02 = A03();
    }

    public EnumC05861z(String r3, int r4, String r5) {
        super(r3, r4);
        this.A00 = r5;
    }

    public static EnumC05861z A00(String r5) {
        EnumC05861z[] r4 = values();
        int r3 = r4.length;
        int r6 = 0;
    L3:
        if (r6 >= r3) goto L9;
        EnumC05861z r7 = r4[r6];
        if (r7.A00.equalsIgnoreCase(r5) == true) goto L6;
        r6 = r6 + 1;
        goto L3
    L6:
        return r7;
    L9:
        return A0P;
    }

    public static /* synthetic */ EnumC05861z[] A03() {
        return new EnumC05861z[]{A0B, A0F, A03, A04, A07, A06, A0E, A0G, A05, A0A, A0I, A0N, A08, A0H, A0D, A0O, A0L, A0K, A0Q, A0M, A0C, A09, A0J, A0P};
    }

    public static EnumC05861z valueOf(String r3) {
        return (EnumC05861z) Enum.valueOf(EnumC05861z.class, r3);
    }

    public static EnumC05861z[] values() {
        return (EnumC05861z[]) A02.clone();
    }
}
