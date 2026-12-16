package com.facebook.ads.redexgen.X;

import com.inmobi.media.core.config.models.AdConfig;
import java.io.Serializable;
import java.util.Arrays;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.fO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1747fO implements Serializable {
    public static byte[] A03 = null;
    public static final long serialVersionUID = 6010729991575063286L;
    public final int A00;
    public final int A01;
    public final String A02;

    static {
        A02();
    }

    public static String A01(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A03, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 88);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        A03 = new byte[]{-15, -18, -14, -16, -15, -3, 69, 66, 60, -43, -57, -62, -46, -58};
    }

    public C1747fO(String r3, int r4, int r5) {
        this.A02 = r3;
        this.A01 = r4;
        this.A00 = r5;
    }

    public static C1747fO A00(JSONObject r6) {
        if (r6 != null) goto L5;
        return null;
    L5:
        String r5 = r6.optString(A01(6, 3, AdConfig.DEFAULT_PING_V2_INTERVAL_NORMAL));
        if (r5 != null) goto L9;
        return null;
    L9:
        return new C1747fO(r5, r6.optInt(A01(9, 5, 6), 0), r6.optInt(A01(0, 6, 49), 0));
    }

    public final int A03() {
        return this.A00;
    }

    public final int A04() {
        return this.A01;
    }

    public final String A05() {
        return this.A02;
    }
}
