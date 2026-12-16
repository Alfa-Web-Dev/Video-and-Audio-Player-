package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import org.chromium.net.NetError;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.kX, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final enum EnumC2061kX extends Enum<EnumC2061kX> {
    public static byte[] A01;
    public static String[] A02;
    public static final /* synthetic */ EnumC2061kX[] A03 = null;
    public static final EnumC2061kX A04 = null;
    public static final EnumC2061kX A05 = null;
    public static final EnumC2061kX A06 = null;
    public final String A00;

    public static String A01(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A01, r4, r4 + r5);
        int r8 = 0;
    L3:
        int r3 = r7.length;
        if (A02[3].charAt(7) != 'N') goto L6;
        A02[4] = "tSWii36WTWypzTcQeixtwPDDv3BIvAiF";
        if (r8 >= r3) goto L11;
        r7[r8] = (byte) ((r7[r8] - r6) + NetError.ERR_HOST_RESOLVER_QUEUE_TOO_LARGE);
        r8 = r8 + 1;
        goto L3
    L11:
        return new String(r7);
    L6:
        throw new RuntimeException();
    }

    public static void A02() {
        A01 = new byte[]{-51, -47, -59, -53, -55, 11, -1, 16, 9, 19, 14, 25, 12, 7, 8, 18, 18, 22, 10, 16, 14, 65, 53, 70, 63, 73, 68, 10, -3, -8, -7, 3};
    }

    static {
        A02 = new String[]{"k9IbPcfog7a2vud71ZD1yiSptuKC", "7LgXLJxVBX0dpNGH2cpdo2FqGbwHr2dh", "LRipwKypnEKMqg6PamR7G8YuQckBwe", "JMyIsM6N3mQ5xBBSQQoIEfTakpln9APf", "n5EonvV2d0ynVphuWIfrU3PhJk0DBM6W", "TLMtZWSWcMyBHKhNGVy3rrDPFywR", "JEnYl3ig6b1G3QZnd7pVPdvbWtuLiuax", "SOFQxOre1ZQqrgpFIrPfi6IMKTKD0s"};
        A02();
        A04 = new EnumC2061kX(A01(0, 5, 13), 0, A01(16, 5, 50));
        A06 = new EnumC2061kX(A01(11, 5, 76), 1, A01(27, 5, 29));
        A05 = new EnumC2061kX(A01(5, 6, 71), 2, A01(21, 6, 93));
        A03 = A03();
    }

    public EnumC2061kX(String r3, int r4, String r5) {
        super(r3, r4);
        this.A00 = r5;
    }

    public static EnumC2061kX A00(String r5) {
        EnumC2061kX[] r4 = values();
        int r3 = r4.length;
        int r6 = 0;
    L3:
        if (r6 >= r3) goto L8;
        EnumC2061kX r7 = r4[r6];
        if (r7.A00.equals(r5) == true) goto L6;
        r6 = r6 + 1;
        goto L3
    L6:
        return r7;
    L8:
        return null;
    }

    public static /* synthetic */ EnumC2061kX[] A03() {
        return new EnumC2061kX[]{A04, A06, A05};
    }

    public static EnumC2061kX valueOf(String r3) {
        return (EnumC2061kX) Enum.valueOf(EnumC2061kX.class, r3);
    }

    public static EnumC2061kX[] values() {
        return (EnumC2061kX[]) A03.clone();
    }
}
