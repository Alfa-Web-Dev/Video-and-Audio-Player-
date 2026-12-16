package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.2P, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public final class C2P {
    public static C2P A01;
    public static byte[] A02;
    public static String[] A03;
    public static final C2Q A04 = null;
    public final boolean A00;

    public static String A00(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A02, r4, r4 + r5);
        int r7 = 0;
    L4:
        if (r7 >= r3.length) goto L11;
        int r8 = r3[r7] - r6;
        String[] r9 = A03;
        if (r9[0].charAt(11) != r9[6].charAt(11)) goto L8;
        String[] r10 = A03;
        r10[7] = "Kuz1u4n4V82mdvem0Ds6wxMhr7Dx0xQQ";
        r10[5] = "A734f6wDuJDGFpzm0G05rZVOtk77GwEz";
        r3[r7] = (byte) (r8 - 21);
        r7 = r7 + 1;
        goto L4
    L8:
        throw new RuntimeException();
    L11:
        return new String(r3);
    }

    public static void A01() {
        A02 = new byte[]{-30, -13, -24, -12, -67, -81, -83, -66, -77, -71, -72, -104, -85, -73, -81};
    }

    static {
        A03 = new String[]{"VI8hjgkCTuK0gegCOSLm2M5yBQFUyzp6", "vI6SSNmjSdM4taa", "DsALIhQqAk", "aECPGBCOnLh2MFi", "LRwXB4r1b3NkZcuSMUlDWuGAyqmqt4w0", "vcji5ievxfJLSgIp0MzAXEU6thWbwSAk", "wPlf8HhZ63u03oFRZwjDKzOoWqKpi2cr", "nSZqyTbkmK06R5E30Mm40RRLxTjzDRiB"};
        A01();
        A04 = new C2Q(null);
        A01 = new C2P();
    }

    public C2P() {
    }

    public final void A02(String r4) {
        C1g.A09(r4, A00(4, 11, 53));
    }

    public final void A03(String r4, String[] r5) {
        C1g.A09(r4, A00(4, 11, 53));
        C1g.A09(r5, A00(0, 4, 108));
        A02(r4);
    }

    public final boolean A04() {
        return this.A00;
    }
}
