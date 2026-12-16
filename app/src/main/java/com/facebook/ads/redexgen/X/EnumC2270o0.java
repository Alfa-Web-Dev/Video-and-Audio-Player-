package com.facebook.ads.redexgen.X;

import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final enum EnumC2270o0 extends Enum<EnumC2270o0> {
    public static byte[] A00;
    public static final /* synthetic */ EnumC2270o0[] A01 = null;
    public static final EnumC2270o0 A02 = null;
    public static final EnumC2270o0 A03 = null;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 77);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A00 = new byte[]{18, 13, -95, -94, -95, -104};
    }

    static {
        A01();
        A02 = new EnumC2270o0(A00(0, 2, Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE), 0);
        A03 = new EnumC2270o0(A00(2, 4, 6), 1);
        A01 = A02();
    }

    public EnumC2270o0(String r3, int r4) {
        super(r3, r4);
    }

    public static /* synthetic */ EnumC2270o0[] A02() {
        return new EnumC2270o0[]{A02, A03};
    }

    public static EnumC2270o0 valueOf(String r3) {
        return (EnumC2270o0) Enum.valueOf(EnumC2270o0.class, r3);
    }

    public static EnumC2270o0[] values() {
        return (EnumC2270o0[]) A01.clone();
    }
}
