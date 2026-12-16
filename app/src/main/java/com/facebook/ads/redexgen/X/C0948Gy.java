package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Gy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C0948Gy implements InterfaceC1392Zc {
    public static byte[] A02;
    public final /* synthetic */ C0951Hb A00;
    public final /* synthetic */ InterfaceC1394Ze A01;

    static {
        A01();
    }

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A02, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 32);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A02 = new byte[]{-120, -121, -125, -106, -105, -108, -121, -127, -123, -111, -112, -120, -117, -119};
    }

    public C0948Gy(InterfaceC1394Ze r3, C0951Hb r4) {
        this.A01 = r3;
        this.A00 = r4;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1392Zc
    public final void A5I() {
        JSONObject r3 = this.A01.A8J().optJSONObject(A00(0, 14, 2));     // Catch: JSONException -> L3
        C2205mv.A0T(this.A00).A3A(r3);     // Catch: JSONException -> L3
        return;
    L3:
        e = move-exception;
        this.A00.A08().A4j(e);
    }
}
