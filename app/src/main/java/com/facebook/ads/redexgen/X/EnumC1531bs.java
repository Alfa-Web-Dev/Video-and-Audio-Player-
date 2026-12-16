package com.facebook.ads.redexgen.X;

import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final enum EnumC1531bs extends Enum<EnumC1531bs> {
    public static byte[] A00;
    public static final /* synthetic */ EnumC1531bs[] A01 = null;
    public static final EnumC1531bs A02 = null;
    public static final EnumC1531bs A03 = null;
    public static final EnumC1531bs A04 = null;
    public static final EnumC1531bs A05 = null;
    public static final EnumC1531bs A06 = null;
    public static final EnumC1531bs A07 = null;
    public static final EnumC1531bs A08 = null;
    public static final EnumC1531bs A09 = null;
    public static final EnumC1531bs A0A = null;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 3);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A00 = new byte[]{-68, -49, -64, -64, -65, -52, -61, -56, -63, -65, -52, -52, -55, -52, 110, 105, 113, 106, -74, -89, -69, -71, -85, -86, -95, -99, -110, -86, -109, -110, -108, -100, -80, -108, -96, -98, -95, -99, -106, -91, -106, -107, -107, -105, -118, -107, -122, -105, -118, -119, -73, -71, -84, -73, -88, -71, -80, -75, -82, -124, 124, 122, -127, -127, 118, 117, 100, 101, 82, 99, 101, 86, 85};
    }

    static {
        A01();
        A04 = new EnumC1531bs(A00(14, 4, 34), 0);
        A08 = new EnumC1531bs(A00(50, 9, 100), 1);
        A07 = new EnumC1531bs(A00(42, 8, 66), 2);
        A0A = new EnumC1531bs(A00(66, 7, 14), 3);
        A05 = new EnumC1531bs(A00(18, 6, 99), 4);
        A02 = new EnumC1531bs(A00(0, 9, Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE), 5);
        A06 = new EnumC1531bs(A00(24, 18, 78), 6);
        A03 = new EnumC1531bs(A00(9, 5, Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE), 7);
        A09 = new EnumC1531bs(A00(59, 7, 46), 8);
        A01 = A02();
    }

    public EnumC1531bs(String r3, int r4) {
        super(r3, r4);
    }

    public static /* synthetic */ EnumC1531bs[] A02() {
        return new EnumC1531bs[]{A04, A08, A07, A0A, A05, A02, A06, A03, A09};
    }

    public static EnumC1531bs valueOf(String r3) {
        return (EnumC1531bs) Enum.valueOf(EnumC1531bs.class, r3);
    }

    public static EnumC1531bs[] values() {
        return (EnumC1531bs[]) A01.clone();
    }
}
