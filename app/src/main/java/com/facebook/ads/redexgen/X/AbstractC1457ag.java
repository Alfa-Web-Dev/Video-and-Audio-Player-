package com.facebook.ads.redexgen.X;

import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ag, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@MetaExoPlayerCustomization
public abstract class AbstractC1457ag {
    public static byte[] A01;

    @MetaExoPlayerCustomization
    public static final int A02 = 0;
    public final int A00;

    public static String A05(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A01, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 105);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A06() {
        A01 = new byte[]{52, 33, 32, 108};
    }

    static {
        A06();
        A02 = N1.A0D(A05(0, 4, 37));
    }

    public AbstractC1457ag(int r3) {
        this.A00 = r3;
    }

    public static int A02(int r3) {
        return 16777215 & r3;
    }

    public static int A03(int r3) {
        return (r3 >> 24) & 255;
    }

    public static String A04(int r4) {
        return A05(0, 0, 17) + ((char) ((r4 >> 24) & 255)) + ((char) ((r4 >> 16) & 255)) + ((char) ((r4 >> 8) & 255)) + ((char) (r4 & 255));
    }

    public String toString() {
        return A04(this.A00);
    }
}
