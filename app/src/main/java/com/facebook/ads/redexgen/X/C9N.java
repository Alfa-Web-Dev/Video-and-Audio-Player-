package com.facebook.ads.redexgen.X;

import android.os.Bundle;
import java.util.Arrays;
import org.chromium.net.NetError;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9N, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C9N extends UL {
    public static byte[] A01;
    public static String[] A02;
    public static final InterfaceC1017Js<C9N> A03 = null;
    public static final String A04 = null;
    public final float A00;

    public static /* synthetic */ C9N A01(Bundle r3) {
        return A00(r3);
    }

    public static String A02(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A01, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        String[] r9 = A02;
        String r10 = r9[4];
        String r11 = r9[1];
        if (r10.length() == r11.length()) goto L11;
        String[] r12 = A02;
        r12[2] = "tu6VE2oUbSEN6PTYw60NiYX1W4FGgdmB";
        r12[3] = "exIGvxI8boveu55Il0bevkbOumyAeckc";
        if (r7 >= r8) goto L9;
        r3[r7] = (byte) ((r3[r7] - r6) + NetError.ERR_SSL_VERSION_OR_CIPHER_MISMATCH);
        r7 = r7 + 1;
        goto L3
    L9:
        return new String(r3);
    L11:
        throw new RuntimeException();
    }

    public static void A03() {
        A01 = new byte[]{46, 35, 48, 33, 35, 44, 50, -34, 43, 51, 49, 50, -34, 32, 35, -34, 39, 44, -34, 50, 38, 35, -34, 48, 31, 44, 37, 35, -34, 45, 36, -34, 25, -18, -22, -34, -17, -18, -18, 27};
    }

    static {
        A02 = new String[]{"IItlZNFh1bCOWA9SuCda0kPxVVnCWSkN", "1HfBvPM7Oz", "HIexKd6Xz2KXU1WuKoYdoLHyrRsOQsdx", "9NlkYysSebcUacRv9ZGARRQzdyf74Rb4", "zg1iTdkXHBvIdKCakliNETvkCzj", "HApRq8wG3", "50X9GwfRlCKmxc4WB8OTV10rAiLybLdZ", "RxDrnV0eWUDmehEhMNcBH6mpqEwXCevY"};
        A03();
        A04 = N1.A0h(1);
        A03 = new UU();
    }

    public C9N() {
        this.A00 = -1.0f;
    }

    public C9N(float r5) {
        if (r5 >= 0.0f) goto L5;
    L9:
        boolean r3 = false;
    L7:
        AbstractC1062Ln.A09(r3, A02(0, 40, 77));
        this.A00 = r5;
        return;
    L5:
        if (r5 > 100.0f) goto L9;
        r3 = true;
        goto L7
    }

    public static C9N A00(Bundle r3) {
        boolean r4 = true;
        if (r3.getInt(UL.A02, -1) != 1) goto L9;
    L4:
        AbstractC1062Ln.A07(r4);
        float r5 = r3.getFloat(A04, -1.0f);
        if (r5 != (-1.0f)) goto L10;
        return new C9N();
    L10:
        return new C9N(r5);
    L9:
        r4 = false;
        goto L4
    }

    public final boolean equals(Object r4) {
        if ((r4 instanceof C9N) == true) goto L6;
        return false;
    L6:
        if (this.A00 != ((C9N) r4).A00) goto L9;
        return true;
    L9:
        return false;
    }

    public final int hashCode() {
        return A5.A00(new Object[]{Float.valueOf(this.A00)});
    }
}
