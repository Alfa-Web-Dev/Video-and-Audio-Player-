package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.kN, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C2051kN {
    public static byte[] A05;
    public static String[] A06;
    public final String A00;
    public final String A01;
    public final String A02;
    public final String A03;
    public final boolean A04;

    public static String A01(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A05, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        if (A06[0].length() == 12) goto L11;
        String[] r9 = A06;
        r9[1] = "eS8IZAPFQFjEXoH0I8GlghTr6fGbdCZa";
        r9[4] = "ifP5S9CdlxshggXp37TrbEl199f16GUc";
        if (r7 >= r8) goto L9;
        r3[r7] = (byte) ((r3[r7] - r6) - 36);
        r7 = r7 + 1;
        goto L3
    L9:
        return new String(r3);
    L11:
        throw new RuntimeException();
    }

    public static void A02() {
        A05 = new byte[]{-32, -21, -24, -32, -14, -49, -30, -34, -49, -40, -35, -45, -39, -40, -4, -3, 1, -10, -4, -5, -18, -7, 2, 0, 3, -13, 1, 6, -3, -14, -22, -25, -31};
        if (A06[3].charAt(4) != 'r') goto L5;
        A06[0] = "hOpRzb1kYAh4f";
        return;
    L5:
        throw new RuntimeException();
    }

    static {
        A06 = new String[]{"IwGe5", "A8hIbHDMwIY7UKVNAHeGtwBKmCoLBNcL", "H0VvdZkQPfl9GvywbKbTAVPvkC7BvFU0", "eeDLrDiwzyZn1GaqUg9DZO06uYqn8isf", "TZh0Sw2dsxVxMXdj340dFQnUzLECuqag", "hGyVADXG58acDgE3vIJwpiBKlvJlQGRP", "AZD8DY1XKqK1C1MVAOcMuffFLS19AWBn", "fc6abssWsZoyWpr8fCHyT3ixVlnX2HG2"};
        A02();
    }

    public C2051kN(String r3, String r4, String r5, boolean r6, String r7) {
        this.A03 = r3;
        this.A02 = r4;
        this.A01 = r5;
        this.A04 = r6;
        this.A00 = r7;
    }

    public static C2051kN A00(JSONObject r9) throws JSONException {
        return new C2051kN(r9.getString(A01(30, 3, 81)), r9.getString(A01(26, 4, 105)), r9.optString(A01(5, 9, 70)), r9.getString(A01(14, 8, 105)).equals(A01(22, 4, 106)), r9.optString(A01(0, 5, 91)));
    }
}
