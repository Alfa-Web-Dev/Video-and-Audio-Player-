package com.facebook.ads.redexgen.X;

import com.inmobi.media.core.config.models.AdConfig;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.dq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final enum EnumC1652dq extends Enum<EnumC1652dq> {
    public static byte[] A01;
    public static final /* synthetic */ EnumC1652dq[] A02 = null;
    public static final EnumC1652dq A03 = null;
    public static final EnumC1652dq A04 = null;
    public static final EnumC1652dq A05 = null;
    public static final EnumC1652dq A06 = null;
    public static final EnumC1652dq A07 = null;
    public String A00;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A01, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 71);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A01 = new byte[]{79, 64, 85, 72, 87, 68, 94, 64, 69, 94, 66, 77, 72, 66, 74, 45, 34, 55, 42, 53, 38, 60, 32, 44, 46, 51, 47, 38, 55, 38, 113, 126, 107, 118, 105, 122, 96, 122, 113, 123, 96, 126, 124, 107, 118, 105, 118, 107, 102, 60, 51, 38, 59, 36, 55, 45, 55, 32, 32, 61, 32, 121, 118, 99, 126, 97, 114, 104, 126, 122, 103, 101, 114, 100, 100, 126, 120, 121, 121, 117, 119, 52, 124, 123, 121, 127, 120, 117, 117, 113, 52, 123, 126, 105, 52, 116, 123, 110, 115, 108, 127, 52, 123, 126, 69, 121, 118, 115, 121, 113, 4, 8, 10, 73, 1, 6, 4, 2, 5, 8, 8, 12, 73, 6, 3, 20, 73, 9, 6, 19, 14, 17, 2, 73, 6, 3, 56, 14, 10, 23, 21, 2, 20, 20, 14, 8, 9, 56, 52, 54, 117, 61, 58, 56, 62, 57, 52, 52, 48, 117, 58, 63, 40, 117, 53, 58, 47, 50, 45, 62, 117, 56, 52, 54, 43, 55, 62, 47, 62, 63, 28, 16, 18, 81, 25, 30, 28, 26, 29, 16, 16, 20, 81, 30, 27, 12, 81, 17, 30, 11, 22, 9, 26, 81, 26, 17, 27, 32, 30, 28, 11, 22, 9, 22, 11, 6, 43, 39, 37, 102, 46, 41, 43, 45, 42, 39, 39, 35, 102, 41, 44, 59, 102, 38, 41, 60, 33, 62, 45, 102, 45, 58, 58, 39, 58};
    }

    static {
        A01();
        String r3 = A00(147, 33, 28);
        A04 = new EnumC1652dq(A00(15, 15, 36), 0, r3);
        String r4 = A00(180, 36, 56);
        A05 = new EnumC1652dq(A00(30, 19, AdConfig.DEFAULT_PING_V2_INTERVAL_NORMAL), 1, r4);
        String r5 = A00(Sdk.SDKError.Reason.AD_RESPONSE_INVALID_TEMPLATE_TYPE_VALUE, 29, 15);
        A06 = new EnumC1652dq(A00(49, 12, 53), 2, r5);
        String r6 = A00(78, 32, 93);
        A03 = new EnumC1652dq(A00(0, 15, 70), 3, r6);
        String r7 = A00(110, 37, 32);
        A07 = new EnumC1652dq(A00(61, 17, Sdk.SDKError.Reason.ASSET_REQUEST_ERROR_VALUE), 4, r7);
        A02 = A02();
    }

    public EnumC1652dq(String r3, int r4, String r5) {
        super(r3, r4);
        this.A00 = r5;
    }

    public static /* synthetic */ EnumC1652dq[] A02() {
        return new EnumC1652dq[]{A04, A05, A06, A03, A07};
    }

    public final String A03() {
        return this.A00;
    }

    public static EnumC1652dq valueOf(String r3) {
        return (EnumC1652dq) Enum.valueOf(EnumC1652dq.class, r3);
    }

    public static EnumC1652dq[] values() {
        return (EnumC1652dq[]) A02.clone();
    }
}
