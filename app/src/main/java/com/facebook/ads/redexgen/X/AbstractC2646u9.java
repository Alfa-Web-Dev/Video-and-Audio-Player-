package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import org.chromium.net.NetError;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.u9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract /* synthetic */ class AbstractC2646u9 {
    public static byte[] A00;
    public static String[] A01;

    public static String A00(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A00, r4, r4 + r5);
        int r8 = 0;
    L4:
        if (r8 >= r7.length) goto L11;
        int r3 = (r7[r8] - r6) + NetError.ERR_PROXY_AUTH_UNSUPPORTED;
        if (A01[5].length() == 9) goto L9;
        String[] r9 = A01;
        r9[7] = "PyqOed2wcwdrI4SnXqFGQ6yTxny9";
        r9[0] = "ayXSggX4OKfseoUHhaELz0kEcXXh";
        r7[r8] = (byte) r3;
        r8 = r8 + 1;
        goto L4
    L9:
        throw new RuntimeException();
    L11:
        return new String(r7);
    }

    public static void A02() {
        A00 = new byte[]{10, 11, 18, 15, 19, 15, 26, 11, 24};
    }

    static {
        A01 = new String[]{"9766QmI7GpgX53tkmMgs3wOhfalm", "jFzMZORvcmcNWTFWI7X1zB6g6", "HaOkDAN9Ib", "TzBdWvKXpojw9qkUfTAfiC3s7GvkX", "4sLwUUcBr8vq2yQ7ppMDNrhtIEp45yU", "CHCVxIC1D6S", "IbsDsuiIpDZ5QuQUlwls8N", "gieggNMTQJptfRnARSxqjUbkYMxH"};
        A02();
    }

    public static /* synthetic */ String A01(CharSequence r3, CharSequence[] r4) {
        if (r3 == null) goto L12;
        StringBuilder r5 = new StringBuilder();
        if (r4.length <= 0) goto L10;
        r5.append(r4[0]);
        int r6 = 1;
    L7:
        if (r6 >= r4.length) goto L10;
        r5.append(r3);
        r5.append(r4[r6]);
        r6 = r6 + 1;
    L10:
        return r5.toString();
    L12:
        throw new NullPointerException(A00(0, 9, 51));
    }
}
