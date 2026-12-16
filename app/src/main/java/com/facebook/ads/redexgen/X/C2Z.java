package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.2Z, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public final enum C2Z extends Enum<C2Z> {
    public static byte[] A00;
    public static final /* synthetic */ InterfaceC05640p A01 = null;
    public static final /* synthetic */ C2Z[] A02 = null;
    public static final C2Z A03 = null;
    public static final C2Z A04 = null;
    public static final C2Z A05 = null;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 49);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A00 = new byte[]{-54, -45, -39, -54, -41, -38, -19, -34, -23, -15, -20, -32, -35, -16, -31};
    }

    public static final /* synthetic */ C2Z[] A02() {
        return new C2Z[]{A03, A05, A04};
    }

    public static C2Z valueOf(String r3) {
        return (C2Z) Enum.valueOf(C2Z.class, r3);
    }

    public static C2Z[] values() {
        return (C2Z[]) A02.clone();
    }

    static {
        A01();
        A03 = new C2Z(A00(0, 5, 84), 0);
        A05 = new C2Z(A00(9, 6, 107), 1);
        A04 = new C2Z(A00(5, 4, 100), 2);
        A02 = A02();
        A01 = C1p.A01(A02);
    }

    public C2Z(String r3, int r4) {
        super(r3, r4);
    }
}
