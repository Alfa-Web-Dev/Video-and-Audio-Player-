package com.facebook.ads.redexgen.X;

import android.net.Uri;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.eV, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract /* synthetic */ class AbstractC1693eV {
    public static byte[] A00;

    static {
        A03();
    }

    public static String A02(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 4);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A03() {
        A00 = new byte[]{31, 2, 21, 37, 22, 31, 20, 16, 13, 26, 42, 7, 16, 17, 28, 7};
    }

    public static long A00(InterfaceC1694eW r3) {
        return r3.A7H(A02(0, 7, Sdk.SDKError.Reason.ASSET_FAILED_INSUFFICIENT_SPACE_VALUE), -1);
    }

    public static Uri A01(InterfaceC1694eW r4) {
        String r3 = r4.A7J(A02(7, 9, Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE), null);
        if (r3 != null) goto L6;
        return null;
    L6:
        return Uri.parse(r3);
    }
}
