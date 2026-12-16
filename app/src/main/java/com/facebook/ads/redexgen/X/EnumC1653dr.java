package com.facebook.ads.redexgen.X;

import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.dr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final enum EnumC1653dr extends Enum<EnumC1653dr> {
    public static byte[] A01;
    public static final /* synthetic */ EnumC1653dr[] A02 = null;
    public static final EnumC1653dr A03 = null;
    public static final EnumC1653dr A04 = null;
    public static final EnumC1653dr A05 = null;
    public static final EnumC1653dr A06 = null;
    public static final EnumC1653dr A07 = null;
    public static final EnumC1653dr A08 = null;
    public static final EnumC1653dr A09 = null;
    public static final EnumC1653dr A0A = null;
    public static final EnumC1653dr A0B = null;
    public static final EnumC1653dr A0C = null;
    public static final EnumC1653dr A0D = null;
    public static final EnumC1653dr A0E = null;
    public final String A00;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A01, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 50);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A01 = new byte[]{19, 17, 2, 31, 5, 3, 21, 28, 16, 27, 18, 26, 29, 22, 23, 115, 120, 113, 121, 126, 117, 116, 111, 115, 113, 98, 127, 101, 99, 117, 124, 17, 26, 19, 27, 28, 23, 22, 13, 27, 31, 19, 21, 23, 111, 100, 109, 101, 98, 105, 104, 115, 122, 101, 104, 105, 99, 90, 77, 82, 65, 86, 71, 92, 76, 87, 90, 78, 89, 70, 85, 67, 71, 75, 77, 79, 96, 119, 104, 123, 114, 109, 96, 97, 107, 16, 20, 24, 30, 28, 90, 70, 75, 83, 75, 72, 70, 79, 2, 29, 16, 17, 27, 46, 49, 60, 61, 55, 39, 52, 61, 57, 60, 49, 54, 63, 39, 40, 52, 57, 33, 57, 58, 52, 61, 92, 94, 77, 80, 74, 76, 90, 83, 74, 65, 72, 64, 71, 76, 77, 1, 10, 3, 11, 12, 7, 6, 61, 1, 3, 16, 13, 23, 17, 7, 14, 55, 60, 53, 61, 58, 49, 48, 11, 61, 57, 53, 51, 49, 43, 32, 41, 33, 38, 45, 44, 23, 62, 33, 44, 45, 39, 69, 82, 77, 126, 73, 88, 67, 83, 72, 69, 38, 49, 46, 29, 43, 47, 35, 37, 39, 58, 45, 50, 1, 40, 55, 58, 59, 49, 107, 111, 99, 101, 103, 122, 102, 107, 115, 107, 104, 102, 111, 64, 95, 82, 83, 89, 126, 97, 108, 109, 103, 87, 100, 109, 105, 108, 97, 102, 111, 87, 120, 100, 105, 113, 105, 106, 100, 109};
    }

    static {
        A01();
        String r3 = A00(Sdk.SDKError.Reason.STALE_CACHED_RESPONSE_VALUE, 5, 4);
        A0D = new EnumC1653dr(A00(98, 5, 102), 0, r3);
        String r4 = A00(Sdk.SDKError.Reason.AD_NOT_LOADED_VALUE, 5, 48);
        A0B = new EnumC1653dr(A00(85, 5, 107), 1, r4);
        String r5 = A00(Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE, 8, 13);
        A03 = new EnumC1653dr(A00(0, 8, 98), 2, r5);
        String r6 = A00(215, 8, 56);
        A0C = new EnumC1653dr(A00(90, 8, 56), 3, r6);
        String r7 = A00(182, 10, 19);
        A08 = new EnumC1653dr(A00(57, 10, 44), 4, r7);
        String r8 = A00(201, 9, 108);
        A0A = new EnumC1653dr(A00(76, 9, 22), 5, r8);
        String r9 = A00(192, 9, Sdk.SDKError.Reason.ASSET_REQUEST_ERROR_VALUE);
        A09 = new EnumC1653dr(A00(67, 9, 56), 6, r9);
        String r10 = A00(Sdk.SDKError.Reason.OMSDK_JS_WRITE_FAILED_VALUE, 7, 27);
        A04 = new EnumC1653dr(A00(8, 7, 97), 7, r10);
        String r11 = A00(156, 13, 102);
        A06 = new EnumC1653dr(A00(31, 13, 96), 8, r11);
        String r12 = A00(169, 13, 122);
        A07 = new EnumC1653dr(A00(44, 13, 30), 9, r12);
        String r13 = A00(228, 22, 58);
        A0E = new EnumC1653dr(A00(103, 22, 74), 10, r13);
        String r14 = A00(140, 16, 80);
        A05 = new EnumC1653dr(A00(15, 16, 2), 11, r14);
        A02 = A02();
    }

    public EnumC1653dr(String r3, int r4, String r5) {
        super(r3, r4);
        this.A00 = r5;
    }

    public static /* synthetic */ EnumC1653dr[] A02() {
        return new EnumC1653dr[]{A0D, A0B, A03, A0C, A08, A0A, A09, A04, A06, A07, A0E, A05};
    }

    public final String A03() {
        return this.A00;
    }

    public static EnumC1653dr valueOf(String r3) {
        return (EnumC1653dr) Enum.valueOf(EnumC1653dr.class, r3);
    }

    public static EnumC1653dr[] values() {
        return (EnumC1653dr[]) A02.clone();
    }
}
