package com.facebook.ads.redexgen.X;

import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Vk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1303Vk {
    public static byte[] A03;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    static {
        A01();
    }

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A03, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 55);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A03 = new byte[]{102, 39, 40, 34, 102, 107, 89, 97, 120, 96, 125, 100, 120, 113, 52, 113, 122, 96, 102, 125, 113, 103, 52, 99, 125, 96, 124, 52, 103, 117, 121, 113, 52, 127, 113, 109, 46, 52};
    }

    public C1303Vk(Object key, Object value1, Object value2) {
        this.A00 = key;
        this.A01 = value1;
        this.A02 = value2;
    }

    public final IllegalArgumentException A02() {
        StringBuilder r3 = new StringBuilder().append(A00(6, 32, 35)).append(this.A00);
        String r4 = A00(5, 1, 97);
        return new IllegalArgumentException(r3.append(r4).append(this.A01).append(A00(0, 5, Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE)).append(this.A00).append(r4).append(this.A02).toString());
    }
}
