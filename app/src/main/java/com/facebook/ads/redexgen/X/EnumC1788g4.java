package com.facebook.ads.redexgen.X;

import com.inmobi.media.core.config.models.AdConfig;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.g4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final enum EnumC1788g4 extends Enum<EnumC1788g4> {
    public static byte[] A00;
    public static String[] A01;
    public static final /* synthetic */ EnumC1788g4[] A02 = null;
    public static final EnumC1788g4 A03 = null;
    public static final EnumC1788g4 A04 = null;
    public static final EnumC1788g4 A05 = null;
    public static final EnumC1788g4 A06 = null;
    public static final EnumC1788g4 A07 = null;
    public static final EnumC1788g4 A08 = null;
    public static final EnumC1788g4 A09 = null;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 13);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A00 = new byte[]{-91, -76, -89, -93, -74, -89, -90, -57, -56, -42, -41, -43, -46, -36, -56, -57, 117, -126, -126, 127, -126, -111, -108, -122, -119, -118, -119, -50, -47, -61, -58, -53, -48, -55, 110, 99, 106, 114, 100, 105, 98, -40, -51, -44, -36, -45};
        if (A01[1].charAt(25) == 'M') goto L7;
        A01[1] = "ORHYqq2J4PQNu3tNdzrtPOmYFobQNh7q";
        return;
    L7:
        throw new RuntimeException();
    }

    static {
        A01 = new String[]{"qS0jzzy053U49Su1PxhqxbWBiRBDhrlz", "Xt2DRLlKFdB95NsINvyqeyDnMxOOuDLx", "yf08nX9dIZfcKypKRld4zDkH94BCZAU7", "tfbakkmOh5dxCJghzZjKfCWWzPpI", "7IyHNSQ2TJBMgpMVEgH3C5YFRcP1ce7U", "xEQSxTjWMbA9c974QplA5JGviijwmXcM", "x69Rlf5MxzDhXyXzxEdLcnVcx3iMgH2Y", "aVnA9Ux0owpYjW5hlcDkLBIQBKS6Kuco"};
        A01();
        A03 = new EnumC1788g4(A00(0, 7, 85), 0);
        A07 = new EnumC1788g4(A00(27, 7, Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE), 1);
        A06 = new EnumC1788g4(A00(21, 6, 56), 2);
        A08 = new EnumC1788g4(A00(34, 7, 14), 3);
        A09 = new EnumC1788g4(A00(41, 5, AdConfig.DEFAULT_PING_V2_INTERVAL_NORMAL), 4);
        A04 = new EnumC1788g4(A00(7, 9, Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE), 5);
        A05 = new EnumC1788g4(A00(16, 5, 35), 6);
        A02 = A02();
    }

    public EnumC1788g4(String r3, int r4) {
        super(r3, r4);
    }

    public static /* synthetic */ EnumC1788g4[] A02() {
        return new EnumC1788g4[]{A03, A07, A06, A08, A09, A04, A05};
    }

    public static EnumC1788g4 valueOf(String r3) {
        return (EnumC1788g4) Enum.valueOf(EnumC1788g4.class, r3);
    }

    public static EnumC1788g4[] values() {
        return (EnumC1788g4[]) A02.clone();
    }
}
