package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.fJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final enum EnumC1742fJ extends Enum<EnumC1742fJ> {
    public static byte[] A01;
    public static String[] A02;
    public static final /* synthetic */ EnumC1742fJ[] A03 = null;
    public static final EnumC1742fJ A04 = null;
    public static final EnumC1742fJ A05 = null;
    public final String A00;

    public static String A01(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A01, r4, r4 + r5);
        int r7 = 0;
    L4:
        if (r7 >= r3.length) goto L11;
        int r8 = r3[r7] - r6;
        String[] r9 = A02;
        if (r9[2].charAt(20) != r9[6].charAt(20)) goto L8;
        A02[5] = "UwpbEbRNl9IMKeiJ6uSiSZky6ATbVFhh";
        r3[r7] = (byte) (r8 - 74);
        r7 = r7 + 1;
        goto L4
    L8:
        throw new RuntimeException();
    L11:
        return new String(r3);
    }

    public static void A02() {
        A01 = new byte[]{-9, 3, 2, 8, -7, 12, 8, 9, -11, 0, 19, -11, 4, 4, -68, -83, -77, -79, -53, -68, -69, -65, -64, -8, 4, 3, 9, -6, 13, 9, 10, -10, 1, -12, -10, 5, 5, 34, 19, 25, 23, 17, 34, 33, 37, 38};
    }

    static {
        A02 = new String[]{"v4tKPq3EceuOa5aRsmEiNo1tTprRM6C7", "qa", "1kYj9up9VehuFRcMC7DoHBWV3d6qFcAR", "n4EmHEljxnoAajVVWWaJOomXezwQRR5a", "Whp7rDnlG0MZIiYb9hz51Us4d", "ClcFd5qXD5uybBDL74sHW5rS4sS0N915", "9cSwTyNVqh919HIV87XGH350eC38CJiy", "s6hJEW9RZJJCohfrBHr3vXwOzcsb3wCa"};
        A02();
        A04 = new EnumC1742fJ(A01(0, 14, 106), 0, A01(23, 14, 75));
        A05 = new EnumC1742fJ(A01(14, 9, 34), 1, A01(37, 9, 104));
        A03 = A03();
    }

    public EnumC1742fJ(String r3, int r4, String r5) {
        super(r3, r4);
        this.A00 = r5;
    }

    public static EnumC1742fJ A00(String r3) {
        switch(r3.hashCode()) {
            case 883765328: goto L12;
            case 1434358835: goto L9;
            default: goto L4;
        };
    L4:
        byte r4 = -1;
    L5:
        switch(r4) {
            case 0: goto L15;
            default: goto L7;
        };
    L7:
        return A05;
    L15:
        return A04;
    L9:
        if (r3.equals(A01(23, 14, 75)) == false) goto L4;
        r4 = 0;
        goto L5
    L12:
        if (r3.equals(A01(37, 9, 104)) == false) goto L4;
        r4 = 1;
        goto L5
    }

    public static /* synthetic */ EnumC1742fJ[] A03() {
        return new EnumC1742fJ[]{A04, A05};
    }

    public static EnumC1742fJ valueOf(String r3) {
        return (EnumC1742fJ) Enum.valueOf(EnumC1742fJ.class, r3);
    }

    public static EnumC1742fJ[] values() {
        return (EnumC1742fJ[]) A03.clone();
    }
}
