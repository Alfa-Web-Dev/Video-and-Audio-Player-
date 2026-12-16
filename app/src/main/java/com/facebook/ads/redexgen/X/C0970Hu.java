package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Hu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C0970Hu extends AbstractRunnableC2321oq {
    public static byte[] A01;
    public final /* synthetic */ C2053kP A00;

    static {
        A01();
    }

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A01, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 18);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A01 = new byte[]{62, 44, 44, 58, 43, 44};
    }

    public C0970Hu(C2053kP r3) {
        this.A00 = r3;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC2321oq
    public final void A07() {
        JSONArray r4 = C2053kP.A06(this.A00).getJSONArray(A00(0, 6, 77));     // Catch: JSONException -> L7
        int r3 = 0;
    L4:
        if (r3 >= r4.length()) goto L6;
        C2051kN assetData = C2051kN.A00(r4.getJSONObject(r3));     // Catch: JSONException -> L7
        C2053kP.A08(this.A00, assetData.A04, assetData);     // Catch: JSONException -> L7
        r3 = r3 + 1;     // Catch: JSONException -> L7
        goto L4
    L6:
        C2053kP.A02(this.A00).A0X(new C0972Hw(this), new C2081ks(C2053kP.A04(this.A00), C2053kP.A05(this.A00)));     // Catch: JSONException -> L7
        return;
    L7:
        C2053kP.A00(this.A00).post(new C0971Hv(this));
    }
}
