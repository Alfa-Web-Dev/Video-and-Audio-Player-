package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import kotlin.Metadata;
import org.chromium.net.NetError;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.vO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public final enum EnumC2723vO extends Enum<EnumC2723vO> {
    public static byte[] A00;
    public static String[] A01;
    public static final /* synthetic */ InterfaceC05640p A02 = null;
    public static final /* synthetic */ EnumC2723vO[] A03 = null;
    public static final EnumC2723vO A04 = null;
    public static final EnumC2723vO A05 = null;
    public static final EnumC2723vO A06 = null;

    public static String A00(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A00, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        String[] r9 = A01;
        String r10 = r9[1];
        String r11 = r9[3];
        if (r10.length() == r11.length()) goto L11;
        A01[7] = "FADVGLwpg2vwvvsJyvEQ5";
        if (r7 >= r8) goto L9;
        r3[r7] = (byte) ((r3[r7] - r6) + NetError.ERR_SSL_NO_RENEGOTIATION);
        r7 = r7 + 1;
        goto L3
    L9:
        return new String(r3);
    L11:
        throw new RuntimeException();
    }

    public static void A01() {
        byte[] r3 = {-17, -28, -15, -25, -10, -26, -28, -13, -24, 2, -10, -26, -11, -24, -24, -15, -10, -21, -14, -9, -10, -18, -17, -18, -27, 0, -1, 2, 4, 2, -15, -7, 4, 15, 3, -13, 2, -11, -11, -2, 3, -8, -1, 4, 3};
        if (A01[7].length() != 21) goto L5;
        A01[7] = "r4MRfu9HCIqutXRInlnyK";
        A00 = r3;
        return;
    L5:
        throw new RuntimeException();
    }

    public static final /* synthetic */ EnumC2723vO[] A02() {
        return new EnumC2723vO[]{A05, A06, A04};
    }

    public static EnumC2723vO valueOf(String r3) {
        return (EnumC2723vO) Enum.valueOf(EnumC2723vO.class, r3);
    }

    public static EnumC2723vO[] values() {
        return (EnumC2723vO[]) A03.clone();
    }

    static {
        A01 = new String[]{"D152H60LDBo1XA0LKxgrpfLc9gxh7YFB", "3CEc5B3EKtwM", "tf5KmfSOCP3sj5BBxwm9vD", "nyc14MiKihVX8xqCa1O8AYBb4nlYjuB6", "gq9u5hr4it32AU8V3kIUKa5nb4llnE9I", "xnWpFCJLa8g8vIhMmnC4MA1hIPUrJ69y", "WAV5OyrbtNSby8pfG6OlQAS3kavD6ZMz", "Lnm0Af8qlP49mRX6EdU58"};
        A01();
        A05 = new EnumC2723vO(A00(21, 4, 37), 0);
        A06 = new EnumC2723vO(A00(25, 20, 53), 1);
        A04 = new EnumC2723vO(A00(0, 21, 40), 2);
        A03 = A02();
        A02 = C1p.A01(A03);
    }

    public EnumC2723vO(String r3, int r4) {
        super(r3, r4);
    }
}
