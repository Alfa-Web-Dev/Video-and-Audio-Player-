package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.jM, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1988jM {
    public static byte[] A02;
    public static String[] A03;
    public final JK<AbstractC1980jE, C1986jK> A00;
    public final C1846h0<AbstractC1980jE> A01;

    public static String A01(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A02, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 71);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        A02 = new byte[]{-99, -59, -61, -60, 112, -64, -62, -65, -58, -71, -76, -75, 112, -74, -68, -79, -73, 112, -96, -94, -107, 112, -65, -62, 112, -96, -97, -93, -92};
    }

    static {
        A03 = new String[]{"WXpxlTya5H7kpLIT7UUfzIgXOYds4Vfk", "JVDNa5tAOP", "C1CZfaM4quGDjTOWU4x6KBGTC5pPu33J", "VymAVHyd", "K8p7KG0zsDoAf7GmBTiUCUpdPzk9iS4o", "MydLOSuorekD0WEADrXIrTB2aFx1Ufvf", "1zIVUT6Fxq52O6VZbnoN9TsXnO1jN3fj", "z9Q03TMU5lxkReREt3I6AE4mCa6N3G46"};
        A02();
    }

    public C1988jM() {
        this.A00 = new JK();
        this.A01 = new C1846h0();
    }

    private C1957ir A00(AbstractC1980jE r8, int r9) {
        int r4 = this.A00.A09(r8);
        if (r4 >= 0) goto L5;
        return null;
    L5:
        JK<AbstractC1980jE, C1986jK> r3 = this.A00;
        if (A03[5].charAt(20) == 'R') goto L38;
        A03[5] = "RHZyqyNxFTR6m1AGKtHrgUPkGPlMmpqW";
        C1986jK r5 = r3.A0C(r4);
        if (r5 == null) goto L36;
        int r6 = r5.A00 & r9;
        String[] r7 = A03;
        String r10 = r7[0];
        String r11 = r7[6];
        int r12 = r10.charAt(30);
        int index = r11.charAt(30);
        if (r12 == index) goto L31;
        if (r6 == 0) goto L36;
    L12:
        int r13 = r5.A00;
        int index2 = ~r9;
        r5.A00 = r13 & index2;
        if (r9 != 4) goto L24;
        C1957ir r14 = r5.A02;
    L15:
        int r15 = r5.A00;
        if (A03[5].charAt(20) == 'R') goto L21;
        String[] r16 = A03;
        r16[0] = "LDlhycQGZBtlD6IMRSONBH11SqKxQWfy";
        r16[6] = "DCgYh9gvbnrpKHe96mnmPCff01xTtOfJ";
        int index3 = r15 & 12;
        if (index3 != 0) goto L20;
    L19:
        this.A00.A0B(r4);
        C1986jK.A02(r5);
    L20:
        return r14;
    L21:
        String[] r17 = A03;
        r17[7] = "9mfdPnfY5V3FVy8Q2gQ6uDsmmOIXndsz";
        r17[2] = "ekMjHGebRREBiMI4gT56rHDvbCCByAvd";
        int index4 = r15 & 12;
        if (index4 != 0) goto L20;
    L24:
        String[] r18 = A03;
        String r19 = r18[7];
        String r20 = r18[2];
        int r21 = r19.charAt(19);
        int index5 = r20.charAt(19);
        if (r21 != index5) goto L27;
        String[] r22 = A03;
        r22[1] = "AZoo0ocwP6";
        r22[3] = "Mxzo3dXJ";
        if (r9 != 8) goto L35;
        r14 = r5.A01;
        goto L15
    L35:
        throw new IllegalArgumentException(A01(0, 29, 9));
    L27:
        throw new RuntimeException();
    L31:
        String[] r23 = A03;
        r23[0] = "nmlFinlgwywloeecjd6T2DESHLiwmDf9";
        r23[6] = "PTtZpiu630HNHwiWHX52cLnM9FmNSlfo";
        if (r6 != 0) goto L12;
    L36:
        return null;
    L38:
        throw new RuntimeException();
    }

    public final C1957ir A03(AbstractC1980jE r3) {
        return A00(r3, 8);
    }

    public final C1957ir A04(AbstractC1980jE r3) {
        return A00(r3, 4);
    }

    public final AbstractC1980jE A05(long r3) {
        return this.A01.A08(r3);
    }

    public final void A06() {
        this.A00.clear();
        this.A01.A09();
    }

    public final void A07() {
        C1986jK.A01();
    }

    public final void A08(long r3, AbstractC1980jE r4) {
        this.A01.A0B(r3, r4);
    }

    public final void A09(AbstractC1980jE r3) {
        C1986jK r4 = this.A00.get(r3);
        if (r4 != null) goto L5;
        r4 = C1986jK.A00();
        this.A00.put(r3, r4);
    L5:
        r4.A00 |= 1;
    }

    public final void A0A(AbstractC1980jE r3) {
        C1986jK r4 = this.A00.get(r3);
        if (r4 != null) goto L5;
        return;
    L5:
        r4.A00 &= -2;
    }

    public final void A0B(AbstractC1980jE r3) {
        int r4 = this.A01.A06() - 1;
    L3:
        if (r4 < 0) goto L7;
        if (r3 == this.A01.A07(r4)) goto L6;
        r4 = r4 - 1;
        goto L3
    L6:
        this.A01.A0A(r4);
    L7:
        C1986jK info = this.A00.remove(r3);
        if (info == null) goto L14;
        C1986jK.A02(info);
        return;
    }

    public final void A0C(AbstractC1980jE r3) {
        A0A(r3);
    }

    public final void A0D(AbstractC1980jE r3, C1957ir r4) {
        C1986jK r5 = this.A00.get(r3);
        if (r5 != null) goto L5;
        r5 = C1986jK.A00();
        this.A00.put(r3, r5);
    L5:
        r5.A00 |= 2;
        r5.A02 = r4;
    }

    public final void A0E(AbstractC1980jE r3, C1957ir r4) {
        C1986jK r5 = this.A00.get(r3);
        if (r5 != null) goto L5;
        r5 = C1986jK.A00();
        this.A00.put(r3, r5);
    L5:
        r5.A01 = r4;
        r5.A00 |= 8;
    }

    public final void A0F(AbstractC1980jE r3, C1957ir r4) {
        C1986jK r5 = this.A00.get(r3);
        if (r5 != null) goto L5;
        r5 = C1986jK.A00();
        this.A00.put(r3, r5);
    L5:
        r5.A02 = r4;
        r5.A00 |= 4;
    }

    public final void A0G(InterfaceC1987jL r9) {
        int r5 = this.A00.size() - 1;
    L3:
        if (r5 < 0) goto L30;
        AbstractC1980jE r4 = this.A00.A0A(r5);
        C1986jK r3 = this.A00.A0B(r5);
        if ((r3.A00 & 3) != 3) goto L8;
        r9.ALu(r4);
    L7:
        C1986jK.A02(r3);
        r5 = r5 - 1;
        goto L3
    L8:
        int index = r3.A00;
        if ((index & 1) == 0) goto L17;
        if (r3.A02 != null) goto L13;
        r9.ALu(r4);
        goto L7
    L13:
        C1957ir r7 = r3.A02;
        C1957ir r6 = r3.A01;
        if (A03[5].charAt(20) == 'R') goto L29;
        String[] r8 = A03;
        r8[1] = "fJVAe19tdP";
        r8[3] = "3fJsXDGb";
        r9.AIP(r4, r7, r6);
        goto L7
    L29:
        throw new RuntimeException();
    L17:
        if ((r3.A00 & 14) != 14) goto L20;
        r9.AIN(r4, r3.A02, r3.A01);
        goto L7
    L20:
        if ((r3.A00 & 12) != 12) goto L22;
        r9.AIR(r4, r3.A02, r3.A01);
        goto L7
    L22:
        int index2 = r3.A00;
        if ((index2 & 4) == 0) goto L25;
        r9.AIP(r4, r3.A02, null);
        goto L7
    L25:
        int index3 = r3.A00;
        if ((index3 & 8) == 0) goto L7;
        r9.AIN(r4, r3.A02, r3.A01);
        goto L7
    }

    public final boolean A0H(AbstractC1980jE r3) {
        C1986jK record = this.A00.get(r3);
        if (record != null) goto L5;
    L7:
        return false;
    L5:
        if ((record.A00 & 1) == 0) goto L7;
        return true;
    }

    public final boolean A0I(AbstractC1980jE r3) {
        C1986jK record = this.A00.get(r3);
        if (record != null) goto L5;
    L8:
        return false;
    L5:
        if ((record.A00 & 4) == 0) goto L8;
        return true;
    }
}
