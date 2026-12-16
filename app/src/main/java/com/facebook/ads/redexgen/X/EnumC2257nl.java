package com.facebook.ads.redexgen.X;

import com.inmobi.media.core.config.models.AdConfig;
import java.util.Arrays;
import javax.annotation.Nullable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.nl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final enum EnumC2257nl extends Enum<EnumC2257nl> {
    public static byte[] A04;
    public static final /* synthetic */ EnumC2257nl[] A05 = null;
    public static final EnumC2257nl A06 = null;
    public static final EnumC2257nl A07 = null;

    @Deprecated
    public static final EnumC2257nl A08 = null;

    @Deprecated
    public static final EnumC2257nl A09 = null;
    public static final EnumC2257nl A0A = null;
    public static final EnumC2257nl A0B = null;
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;

    public static String A01(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A04, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 57);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        A04 = new byte[]{-110, -113, -109, -111, -110, -98, -87, 123, 122, 122, -63, -66, -62, -64, -63, -51, -40, -86, -85, -87, -65, -68, -64, -66, -65, -53, -42, -86, -89, -89, -47, -50, -46, -48, -47, -35, -24, -67, -71, -71, -121, -124, -120, -122, -121, -109, -98, 116, 111, -72, -85, -87, -70, -59, -86, -65, -76, -89, -77, -81, -87};
    }

    static {
        A02();
        A06 = new EnumC2257nl(A01(0, 10, 17), 0, -1, 100, 1, 0);
        A07 = new EnumC2257nl(A01(10, 10, 64), 1, -1, AdConfig.DEFAULT_PING_V2_INTERVAL_NORMAL, 2, 1);
        A08 = new EnumC2257nl(A01(20, 10, 62), 2, -1, 300, 3, 2);
        A09 = new EnumC2257nl(A01(30, 10, 80), 3, -1, 400, 4, 3);
        A0A = new EnumC2257nl(A01(40, 9, 6), 4, -1, 50, 5, 4);
        A0B = new EnumC2257nl(A01(49, 12, 45), 5, -1, -1, 6, 5);
        A05 = A03();
    }

    public EnumC2257nl(String r3, int r4, int r5, int r6, int r7, int r8) {
        super(r3, r4);
        this.A03 = r5;
        this.A01 = r6;
        this.A02 = r7;
        this.A00 = r8;
    }

    @Nullable
    public static EnumC2257nl A00(int r5) {
        EnumC2257nl[] r4 = values();
        int r3 = r4.length;
        int r6 = 0;
    L3:
        if (r6 >= r3) goto L8;
        EnumC2257nl r7 = r4[r6];
        if (r7.A00 == r5) goto L6;
        r6 = r6 + 1;
        goto L3
    L6:
        return r7;
    L8:
        return null;
    }

    public static /* synthetic */ EnumC2257nl[] A03() {
        return new EnumC2257nl[]{A06, A07, A08, A09, A0A, A0B};
    }

    public final int A04() {
        return this.A01;
    }

    public final int A05() {
        return this.A02;
    }

    public final int A06() {
        return this.A03;
    }

    public static EnumC2257nl valueOf(String r3) {
        return (EnumC2257nl) Enum.valueOf(EnumC2257nl.class, r3);
    }

    public static EnumC2257nl[] values() {
        return (EnumC2257nl[]) A05.clone();
    }
}
