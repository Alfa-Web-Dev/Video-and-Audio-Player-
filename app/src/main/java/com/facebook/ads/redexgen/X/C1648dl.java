package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.dl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1648dl {
    public static byte[] A02;
    public final InterfaceC1649dm A00;
    public final String A01;

    static {
        A01();
    }

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A02, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 77);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A02 = new byte[]{-56, -41, -48, -48, -57, -50, -63};
    }

    public C1648dl(InterfaceC1649dm r3, String r4) {
        this.A00 = r3;
        this.A01 = r4;
    }

    public final void A02(JSONObject r5) {
        r5.put(A00(0, 7, 21) + this.A00.getName(), this.A01);     // Catch: JSONException -> L4
        return;
    }
}
