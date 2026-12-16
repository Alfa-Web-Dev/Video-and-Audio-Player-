package com.facebook.ads.redexgen.X;

import androidx.mediarouter.media.MediaRouter;
import com.vungle.ads.internal.protos.Sdk;
import hb.xvideoplayer.MxVideoPlayer;
import java.util.Arrays;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.fa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC1759fa {
    public static byte[] A00;
    public static String[] A01;

    public static String A02(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A00, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        if (A01[3].charAt(30) != 'w') goto L6;
        A01[0] = "2ucutjIi0db0Y5lwkQhEiYj5DZ";
        if (r7 >= r8) goto L13;
        r3[r7] = (byte) ((r3[r7] - r6) - 90);
        if (A01[5].length() == 26) goto L6;
        String[] r9 = A01;
        r9[7] = "yFgBEeCsPvrqNYYpqLUckp";
        r9[2] = "OqUlVlD6dU1uZ6pPsuYDm2OxFFgTM2s";
        r7 = r7 + 1;
        goto L3
    L13:
        return new String(r3);
    L6:
        throw new RuntimeException();
    }

    public static void A0J() {
        A00 = new byte[]{11, 52, 55, 59, 45, -24, 9, 44, 2, 46, 45, 51, 40, 45, 52, 36, -33, 22, 32, 51, 34, 39, 40, 45, 38, -2, 42, 41, 47, 36, 41, 48, 32, -37, 36, 41, -37, 22, 46, 32, 30, 46, 24, -37, 47, 42, -37, 22, 28, 43, 43, 24, -98, -54, -55, -49, -60, -55, -48, -64, 123, -49, -54, 123, -74, -68, -53, -53, -72, -22, 22, 21, 27, 16, 21, 28, 12, -57, 30, 8, 27, 10, 15, 16, 21, 14, -57, 27, 22, -57, 25, 12, 10, 12, 16, 29, 12, -57, 8, 21, -57, 16, 21, -44, 14, 8, 20, 12, -57, 25, 12, 30, 8, 25, 11, -47, -3, -4, 2, -9, -4, 3, -13, -82, 5, -17, 2, -15, -10, -9, -4, -11, -82, 2, -3, -82, 0, -13, -15, -13, -9, 4, -13, -82, 9, -1, 3, -17, -4, 2, -9, 2, 7, 11, 9, -15, 3, 0, 0, -13, -4, -15, 7, 11, 3, 36, 25, 34, 29, 34, 27, -44, 29, 34, -44, 15, 39, 25, 23, 39, 17, 39, 4, 37, 26, 35, 30, 35, 28, -43, 30, 35, -29, -29, -29, -66, -47, -29, -51, -34, -48, -116, -43, -38, -116, -57, -33, -47, -49, -33, -55, -33, 38, 62, 60, 67, -21, 3, 1, 8, -72, -7, -4, 5, 29, 27, 34, -46, 19, 22, -46, 27, 32, -46, 13, 37, 23, 21, 37, 15, 38, 67, 66, 65, 70, 66, 69, 56, 55, -39, -19, -20, -25, -37, -28, -31, -37, -29, -41, -31, -26, -41, -16, 3, 23, 22, 17, 5, 14, 11, 5, 13, 1, 17, 18, 7, 16, 11, 16, 9, 56, 65, 68, 72, 58, 52, 54, 57, 54, 66, 65, 71, 60, 65, 72, 56, 50, 71, 66, 50, 52, 67, 67, -11, 1, 0, 6, -5, 0, 7, -9, -15, 6, 1, -15, -13, 2, 2, -15, -5, 0, -15, 10, -22, -10, -11, -5, -16, -11, -4, -20, -26, -2, -24, -5, -22, -17, -16, -11, -18, 36, 48, 47, 53, 42, 47, 54, 38, 32, 56, 34, 53, 36, 41, 42, 47, 40, 32, 39, 48, 51, 32, 51, 38, 56, 34, 51, 37, -41, -22, -37, -26, -47, -37, -43, -31, -32, -47, -26, -41, -22, -26, -28, -30, -21, -30, -17, -26, -32, -36, -17, -30, -12, -34, -17, -31, 5, 3, 12, 3, 16, 7, 1, -3, 18, 3, 22, 18, -4, 2, -14, -19, -9, -15, -3, -4, -19, 1, 2, 7, -6, -13, 5, 11, -5, -10, 11, -4, 15, 11, 59, 46, 64, 42, 59, 45, 40, 50, 55, 40, 65, -51, -59, -61, -54, 28, 20, 18, 25, 8, 10, 13, 60, 52, 50, 57, 40, 50, 44, 56, 55, 40, 61, 46, 65, 61, 22, 14, 12, 19, 2, 12, 17, 2, 27, 24, 21, 20, 19, 24, 20, 23, 10, 9};
    }

    static {
        A01 = new String[]{"supQtyS8W3onVuHqEhPkAVSqBybkIcHU", "ff4vqjx7fpIi29JjE6r", "RJO08Ilt3bxePyobo0aBvpyFdtgNFIs", "R3lU2DY6GPkOKTyjngiZTwzyGAILDPw1", "PTr0crZaDt8NiWq0Xd4", "se", "v6JOSQzBecuGYHkCCuEqCb8OFKq6lcaT", "KM7IQOG2bb6CTRDJ7wtiRs"};
        A0J();
    }

    public static C1755fW A00(JSONObject r3) {
        return new C1754fV().A06(A0A(r3)).A07(A09(r3)).A05(A0B(r3)).A04(A06(r3)).A08();
    }

    public static C1767fi A01(JSONObject r3) {
        int r4 = r3.optInt(A02(408, 14, 52), 0);
        return new C1766fh().A0H(A0E(r3)).A0N(A0I(r3)).A0M(A0G(r3)).A0L(A0F(r3)).A0G(A08(r3)).A0F(A07(r3)).A0C(r4).A0J(A0D(r3)).A0K(A0H(r3)).A0I(A0C(r3)).A0E(A05(r3)).A0D(A04(r3)).A0O();
    }

    public static String A03(JSONObject r4) {
        JSONObject r5 = r4.optJSONObject(A02(396, 12, 68));
        String r3 = A02(240, 9, Sdk.SDKError.Reason.TPAT_ERROR_VALUE);
        if (r5 != null) goto L6;
        return r3;
    L6:
        return r5.optString(A02(475, 9, 75), r3);
    }

    public static String A04(JSONObject r4) {
        JSONObject r5 = r4.optJSONObject(A02(396, 12, 68));
        String r3 = A02(164, 18, 90);
        if (r5 != null) goto L6;
        return r3;
    L6:
        return r5.optString(A02(249, 14, 30), r3);
    }

    public static String A05(JSONObject r4) {
        JSONObject r5 = r4.optJSONObject(A02(396, 12, 68));
        String r3 = A02(182, 13, 91);
        if (r5 != null) goto L6;
        return r3;
    L6:
        return r5.optString(A02(MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_ROUTE_UNSELECTED, 17, 72), r3);
    }

    public static String A06(JSONObject r4) {
        JSONObject r5 = r4.optJSONObject(A02(396, 12, 68));
        String r3 = A02(0, 8, 110);
        if (r5 != null) goto L6;
        return r3;
    L6:
        return r5.optString(A02(280, 8, Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE), r3);
    }

    public static String A07(JSONObject r6) {
        JSONObject r7 = r6.optJSONObject(A02(396, 12, 68));
        String r5 = A02(25, 27, 97);
        if (r7 != null) goto L6;
        return r5;
    L6:
        if (A01[5].length() == 26) goto L9;
        String[] r3 = A01;
        r3[7] = "LwyamWKC3K9hlcoWuZoKo6";
        r3[2] = "VhAoacAWwwoYFOOhGU9ofRazLLTpUa3";
        return r7.optString(A02(303, 20, 56), r5);
    L9:
        throw new RuntimeException();
    }

    public static String A08(JSONObject r4) {
        JSONObject r5 = r4.optJSONObject(A02(396, 12, 68));
        String r3 = A02(52, 17, 1);
        if (r5 != null) goto L6;
        return r3;
    L6:
        return r5.optString(A02(288, 15, Sdk.SDKError.Reason.TPAT_ERROR_VALUE), r3);
    }

    public static String A09(JSONObject r4) {
        JSONObject r5 = r4.optJSONObject(A02(396, 12, 68));
        String r3 = A02(Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE, 49, 52);
        if (r5 != null) goto L6;
        return r3;
    L6:
        return r5.optString(A02(340, 28, 103), r3);
    }

    public static String A0A(JSONObject r4) {
        JSONObject r5 = r4.optJSONObject(A02(396, 12, 68));
        String r3 = A02(69, 46, 77);
        if (r5 != null) goto L6;
        return r3;
    L6:
        return r5.optString(A02(382, 14, 35), r3);
    }

    public static String A0B(JSONObject r4) {
        JSONObject r5 = r4.optJSONObject(A02(396, 12, 68));
        String r3 = A02(8, 17, 101);
        if (r5 != null) goto L6;
        return r3;
    L6:
        return r5.optString(A02(Sdk.SDKError.Reason.EMBEDDED_BROWSER_INVALID_INDEX_VALUE, 17, 45), r3);
    }

    public static String A0C(JSONObject r5) {
        JSONObject r6 = r5.optJSONObject(A02(396, 12, 68));
        String r4 = A02(0, 0, 110);
        if (r6 != null) goto L5;
        return r4;
    L5:
        String r3 = A02(368, 14, 24);
        String[] r7 = A01;
        String r8 = r7[4];
        String r9 = r7[1];
        if (r8.length() != r9.length()) goto L8;
        String[] r10 = A01;
        r10[7] = "ZcN8W4dTh5W3JMM81ylewi";
        r10[2] = "QXkRE4A6KP0sP3p7YPT89OlWlJIBwyt";
        return r6.optString(r3, r4);
    L8:
        throw new RuntimeException();
    }

    public static String A0D(JSONObject r5) {
        JSONObject r6 = r5.optJSONObject(A02(396, 12, 68));
        String r4 = A02(0, 0, 110);
        if (r6 != null) goto L5;
        return r4;
    L5:
        String[] r3 = A01;
        String r7 = r3[7];
        String r8 = r3[2];
        if (r7.length() == r8.length()) goto L9;
        A01[3] = "5WHlUY8VBymbK0RSd2YTVbVIn0KKBkwQ";
        return r6.optString(A02(422, 8, 61), r4);
    L9:
        throw new RuntimeException();
    }

    public static String A0E(JSONObject r4) {
        JSONObject r5 = r4.optJSONObject(A02(396, 12, 68));
        String r3 = A02(195, 17, 18);
        if (r5 != null) goto L6;
        return r3;
    L6:
        return r5.optString(A02(MxVideoPlayer.WINDOW_TINY_WIDTH, 11, 111), r3);
    }

    public static String A0F(JSONObject r4) {
        JSONObject r5 = r4.optJSONObject(A02(396, 12, 68));
        String r3 = A02(Sdk.SDKError.Reason.STALE_CACHED_RESPONSE_VALUE, 17, 88);
        if (r5 != null) goto L6;
        return r3;
    L6:
        return r5.optString(A02(466, 9, 73), r3);
    }

    public static String A0G(JSONObject r4) {
        JSONObject r5 = r4.optJSONObject(A02(396, 12, 68));
        String r3 = A02(Sdk.SDKError.Reason.AD_RESPONSE_INVALID_TEMPLATE_TYPE_VALUE, 7, 62);
        if (r5 != null) goto L6;
        return r3;
    L6:
        return r5.optString(A02(445, 7, 79), r3);
    }

    public static String A0H(JSONObject r4) {
        JSONObject r5 = r4.optJSONObject(A02(396, 12, 68));
        String r3 = A02(0, 0, 110);
        if (r5 != null) goto L6;
        return r3;
    L6:
        return r5.optString(A02(452, 14, 111), r3);
    }

    public static String A0I(JSONObject r5) {
        JSONObject r6 = r5.optJSONObject(A02(396, 12, 68));
        String r4 = A02(Sdk.SDKError.Reason.PLACEMENT_SLEEP_VALUE, 4, Sdk.SDKError.Reason.TPAT_ERROR_VALUE);
        if (r6 != null) goto L6;
        return r4;
    L6:
        if (A01[5].length() == 26) goto L9;
        A01[6] = "TCZjzw6sPrB30puBIiA7RO8MkqmMxMbX";
        return r6.optString(A02(441, 4, 0), r4);
    L9:
        throw new RuntimeException();
    }
}
