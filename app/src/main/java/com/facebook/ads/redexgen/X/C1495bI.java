package com.facebook.ads.redexgen.X;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bI, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1495bI {
    public static String[] A05;
    public int A00;
    public int A01;
    public boolean A02;
    public final C1084Mk A03;
    public final C1496bJ A04;

    static {
        A05 = new String[]{"7HPX5QbBl7E5EbUQPcKmEzjWCG4LrmwT", "ygyGCkLJvoZBhmle1B6JVDDau9ImKpku", "DHdl1NsMKs5M8l", "rSeDRL8ka", "MxStOy49MCB4pDgnTOrwxDHe8KkSLg5r", "7C69duVQ4AUme6rB11qfzHoDidqUT7yE", "uwct2hFMWSb4Fkjvm", "vR4EpVshYRBKG4fumVmPB58VuXbddHmx"};
    }

    public C1495bI() {
        this.A04 = new C1496bJ();
        this.A03 = new C1084Mk(new byte[65025], 0);
        this.A00 = -1;
    }

    private int A00(int r5) {
        this.A01 = 0;
        int r3 = 0;
    L3:
        int r4 = this.A01 + r5;
        int size = this.A04.A02;
        if (r4 >= size) goto L7;
        int[] r6 = this.A04.A09;
        int r7 = this.A01;
        int size2 = r7 + 1;
        this.A01 = size2;
        int segmentLength = r6[r7 + r5];
        r3 = r3 + segmentLength;
        if (segmentLength == 255) goto L3;
    L7:
        return r3;
    }

    public final C1084Mk A01() {
        return this.A03;
    }

    public final C1496bJ A02() {
        return this.A04;
    }

    public final void A03() {
        this.A04.A02();
        this.A03.A0d(0);
        this.A00 = -1;
        this.A02 = false;
    }

    public final void A04() {
        if (this.A03.A0l().length != 65025) goto L5;
        return;
    L5:
        this.A03.A0j(Arrays.copyOf(this.A03.A0l(), Math.max(65025, this.A03.A0A())), this.A03.A0A());
    }

    public final boolean A05(Q3 r7) throws IOException {
        if (r7 == null) goto L48;
        boolean r3 = true;
    L5:
        AbstractC1062Ln.A08(r3);
        if (this.A02 == false) goto L8;
        this.A02 = false;
        this.A03.A0d(0);
    L8:
        boolean r5 = this.A02;
        String[] r4 = A05;
        if (r4[1].charAt(21) != r4[4].charAt(21)) goto L11;
        A05[2] = "bWktL1Cb6EOJU2";
        if (r5 == true) goto L49;
        if (this.A00 >= 0) goto L34;
        boolean r6 = this.A04.A03(r7);
        String[] r8 = A05;
        if (r8[5].charAt(27) == r8[0].charAt(27)) goto L23;
        A05[2] = "dPJCyuH";
        if (r6 == false) goto L22;
    L21:
        if (this.A04.A05(r7, true) == false) goto L22;
        int segmentIndex = 0;
        int r9 = this.A04.A01;
        if ((this.A04.A04 & 1) != 1) goto L31;
        if (this.A03.A0A() != 0) goto L31;
        r9 = r9 + A00(0);
        segmentIndex = 0 + this.A01;
    L31:
        if (AbstractC1387Yx.A02(r7, r9) == false) goto L32;
        this.A00 = segmentIndex;
        goto L34
    L32:
        return false;
    L22:
        return false;
    L23:
        if (r6 == false) goto L22;
    L34:
        int r10 = A00(this.A00);
        int size = this.A00 + this.A01;
        if (r10 <= 0) goto L44;
        this.A03.A0c(this.A03.A0A() + r10);
        if (AbstractC1387Yx.A03(r7, this.A03.A0l(), this.A03.A0A(), r10) == false) goto L38;
        this.A03.A0e(this.A03.A0A() + r10);
        if (this.A04.A09[size - 1] == 255) goto L47;
        boolean r11 = true;
    L42:
        this.A02 = r11;
        goto L44
    L47:
        r11 = false;
        goto L42
    L38:
        return false;
    L44:
        if (size != this.A04.A02) goto L46;
        size = -1;
    L46:
        this.A00 = size;
        goto L8
    L49:
        return true;
    L11:
        throw new RuntimeException();
    L48:
        r3 = false;
        goto L5
    }
}
