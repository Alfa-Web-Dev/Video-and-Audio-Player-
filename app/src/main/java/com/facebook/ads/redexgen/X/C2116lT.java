package com.facebook.ads.redexgen.X;

import com.inmobi.media.core.config.models.AdConfig;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.lT, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2116lT {
    public static byte[] A03;
    public final String A00;
    public final String A01;
    public final Map<String, String> A02;

    static {
        A01();
    }

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A03, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 80);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A03 = new byte[]{-119, -77, -55, -57, -37, -51, -50, -38, -59, -53, -34, -55, -53, -42, -38, -49, -43, -44, 59, 60, 41, 43, 51, 60, 58, 41, 43, 45};
    }

    public C2116lT(String r3, Map<String, String> mStaticEnvironmentData) {
        this(r3, mStaticEnvironmentData, false);
    }

    public C2116lT(String r4, Map<String, String> r5, boolean r6) {
        this.A01 = r4;
        this.A02 = r5;
        if (r6 == false) goto L7;
        String r3 = A00(1, 1, 50);
    L5:
        this.A00 = r3;
        return;
    L7:
        r3 = A00(0, 1, 9);
        goto L5
    }

    public final Map<String, String> A02() {
        HashMap r3 = new HashMap();
        r3.put(A00(18, 10, AdConfig.DEFAULT_PING_V2_INTERVAL_NORMAL), this.A01);
        r3.put(A00(2, 16, 22), this.A00);
        Map<String, String> data = this.A02;
        r3.putAll(data);
        return r3;
    }
}
