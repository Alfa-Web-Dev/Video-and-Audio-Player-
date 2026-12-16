package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import com.vungle.ads.internal.protos.Sdk;
import java.io.Serializable;
import java.util.Arrays;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.fP, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1748fP implements Serializable {
    public static byte[] A05 = null;
    public static final long serialVersionUID = -4041915335826065133L;
    public final String A00;
    public final String A01;
    public final String A02;
    public final String A03;
    public final String A04;

    static {
        A03();
    }

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A05, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 66);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A03() {
        A05 = new byte[]{91, 64, 89, 89, 82, 85, 75};
    }

    public C1748fP(String r3, String r4, JSONObject r5, String r6, String r7) {
        this.A04 = A01(r3);
        this.A03 = A01(r4);
        this.A00 = A01(r6);
        this.A01 = A02(r5);
        this.A02 = A01(r7);
    }

    public static String A01(String r3) {
        if (A00(0, 4, Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE).equalsIgnoreCase(r3) == true) goto L5;
        return r3;
    L5:
        return A00(0, 0, 68);
    }

    private String A02(JSONObject r5) {
        String r3 = A00(0, 0, 68);
        if (r5 != null) goto L5;
        return r3;
    L5:
        String r4 = r5.optString(A00(4, 3, 101), r3);
        if (r4 != null) goto L8;
        return r3;
    L8:
        return r4;
    }

    public final String A04() {
        return this.A02;
    }

    public final String A05() {
        return this.A03;
    }

    public final String A06() {
        return this.A04;
    }

    public final boolean A07() {
        return !TextUtils.isEmpty(this.A01);
    }
}
