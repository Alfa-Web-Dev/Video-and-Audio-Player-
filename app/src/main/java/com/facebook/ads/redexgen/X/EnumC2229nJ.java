package com.facebook.ads.redexgen.X;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.mediarouter.media.MediaRouter;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.nJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final enum EnumC2229nJ extends Enum<EnumC2229nJ> {
    public static byte[] A01;
    public static String[] A02;
    public static final /* synthetic */ EnumC2229nJ[] A03 = null;
    public static final EnumC2229nJ A04 = null;
    public static final EnumC2229nJ A05 = null;
    public static final EnumC2229nJ A06 = null;
    public static final EnumC2229nJ A07 = null;
    public static final EnumC2229nJ A08 = null;
    public static final EnumC2229nJ A09 = null;
    public static final EnumC2229nJ A0A = null;
    public static final EnumC2229nJ A0B = null;
    public static final EnumC2229nJ A0C = null;
    public static final EnumC2229nJ A0D = null;
    public static final EnumC2229nJ A0E = null;
    public static final EnumC2229nJ A0F = null;
    public static final EnumC2229nJ A0G = null;
    public static final EnumC2229nJ A0H = null;
    public static final EnumC2229nJ A0I = null;
    public static final EnumC2229nJ A0J = null;
    public static final EnumC2229nJ A0K = null;
    public static final EnumC2229nJ A0L = null;
    public static final EnumC2229nJ A0M = null;
    public static final EnumC2229nJ A0N = null;
    public static final EnumC2229nJ A0O = null;
    public static final EnumC2229nJ A0P = null;
    public static final EnumC2229nJ A0Q = null;
    public static final EnumC2229nJ A0R = null;
    public static final EnumC2229nJ A0S = null;
    public static final EnumC2229nJ A0T = null;
    public static final EnumC2229nJ A0U = null;
    public static final EnumC2229nJ A0V = null;
    public static final EnumC2229nJ A0W = null;
    public static final EnumC2229nJ A0X = null;
    public static final EnumC2229nJ A0Y = null;
    public String A00;

    public static String A01(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A01, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 28);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        A01 = new byte[]{36, 33, 58, 55, 32, 53, 42, 55, 49, 44, 43, 34, 108, 105, 114, 126, 104, 97, 104, 110, 121, 100, 98, 99, 43, 59, 38, 62, 58, 44, 59, 54, 58, 44, 58, 58, 32, 38, 39, 53, 58, 63, 53, 61, 41, 49, 35, 55, 36, 50, 26, 21, 22, 10, 28, 8, 7, 4, 24, 14, 20, 9, 25, 4, 28, 24, 14, 20, 29, 2, 14, 28, 100, 101, 98, 117, 103, 41, 52, 35, 44, 32, 36, 46, 50, 62, 41, 38, 50, 33, 44, 52, 40, 63, 50, 40, 59, 40, 35, 57, 21, 6, 29, 29, 22, 31, 12, 31, 28, 20, 20, 26, 29, 20, 41, 45, 48, 50, 37, 51, 51, 41, 47, 46, 73, 78, 86, 65, 76, 73, 68, 65, 84, 73, 79, 78, 107, 98, 116, 116, 120, 116, 115, 117, 110, 100, 115, 120, 116, 98, 100, 104, 105, 99, 120, 100, 111, 102, 105, 105, 98, 107, 120, 110, 106, 119, 117, 98, 116, 116, 110, 104, 105, 98, 109, 120, 101, 122, 105, 115, 122, 101, 105, 123, 49, 62, 41, 54, 56, 62, 43, 54, 48, 49, 5, 9, 31, 6, 31, 25, 118, 127, 127, 102, 109, 120, 107, 126, 124, 109, 102, 122, 117, 112, 122, 114, 29, 2, 23, 28, 13, 30, 27, 28, 25, 12, 16, 29, 5, 29, 30, 16, 25, 3, 26, 9, 18, 18, 25, 16, 65, 93, 80, 72, 80, 83, 93, 84, 78, 92, 84, 69, 67, 88, 82, 66, 8, 10, 29, 14, 17, 29, 15, 7, 17, 21, 8, 10, 29, 11, 11, 17, 23, 22, 40, 62, 56, 52, 53, 63, 36, 56, 51, 58, 53, 53, 62, 55, 36, 50, 54, 43, 41, 62, 40, 40, 50, 52, 53, 52, 34, 36, 40, 41, 35, 56, 36, 47, 38, 41, 41, 34, 43, 56, 49, 46, 35, 34, 40, 95, 68, 67, 91, 83, 77, 72, 83, 79, 77, 64, 64, 73, 72, 109, 106, 113, 108, 123, 100, 96, 126, 103, 114, 104, 99, 120, 104, 116, 123, 126, 116, 124, 20, 5, 19, 20, 120, 123, 99, 115, 127, 120, 105, 124, 45, 46, 54, 38, 42, 45, 60, 41, 38, 58, 56, 55, 58, 60, 53, 119, 113, 103, 112, 125, 112, 103, 118, 119, 112, 108, 11, 20, 25, 24, 18, 33, 55, 34, 53, 62, 41, 55, 56, 50, 41, 46, 41, 59, 63, 56, 63, 59, 63, 44, 51, 50, 19, 22, 45, 1, 23, 30, 23, 17, 6, 27, 29, 28, 11, 27, 6, 30, 26, 12, 54, 31, 0, 12, 30, 54, 10, 5, 6, 26, 12, 13, 8, 24, 5, 29, 25, 15, 24, 53, 25, 15, 25, 25, 3, 5, 4, 121, 118, 115, 121, 113, 69, 125, 111, 123, 104, 126, 103, 104, 107, 119, 97, 78, 79, 72, 95, 77, 110, 115, 100, 107, 103, 99, 105, 85, 121, 110, 97, 85, 102, 107, 115, 111, 120, 85, 111, 124, 111, 100, 126, 123, 127, 98, 96, 119, 97, 97, 123, 125, 124, 76, 75, 83, 68, 73, 76, 65, 68, 81, 76, 74, 75, 73, 64, 86, 86, 122, 86, 81, 87, 76, 70, 81, 122, 86, 64, 70, 74, 75, 65, 122, 70, 77, 68, 75, 75, 64, 73, 122, 76, 72, 85, 87, 64, 86, 86, 76, 74, 75, 83, 92, 73, 84, 75, 88, 98, 75, 84, 88, 74, 19, 28, 11, 20, 26, 28, 9, 20, 18, 19, 72, 68, 82, 75, 82, 84, 53, 60, 60, 5, 46, 59, 40, 61, 63, 46, 5, 57, 54, 51, 57, 49, 19, 12, 25, 18, 35, 16, 21, 18, 23, 99, 127, 114, 106, 114, 113, 127, 118, 76, 117, 102, 125, 125, 118, 127, 29, 1, 12, 20, 12, 15, 1, 8, 50, 0, 8, 25, 31, 4, 14, 30, 7, 5, 18, 1, 30, 18, 0, 40, 30, 26, 7, 5, 18, 4, 4, 30, 24, 25, 31, 9, 15, 3, 2, 8, 51, 15, 4, 13, 2, 2, 9, 0, 51, 5, 1, 28, 30, 9, 31, 31, 5, 3, 2, 2, 20, 18, 30, 31, 21, 46, 18, 25, 16, 31, 31, 20, 29, 46, 7, 24, 21, 20, 30, 38, 61, 58, 34, 10, 52, 49, 10, 54, 52, 57, 57, 48, 49, 61, 58, 33, 60, 43, 107, 111, 113, 104, 125, 71, 123, 116, 113, 123, 115, 72, 89, 79, 72, 39, 36, 60, 12, 32, 39, 54, 35, 12, 48, 50, 61, 48, 54, 63, 24, 27, 3, 51, 31, 24, 9, 28, 51, 8, 5, 13, 0, 3, 11, 89, 95, 73, 94, 115, 94, 73, 88, 89, 94, 66, 112, 125, 90, 99, 112, 107, 107, 96, 105, 116, 107, 102, 103, 109, 110, 120, 109, 122, 113, 70, 120, 119, 125, 70, 97, 70, 116, 112, 119, 112, 116, 112, 99, 124, 125, 65, 102, 86, 76, 77};
    }

    static {
        A02 = new String[]{"pTWsWF2qz8Xr2QvNaoeX4WQy7B5K1AFD", "7iAt0ZQxlGPQ5tCLEuhHxDXKOxsROBn5", "RGBijebKMO9pnGzWLafy", "8GKiNnUVprvv3BQA7RRGlTYk7sqsrZd2", "dbszNjxVwRAY2WZF", "mcSvbra1TWloRdhWTFL80td7BovB7Z6D", "FcsNCE2HBJuao8xA2rTiJTUxq38jGWif", "poMRnmB7rAFaE3bMUxI6O2dxmVQ0Moe"};
        A02();
        A0T = new EnumC2229nJ(A01(352, 4, 92), 0, A01(740, 4, 32));
        A06 = new EnumC2229nJ(A01(24, 15, Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE), 1, A01(446, 15, Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE));
        A08 = new EnumC2229nJ(A01(50, 5, 69), 2, A01(472, 5, 24));
        A0Q = new EnumC2229nJ(A01(Sdk.SDKError.Reason.SILENT_MODE_MONITOR_ERROR_VALUE, 14, 16), 3, A01(710, 14, 73));
        A0D = new EnumC2229nJ(A01(Sdk.SDKError.Reason.ASSET_WRITE_ERROR_VALUE, 10, Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE), 4, A01(505, 10, 14));
        A0O = new EnumC2229nJ(A01(274, 25, 103), 5, A01(665, 25, Sdk.SDKError.Reason.ASSET_REQUEST_ERROR_VALUE));
        A0P = new EnumC2229nJ(A01(299, 20, Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE), 6, A01(690, 20, 109));
        A0F = new EnumC2229nJ(A01(136, 37, 59), 7, A01(527, 37, 57));
        A0E = new EnumC2229nJ(A01(Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE, 12, 28), 8, A01(MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_PROVIDER_CHANGED, 12, 57));
        A0R = new EnumC2229nJ(A01(333, 5, 34), 9, A01(724, 5, 82));
        A0J = new EnumC2229nJ(A01(200, 16, 37), 10, A01(591, 16, 70));
        A0K = new EnumC2229nJ(A01(Sdk.SDKError.Reason.AD_RESPONSE_INVALID_TEMPLATE_TYPE_VALUE, 9, 78), 11, A01(TypedValues.MotionType.TYPE_PATHMOTION_ARC, 9, 96));
        A0G = new EnumC2229nJ(A01(TTAdConstant.IMAGE_MODE_VERTICAL_IMG_173, 11, 48), 12, A01(564, 11, 33));
        A0X = new EnumC2229nJ(A01(390, 5, 65), 13, A01(794, 5, 30));
        A0W = new EnumC2229nJ(A01(379, 11, 62), 14, A01(774, 11, 48));
        A04 = new EnumC2229nJ(A01(0, 12, Sdk.SDKError.Reason.TPAT_ERROR_VALUE), 15, A01(820, 5, 37));
        A0N = new EnumC2229nJ(A01(256, 18, 68), 16, A01(647, 18, 107));
        A05 = new EnumC2229nJ(A01(12, 12, 49), 17, A01(416, 12, 110));
        A07 = new EnumC2229nJ(A01(39, 11, 106), 18, A01(461, 11, 6));
        A0U = new EnumC2229nJ(A01(356, 8, 48), 19, A01(759, 15, Sdk.SDKError.Reason.ASSET_REQUEST_ERROR_VALUE));
        A0V = new EnumC2229nJ(A01(364, 15, 101), 20, A01(744, 15, 79));
        A0S = new EnumC2229nJ(A01(338, 14, 43), 21, A01(729, 11, 4));
        A09 = new EnumC2229nJ(A01(55, 17, 87), 22, A01(428, 18, Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE));
        A0Y = new EnumC2229nJ(A01(395, 21, 106), 23, A01(799, 21, 5));
        A0C = new EnumC2229nJ(A01(100, 14, 79), 24, A01(785, 9, 25));
        A0M = new EnumC2229nJ(A01(240, 16, 13), 25, A01(631, 16, Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE));
        A0L = new EnumC2229nJ(A01(225, 15, 64), 26, A01(616, 15, 15));
        A0B = new EnumC2229nJ(A01(77, 23, Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE), 27, A01(482, 23, 22));
        A0I = new EnumC2229nJ(A01(194, 6, 86), 28, A01(585, 6, 59));
        A0A = new EnumC2229nJ(A01(72, 5, 60), 29, A01(477, 5, 54));
        A0H = new EnumC2229nJ(A01(184, 10, 99), 30, A01(575, 10, 97));
        A03 = A03();
    }

    public EnumC2229nJ(String r3, int r4, String r5) {
        super(r3, r4);
        this.A00 = r5;
    }

    public static EnumC2229nJ A00(String r5) {
        EnumC2229nJ[] r4 = values();
        int r3 = r4.length;
        int r6 = 0;
    L3:
        if (r6 >= r3) goto L8;
        EnumC2229nJ r7 = r4[r6];
        if (r7.A00.equalsIgnoreCase(r5) == true) goto L6;
        r6 = r6 + 1;
        goto L3
    L6:
        return r7;
    L8:
        String[] r8 = A02;
        String r9 = r8[3];
        String r10 = r8[6];
        if (r9.charAt(21) != r10.charAt(21)) goto L11;
        A02[7] = "xhmlKR2vVr43obLaG";
        return null;
    L11:
        throw new RuntimeException();
    }

    public static /* synthetic */ EnumC2229nJ[] A03() {
        return new EnumC2229nJ[]{A0T, A06, A08, A0Q, A0D, A0O, A0P, A0F, A0E, A0R, A0J, A0K, A0G, A0X, A0W, A04, A0N, A05, A07, A0U, A0V, A0S, A09, A0Y, A0C, A0M, A0L, A0B, A0I, A0A, A0H};
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.A00;
    }

    public static EnumC2229nJ valueOf(String r3) {
        return (EnumC2229nJ) Enum.valueOf(EnumC2229nJ.class, r3);
    }

    public static EnumC2229nJ[] values() {
        return (EnumC2229nJ[]) A03.clone();
    }
}
