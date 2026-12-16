package com.facebook.ads.internal.protocol;

import android.text.TextUtils;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final enum AdPlacementType extends Enum<AdPlacementType> {
    public static byte[] A01;
    public static final /* synthetic */ AdPlacementType[] A02 = null;
    public static final AdPlacementType BANNER = null;
    public static final AdPlacementType INTERSTITIAL = null;
    public static final AdPlacementType MEDIUM_RECTANGLE = null;
    public static final AdPlacementType NATIVE = null;
    public static final AdPlacementType NATIVE_BANNER = null;
    public static final AdPlacementType REWARDED_VIDEO = null;
    public static final AdPlacementType UNKNOWN = null;
    public String A00;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A01, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 99);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A01 = new byte[]{20, 19, 32, 32, 23, 36, 35, 40, 46, 31, 44, 45, 46, 35, 46, 35, 27, 38, 37, 29, 28, 33, 45, 37, 55, 42, 29, 27, 44, 25, 38, 31, 36, 29, 4, -9, 10, -1, 12, -5, -44, -57, -38, -49, -36, -53, -27, -56, -57, -44, -44, -53, -40, 19, 6, 24, 2, 19, 5, 6, 5, 32, 23, 10, 5, 6, 16, -57, -64, -67, -64, -63, -55, -64, -42, -43, -30, -30, -39, -26, 25, 30, 36, 21, 34, 35, 36, 25, 36, 25, 17, 28, -33, -41, -42, -37, -25, -33, -47, -28, -41, -43, -26, -45, -32, -39, -34, -41, 53, 40, 59, 48, 61, 44, -32, -45, -26, -37, -24, -41, -47, -44, -45, -32, -32, -41, -28, 64, 51, 69, 47, 64, 50, 51, 50, 45, 68, 55, 50, 51, 61, 17, 10, 7, 10, 11, 19, 10};
    }

    static {
        A01();
        String r3 = A00(74, 6, 17);
        BANNER = new AdPlacementType(A00(0, 6, 111), 0, r3);
        String r4 = A00(92, 16, 15);
        MEDIUM_RECTANGLE = new AdPlacementType(A00(18, 16, Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE), 1, r4);
        String r5 = A00(80, 12, 77);
        INTERSTITIAL = new AdPlacementType(A00(6, 12, Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE), 2, r5);
        String r6 = A00(108, 6, 100);
        NATIVE = new AdPlacementType(A00(34, 6, 83), 3, r6);
        String r7 = A00(Sdk.SDKError.Reason.ASSET_WRITE_ERROR_VALUE, 13, 15);
        NATIVE_BANNER = new AdPlacementType(A00(40, 13, 35), 4, r7);
        String r8 = A00(127, 14, 107);
        REWARDED_VIDEO = new AdPlacementType(A00(53, 14, 94), 5, r8);
        String r9 = A00(141, 7, 57);
        UNKNOWN = new AdPlacementType(A00(67, 7, 15), 6, r9);
        A02 = A02();
    }

    public AdPlacementType(String r3, int r4, String r5) {
        super(r3, r4);
        this.A00 = r5;
    }

    public static /* synthetic */ AdPlacementType[] A02() {
        return new AdPlacementType[]{BANNER, MEDIUM_RECTANGLE, INTERSTITIAL, NATIVE, NATIVE_BANNER, REWARDED_VIDEO, UNKNOWN};
    }

    public static AdPlacementType fromString(String r3) {
        if (TextUtils.isEmpty(r3) == true) goto L5;
        return valueOf(r3.toUpperCase(Locale.US));
    L9:
        return UNKNOWN;
    L5:
        return UNKNOWN;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.A00;
    }

    public static AdPlacementType valueOf(String r3) {
        return (AdPlacementType) Enum.valueOf(AdPlacementType.class, r3);
    }

    public static AdPlacementType[] values() {
        return (AdPlacementType[]) A02.clone();
    }
}
