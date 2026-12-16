package com.facebook.ads.redexgen.X;

import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.i9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public final class C1915i9 {
    public static byte[] A07;
    public static String[] A08;
    public final int A00;
    public final int A01;
    public final C1737fE A02;
    public final ViewOnClickListenerC0878Ef A03;
    public final InterfaceC1889hj A04;
    public final String A05;
    public final String A06;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A07, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L11;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE);
        String[] r8 = A08;
        String r9 = r8[7];
        String r10 = r8[6];
        if (r9.charAt(31) != r10.charAt(31)) goto L8;
        String[] r11 = A08;
        r11[0] = "alN9uYQjHcPeItpKdPdlrG9B7";
        r11[3] = "raclBDWe08UExqVWzl2FT0lbm";
        r7 = r7 + 1;
        goto L4
    L8:
        throw new RuntimeException();
    L11:
        return new String(r6);
    }

    public static void A01() {
        A07 = new byte[]{5, 7, 20, 2, 5, 8, 18, 3, 1, 18, 4, 9, 14, 4, 98, 117, 96, 67, 116, 117, 117, 110, 111, 88, 92, 80, 86, 84, 100, 67, 93};
    }

    static {
        A08 = new String[]{"McrfnU83e0TuM99VVQQBOscB2", "MpWofvD5qytZN6kIOTpxgIN7U4PDlVX", "8DO0JWJv7", "NaUXJhMyPUEJiv0pnlqq699ey", "9AgAA7TTpQEIkBuPA0HGC7A8S4qRxzys", "Ri1ue4v1IHDZNB99XJS0NvqXAiXvn8iu", "aKFYs8AbkOzldPJGKPCZMgpMzSHJ3GV5", "Lsgmp0EWogT5YOLW1MDFJ8TKvZJymVL5"};
        A01();
    }

    public C1915i9(int r4, int r5, String r6, ViewOnClickListenerC0878Ef r7, C1737fE r8, InterfaceC1889hj r9, String r10) {
        C1g.A09(r6, A00(23, 8, 77));
        C1g.A09(r7, A00(14, 9, Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE));
        this.A01 = r4;
        this.A00 = r5;
        this.A05 = r6;
        this.A03 = r7;
        this.A02 = r8;
        this.A04 = r9;
        this.A06 = r10;
    }

    public final int A02() {
        return this.A01;
    }

    public final C1737fE A03() {
        return this.A02;
    }

    public final ViewOnClickListenerC0878Ef A04() {
        return this.A03;
    }

    public final InterfaceC1889hj A05() {
        return this.A04;
    }

    public final String A06() {
        return this.A05;
    }

    public final String A07() {
        return this.A06;
    }

    public final Map<String, String> A08() {
        HashMap r5 = new HashMap();
        String r3 = String.valueOf(this.A01);
        r5.put(A00(7, 7, 28), r3);
        String r4 = String.valueOf(this.A00);
        r5.put(A00(0, 7, 26), r4);
        return r5;
    }
}
