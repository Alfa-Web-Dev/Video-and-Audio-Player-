package com.facebook.ads.redexgen.X;

import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class M8 {
    public static byte[] A04;
    public final float A00;
    public final int A01;
    public final int A02;
    public final long A03;

    static {
        A01();
    }

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A04, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 3);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A04 = new byte[]{64, 77, 65, 79, 64, 92, 8, 69, 93, 91, 92, 8, 74, 77, 8, 88, 71, 91, 65, 92, 65, 94, 77, 4, 8, 74, 93, 92, 8, 65, 91, 18, 8, 107, 117, 120, 104, 116, 60, 113, 105, 111, 104, 60, 126, 121, 60, 108, 115, 111, 117, 104, 117, 106, 121, 48, 60, 126, 105, 104, 60, 117, 111, 38, 60};
    }

    @MetaExoPlayerCustomization
    public M8(int r7, int r8, float r9, long r10) {
        boolean r4 = true;
        if (r7 <= 0) goto L10;
        boolean r5 = true;
    L5:
        AbstractC1062Ln.A09(r5, A00(33, 32, 31) + r7);
        if (r8 <= 0) goto L9;
    L7:
        AbstractC1062Ln.A09(r4, A00(0, 33, 43) + r8);
        this.A02 = r7;
        this.A01 = r8;
        this.A00 = r9;
        this.A03 = r10;
        return;
    L9:
        r4 = false;
        goto L7
    L10:
        r5 = false;
        goto L5
    }
}
