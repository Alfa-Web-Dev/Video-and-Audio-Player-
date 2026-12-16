package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import kotlin.Metadata;
import org.chromium.net.NetError;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.21, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public final class AnonymousClass21 {
    public static byte[] A00;
    public static final AnonymousClass21 A01 = null;

    static {
        A01();
        A01 = new AnonymousClass21();
    }

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) + NetError.ERR_BAD_SSL_CLIENT_AUTH_CERT);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A00 = new byte[]{1, 5, 10, 2, -1, 4, -60, -21, 4, -1, 10};
    }

    public AnonymousClass21() {
    }

    public final String toString() {
        return A00(0, 11, 33);
    }
}
