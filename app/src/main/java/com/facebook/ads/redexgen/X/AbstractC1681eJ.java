package com.facebook.ads.redexgen.X;

import android.net.Uri;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.eJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract /* synthetic */ class AbstractC1681eJ {
    public static String[] A00;

    static {
        A00 = new String[]{"7rSI", "EEcGUN7t0lWZDldxFCprHdfQgMERyqMp", "fm04gRZb8BfALvzgHDlbnN", "wD8b", "F7V4raTGOI", "DXGWDU6rLEhHRDl6TkY9cq0RmNeUm6xt", "jsnpHS1f9p", "zdrRMBbd2q9IfXCKjADI95gRutkTcRUH"};
    }

    public static /* synthetic */ String A00(NX r3) {
        if (r3.A08 != null) goto L5;
        Uri r4 = r3.A06;
        String[] r5 = A00;
        String r6 = r5[4];
        String r7 = r5[6];
        if (r6.length() != r7.length()) goto L9;
        String[] r8 = A00;
        r8[1] = "cvfEaqf5KhQiq4gTspdcg7fKYaa1zN8T";
        r8[5] = "We9d5X3Atfr1RpcoapBKu5IKtXB37BtK";
        return r4.toString();
    L9:
        throw new RuntimeException();
    L5:
        return r3.A08;
    }
}
