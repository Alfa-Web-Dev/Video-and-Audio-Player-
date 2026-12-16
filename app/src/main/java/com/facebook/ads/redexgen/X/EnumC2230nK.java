package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.nK, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public final enum EnumC2230nK extends Enum<EnumC2230nK> {
    public static byte[] A01;
    public static final C2232nM A02 = null;
    public static final /* synthetic */ InterfaceC05640p A03 = null;
    public static final /* synthetic */ EnumC2230nK[] A04 = null;
    public static final EnumC2230nK A05 = null;
    public static final EnumC2230nK A06 = null;
    public static final EnumC2230nK A07 = null;
    public static final EnumC2230nK A08 = null;
    public final String A00;

    public static String A01(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A01, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 22);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static InterfaceC05640p<EnumC2230nK> A02() {
        return A03;
    }

    public static void A03() {
        A01 = new byte[]{69, 70, 84, 78, 68, 88, 70, 87, 87, 88, 70, 67, 84, 55, 35, 50, 125, 113, 109, 112, 126, 103, 96, 96, 119, 118, 9, 14, 21, 8, 31, 5, 27, 10, 10, 5, 27, 30, 9, 60, 63, 45, 55, 61, 1, 63, 46, 46, 1, 63, 58, 45, 77, 89, 72, 67, 79, 115, 78, 64, 89, 94, 94, 73, 72, 64, 71, 92, 65, 86, 108, 82, 67, 67, 108, 82, 87, 64};
    }

    public static final /* synthetic */ EnumC2230nK[] A04() {
        return new EnumC2230nK[]{A07, A06, A05, A08};
    }

    public static EnumC2230nK valueOf(String r3) {
        return (EnumC2230nK) Enum.valueOf(EnumC2230nK.class, r3);
    }

    public static EnumC2230nK[] values() {
        return (EnumC2230nK[]) A04.clone();
    }

    static {
        A03();
        String r3 = A01(55, 10, 58);
        A07 = new EnumC2230nK(A01(16, 10, 36), 0, r3);
        String r4 = A01(52, 3, 63);
        A06 = new EnumC2230nK(A01(13, 3, 101), 1, r4);
        String r5 = A01(39, 13, 72);
        A05 = new EnumC2230nK(A01(0, 13, 17), 2, r5);
        String r6 = A01(65, 13, 37);
        A08 = new EnumC2230nK(A01(26, 13, 76), 3, r6);
        A04 = A04();
        A03 = C1p.A01(A04);
        A02 = new C2232nM(null);
    }

    public EnumC2230nK(String r3, int r4, String r5) {
        super(r3, r4);
        this.A00 = r5;
    }

    @JvmStatic
    public static final EnumC2230nK A00(String r3) {
        return A02.A02(r3);
    }

    public final String A05() {
        return this.A00;
    }
}
