package com.facebook.ads.redexgen.X;

import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.eF, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final enum EnumC1677eF extends Enum<EnumC1677eF> {
    public static byte[] A01;
    public static final /* synthetic */ EnumC1677eF[] A02 = null;
    public static final EnumC1677eF A03 = null;
    public static final EnumC1677eF A04 = null;
    public static final EnumC1677eF A05 = null;
    public static final EnumC1677eF A06 = null;
    public static final EnumC1677eF A07 = null;
    public static final EnumC1677eF A08 = null;
    public static final EnumC1677eF A09 = null;
    public static final EnumC1677eF A0A = null;
    public static final EnumC1677eF A0B = null;
    public final int A00;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A01, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 11);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A01 = new byte[]{-85, -80, -95, 113, 121, 120, 105, -47, -62, -42, -44, -58, -46, -50, -61, -37, 119, 106, 120, 122, 114, 106, -82, -90, -92, -85, -63, -74, -70, -78, -93, -100, -101, -93, -94, -109, -63, -76, -80, -62, -84, -83, -73, -80, -54, -76, -72, -69, -67, -80, -66, -66, -76, -70, -71};
    }

    static {
        A01();
        A06 = new EnumC1677eF(A00(12, 4, Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE), 0, 0);
        A08 = new EnumC1677eF(A00(22, 4, 80), 1, 1);
        A09 = new EnumC1677eF(A00(26, 4, 98), 2, 2);
        A03 = new EnumC1677eF(A00(0, 3, 83), 3, 3);
        A05 = new EnumC1677eF(A00(7, 5, Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE), 4, 4);
        A07 = new EnumC1677eF(A00(16, 6, 26), 5, 5);
        A04 = new EnumC1677eF(A00(3, 4, 25), 6, 6);
        A0A = new EnumC1677eF(A00(30, 6, 67), 7, 7);
        A0B = new EnumC1677eF(A00(36, 19, 96), 8, 10);
        A02 = A02();
    }

    public EnumC1677eF(String r3, int r4, int r5) {
        super(r3, r4);
        this.A00 = r5;
    }

    public static /* synthetic */ EnumC1677eF[] A02() {
        return new EnumC1677eF[]{A06, A08, A09, A03, A05, A07, A04, A0A, A0B};
    }

    public static EnumC1677eF valueOf(String r3) {
        return (EnumC1677eF) Enum.valueOf(EnumC1677eF.class, r3);
    }

    public static EnumC1677eF[] values() {
        return (EnumC1677eF[]) A02.clone();
    }
}
