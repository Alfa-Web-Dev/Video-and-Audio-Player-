package com.facebook.ads.redexgen.X;

import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import kotlin.Metadata;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public final class XS {
    public static byte[] A04;
    public static String[] A05;
    public final long A00;
    public final XR A01;
    public final String A02;
    public final boolean A03;

    public static String A00(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A04, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        String[] r9 = A05;
        String r10 = r9[6];
        String r11 = r9[0];
        if (r10.charAt(2) == r11.charAt(2)) goto L11;
        String[] r12 = A05;
        r12[1] = "UILnh12lFwIP53F4cN811FzPN5g65zz";
        r12[5] = "zCxp2xLqqJVxklBUSXhREkK7dcTEPVw";
        if (r7 >= r8) goto L9;
        r3[r7] = (byte) ((r3[r7] ^ r6) ^ 72);
        r7 = r7 + 1;
        goto L3
    L9:
        return new String(r3);
    L11:
        throw new RuntimeException();
    }

    public static void A01() {
        A04 = new byte[]{92, 80, 91, 90, 92, 113, 94, 82, 90, 92, 64, 90, 93, 76, 74};
    }

    static {
        A05 = new String[]{"5MT7ScDMTu4Kz6rKF1fGuf9zFpYiveuh", "kzhumRUCvaQsG6jbotrlDYayYQLZOZq", "YkImouxSvKMnfyvFoNahzU7d4AtGE0DU", "eUmFqcEIQLyyjl0TdxJ9YsMJmstg4hEy", "hZI1nSqDyEZIVIBxeut1UL", "JyHSV39gOBEmKbLjDalvdkucWHbe9J4", "XbGRfso0AY4sJAdhQgnQNxQD59WIblHw", "BFVyfzQKkbi4"};
        A01();
    }

    public XS(long r4, boolean r6, String r7, XR r8) {
        C1g.A09(r7, A00(0, 9, Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE));
        C1g.A09(r8, A00(9, 6, 103));
        this.A00 = r4;
        this.A03 = r6;
        this.A02 = r7;
        this.A01 = r8;
    }
}
