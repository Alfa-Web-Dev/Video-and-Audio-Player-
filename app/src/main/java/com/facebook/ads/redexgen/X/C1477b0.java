package com.facebook.ads.redexgen.X;

import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.b0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1477b0 {
    public static byte[] A05;
    public static String[] A06;
    public int A00;
    public final ZP A01;
    public final ZQ A02;
    public final C1487bA A03;
    public final C1490bD A04;

    public static String A00(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A05, r4, r4 + r5);
        int r8 = 0;
    L4:
        if (r8 >= r7.length) goto L11;
        byte r3 = r7[r8];
        String[] r9 = A06;
        String r10 = r9[4];
        String r11 = r9[6];
        if (r10.length() != r11.length()) goto L8;
        A06[5] = "IOrZE0Uk6Qvc1ZEm0XmmfqLvDORjdaFm";
        r7[r8] = (byte) ((r3 ^ r6) ^ Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE);
        r8 = r8 + 1;
        goto L4
    L8:
        throw new RuntimeException();
    L11:
        return new String(r7);
    }

    public static void A01() {
        A05 = new byte[]{89, 77, 92, 81, 87, 23, 76, 74, 77, 93, 21, 80, 92};
    }

    static {
        A06 = new String[]{"62zPkRZ7qDvAsxVWJCXfIikRvQRMbbxe", "1ZZPOPyQl", "pLRx6zCrX", "QayRPU9tLH84cK0drErDk1Ig5LL1omtA", "sBeoOmQCHygigd3c57PuQ", "oppJdrD8ZGAhJbEqRSESrz19nmtKW69m", "njsmR3KXoNdoZ1EbRFKp4", "DilasQUje3bijE85HccTZn0KYYyixyhF"};
        A01();
    }

    public C1477b0(C1487bA r5, C1490bD r6, ZP r7) {
        this.A03 = r5;
        this.A04 = r6;
        this.A01 = r7;
        String r3 = r5.A07.A0W;
        if (A00(0, 13, 78).equals(r3) == false) goto L7;
        ZQ r4 = new ZQ();
    L5:
        this.A02 = r4;
        return;
    L7:
        r4 = null;
        goto L5
    }
}
