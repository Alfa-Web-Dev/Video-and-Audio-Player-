package com.facebook.ads.redexgen.X;

import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.qN, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final enum EnumC2413qN extends Enum<EnumC2413qN> {
    public static byte[] A00;
    public static String[] A01;
    public static final /* synthetic */ EnumC2413qN[] A02 = null;
    public static final EnumC2413qN A03 = null;
    public static final EnumC2413qN A04 = null;

    public static String A00(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A00, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        String[] r9 = A01;
        String r10 = r9[1];
        String r11 = r9[6];
        if (r10.charAt(25) == r11.charAt(25)) goto L11;
        String[] r12 = A01;
        r12[2] = "hPRl6mewzDLtDRePFgVGGzDpOousDsET";
        r12[7] = "1PTlaN9o47ZvO5QWBq3tjVop340dHI6h";
        if (r7 >= r8) goto L9;
        r3[r7] = (byte) ((r3[r7] ^ r6) ^ Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE);
        r7 = r7 + 1;
        goto L3
    L9:
        return new String(r3);
    L11:
        throw new RuntimeException();
    }

    public static void A01() {
        A00 = new byte[]{81, 80, 83, 84, 64, 89, 65, 20, 7, 30, 30, 13, 1, 17, 0, 23, 23, 28};
    }

    static {
        A01 = new String[]{"hc6LTHWh34", "SocWGKvTrb27mU7I6HYZWtCOqe8vN7We", "SUbP7E1EvcCOTKHRfbpGBIuCA1WKWIWl", "9BnvDMswfYYU8yfKe5BUnKeiNTL", "L0vmRAARTPtPdmY", "U1b0Njqb3LWazyJmLiNcKHMDagE8OpYs", "PuJNFUDLlE3IV59JGDcXhgchNVuNoa4b", "exdb2ky9NstGP6elq11NgBzvOAGjRaxw"};
        A01();
        A03 = new EnumC2413qN(A00(0, 7, 110), 0);
        A04 = new EnumC2413qN(A00(7, 11, 41), 1);
        A02 = A02();
    }

    public EnumC2413qN(String r3, int r4) {
        super(r3, r4);
    }

    public static /* synthetic */ EnumC2413qN[] A02() {
        return new EnumC2413qN[]{A03, A04};
    }

    public static EnumC2413qN valueOf(String r3) {
        return (EnumC2413qN) Enum.valueOf(EnumC2413qN.class, r3);
    }

    public static EnumC2413qN[] values() {
        return (EnumC2413qN[]) A02.clone();
    }
}
