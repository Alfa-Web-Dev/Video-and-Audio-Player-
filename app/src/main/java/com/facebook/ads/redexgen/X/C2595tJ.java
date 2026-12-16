package com.facebook.ads.redexgen.X;

import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.tJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2595tJ {
    public static byte[] A08;
    public final long A00;
    public final long A01;
    public final long A02;
    public final long A03;
    public final long A04;
    public final long A05;
    public final long A06;
    public final String A07;

    static {
        A01();
    }

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A08, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 17);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A08 = new byte[]{5, 14, 12, 62, 2, 14, 15, 21, 4, 15, 21, 62, 13, 14, 0, 5, 4, 5, 62, 12, 18, 56, 49, 62, 52, 60, 53, 34, 15, 36, 57, 61, 53, 15, 61, 35, 24, 31, 24, 5, 24, 16, 29, 46, 4, 3, 29, 71, 68, 74, 79, 116, 77, 66, 69, 66, 88, 67, 116, 70, 88, 16, 19, 29, 24, 35, 15, 8, 29, 14, 8, 35, 17, 15, 66, 85, 67, 64, 95, 94, 67, 85, 111, 85, 94, 84, 111, 93, 67, 59, 43, 58, 39, 36, 36, 23, 58, 45, 41, 44, 49, 23, 37, 59, 40, 62, 40, 40, 50, 52, 53, 4, 61, 50, 53, 50, 40, 51, 4, 54, 40};
    }

    public C2595tJ(String r3, long r4, long r5, long r6, long r8, long r10, long r12, long r14) {
        this.A07 = r3;
        this.A01 = r4;
        this.A03 = r5;
        this.A04 = r6;
        this.A00 = r8;
        this.A05 = r10;
        this.A02 = r12;
        this.A06 = r14;
    }

    public /* synthetic */ C2595tJ(String r3, long r4, long r5, long r6, long r8, long r10, long r12, long r14, C2593tH r16) {
        this(r3, r4, r5, r6, r8, r10, r12, r14);
    }

    public final Map<String, String> A02() {
        HashMap r4 = new HashMap(7);
        r4.put(A00(36, 11, 96), this.A07);
        String r3 = String.valueOf(this.A01);
        r4.put(A00(21, 15, 65), r3);
        String r5 = String.valueOf(this.A03);
        r4.put(A00(61, 13, 109), r5);
        String r6 = String.valueOf(this.A04);
        r4.put(A00(74, 15, 33), r6);
        String r7 = String.valueOf(this.A00);
        r4.put(A00(0, 21, Sdk.SDKError.Reason.ASSET_REQUEST_ERROR_VALUE), r7);
        String r8 = String.valueOf(this.A05);
        r4.put(A00(89, 15, 89), r8);
        String r9 = String.valueOf(this.A02);
        r4.put(A00(47, 14, 58), r9);
        String r10 = String.valueOf(this.A06);
        r4.put(A00(104, 17, 74), r10);
        return r4;
    }
}
