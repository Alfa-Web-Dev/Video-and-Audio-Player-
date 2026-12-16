package com.facebook.ads.redexgen.X;

import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@MetaExoPlayerCustomization
public final class P9 extends AbstractC1457ag {
    public static byte[] A03;
    public final long A00;
    public final List<P9> A01;
    public final List<P8> A02;

    static {
        A01();
    }

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A03, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 80);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A03 = new byte[]{-67, 0, 12, 11, 17, -2, 6, 11, 2, 15, 16, -41, -67, -35, 41, 34, 30, 51, 34, 48, -9, -35};
    }

    public P9(int r3, long r4) {
        super(r3);
        this.A00 = r4;
        this.A02 = new ArrayList();
        this.A01 = new ArrayList();
    }

    public final P9 A02(int r5) {
        int r3 = this.A01.size();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L8;
        P9 r6 = this.A01.get(r4);
        int childrenSize = r6.A00;
        if (childrenSize == r5) goto L6;
        r4 = r4 + 1;
        goto L3
    L6:
        return r6;
    L8:
        return null;
    }

    public final P8 A03(int r5) {
        int r3 = this.A02.size();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L8;
        P8 r6 = this.A02.get(r4);
        int childrenSize = r6.A00;
        if (childrenSize == r5) goto L6;
        r4 = r4 + 1;
        goto L3
    L6:
        return r6;
    L8:
        return null;
    }

    public final void A04(P9 r3) {
        this.A01.add(r3);
    }

    public final void A05(P8 r3) {
        this.A02.add(r3);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1457ag
    public final String toString() {
        return AbstractC1457ag.A04(this.A00) + A00(13, 9, 109) + Arrays.toString(this.A02.toArray()) + A00(0, 13, 77) + Arrays.toString(this.A01.toArray());
    }
}
