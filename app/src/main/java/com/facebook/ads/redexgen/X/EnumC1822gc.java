package com.facebook.ads.redexgen.X;

import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.gc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final enum EnumC1822gc extends Enum<EnumC1822gc> {
    public static byte[] A01;
    public static final /* synthetic */ EnumC1822gc[] A02 = null;
    public static final EnumC1822gc A03 = null;
    public static final EnumC1822gc A04 = null;
    public static final EnumC1822gc A05 = null;
    public final String A00;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A01, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 99);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A01 = new byte[]{66, 67, 78, 79, 15, 14, 15, 4, 91, 76, 89, 70, 91, 93, 119, 118, 123, 122, 21, 20, 21, 30, 23, 0, 21, 10, 23, 17};
    }

    static {
        A01();
        String r3 = A00(22, 6, 6);
        A05 = new EnumC1822gc(A00(8, 6, 106), 0, r3);
        String r4 = A00(14, 4, Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE);
        A03 = new EnumC1822gc(A00(0, 4, 105), 1, r4);
        String r5 = A00(18, 4, 24);
        A04 = new EnumC1822gc(A00(4, 4, 34), 2, r5);
        A02 = A02();
    }

    public EnumC1822gc(String r3, int r4, String r5) {
        super(r3, r4);
        this.A00 = r5;
    }

    public static /* synthetic */ EnumC1822gc[] A02() {
        return new EnumC1822gc[]{A05, A03, A04};
    }

    public final String A03() {
        return this.A00;
    }

    public static EnumC1822gc valueOf(String r3) {
        return (EnumC1822gc) Enum.valueOf(EnumC1822gc.class, r3);
    }

    public static EnumC1822gc[] values() {
        return (EnumC1822gc[]) A02.clone();
    }
}
