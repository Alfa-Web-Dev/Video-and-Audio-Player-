package com.facebook.ads.redexgen.X;

import android.widget.ImageView;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.iD, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public final class C1919iD {
    public static byte[] A00;
    public static final C1919iD A01 = null;

    static {
        A01();
        A01 = new C1919iD();
    }

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ Sdk.SDKError.Reason.TPAT_ERROR_VALUE);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A00 = new byte[]{53, 57, 56, 34, 51, 46, 34};
    }

    public C1919iD() {
    }

    public final ImageView A02(C0952Hc r4, int r5) {
        C1g.A09(r4, A00(0, 7, 47));
        if (r5 != 1) goto L7;
        return C1918iC.A01.A02(r4);
    L7:
        return C1918iC.A01.A02(r4);
    }
}
