package com.facebook.ads.redexgen.X;

import com.inmobi.media.core.config.models.AdConfig;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class ZQ {
    public static byte[] A07;
    public static String[] A08;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public long A04;
    public boolean A05;
    public final byte[] A06;

    public static String A00(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A07, r4, r4 + r5);
        int r8 = 0;
    L4:
        if (r8 >= r7.length) goto L11;
        byte r3 = (byte) ((r7[r8] - r6) - 55);
        if (A08[5].charAt(15) == 'Z') goto L9;
        A08[0] = "xMeRguYSyBx4NX4wiXO1a";
        r7[r8] = r3;
        r8 = r8 + 1;
        goto L4
    L9:
        throw new RuntimeException();
    L11:
        return new String(r7);
    }

    public static void A01() {
        A07 = new byte[]{3, 33, 36, 20, -9, -13, -49, 18, 23, 36, 29, 26, -49, 34, 16, 28, 31, 27, 20, 34, -49, 28, 36, 34, 35, -49, 17, 20, -49, 18, 30, 29, 35, 24, 22, 36, 30, 36, 34, -49, 24, 29, -49, 35, 23, 20, -49, 34, 16, 28, 31, 27, 20, -49, 32, 36, 20, 36, 20, -35};
    }

    static {
        A08 = new String[]{"NeZWf5SP1U6NH62ZObMf8", "Kf09f2NdmrmrJE1cSFnQSDqn9kNnGcZb", "ZM3MjJGbj82IbzH5rqHa1Hcuy7NWr2B7", "agWhTIm2REL8Nt3n8JoLpsBM5fnG", "bZ6Z316w8XeZG90L5GJwbmZPjxyx", "xZ7qPBXtpyvdgWkNeaWk16nLQ9HxvSRa", "6Ei4x0C2d0K2vStLb8srRgrW8aHCO4mT", "9GX7UKp2zQdOOoVvP9aZHSj5d7sNmIia"};
        A01();
    }

    public ZQ() {
        this.A06 = new byte[10];
    }

    public final void A02() {
        this.A05 = false;
        this.A02 = 0;
    }

    public final void A03(Q3 r4) throws IOException {
        if (this.A05 == false) goto L5;
        return;
    L5:
        r4.AI7(this.A06, 0, 10);
        r4.AK4();
        if (AbstractC1367Yd.A06(this.A06) != 0) goto L8;
        return;
    L8:
        this.A05 = true;
    }

    public final void A04(ZP r6, long r7, int r9, int r10, int r11, ZN r12) {
        if (this.A01 > (r10 + r11)) goto L8;
        boolean r4 = true;
    L5:
        AbstractC1062Ln.A0A(r4, A00(0, 60, AdConfig.DEFAULT_PING_V2_INTERVAL_NORMAL));
        if (this.A05 == true) goto L9;
        return;
    L9:
        int r3 = this.A02;
        this.A02 = r3 + 1;
        if (r3 != 0) goto L12;
        this.A04 = r7;
        this.A00 = r9;
        this.A03 = 0;
    L12:
        this.A03 += r10;
        this.A01 = r11;
        if (this.A02 < 16) goto L16;
        A05(r6, r12);
        return;
    L16:
        return;
    L8:
        r4 = false;
        goto L5
    }

    public final void A05(ZP r8, ZN r9) {
        if (this.A02 <= 0) goto L6;
        r8.AKD(this.A04, this.A00, this.A03, this.A01, r9);
        this.A02 = 0;
        return;
    }
}
