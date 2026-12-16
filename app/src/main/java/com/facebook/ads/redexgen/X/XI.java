package com.facebook.ads.redexgen.X;

import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class XI {
    public static String[] A07;
    public static final Comparator<XH> A08 = null;
    public static final Comparator<XH> A09 = null;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public final int A04;
    public final ArrayList<XH> A05;
    public final XH[] A06;

    static {
        A07 = new String[]{"eK1JQiJIN", "vV", "sSfilxyfo", "oT", "N9RSq", "YS8BvvYoS54Hrsx90miFpeGa8wtBNGRO", "t44Dj4oKBKlsCViBWQ4CmoL2A0AbslZ5", "oGM1CKCB6Ar44OqcUMwlLlkp1pOqwa6K"};
        A08 = new XE();
        A09 = new XF();
    }

    public XI(int r3) {
        this.A04 = r3;
        this.A06 = new XH[5];
        this.A05 = new ArrayList();
        this.A00 = -1;
    }

    public static /* synthetic */ int A00(XH r3, XH r4) {
        return r3.A01 - r4.A01;
    }

    public static /* synthetic */ int A01(XH r3, XH r4) {
        return Float.compare(r3.A00, r4.A00);
    }

    private void A02() {
        if (this.A00 == 1) goto L6;
        Collections.sort(this.A05, A08);
        this.A00 = 1;
        return;
    }

    private void A03() {
        if (this.A00 == 0) goto L6;
        Collections.sort(this.A05, A09);
        this.A00 = 0;
        return;
    }

    private final void A04(int r7, float r8) {
        A02();
        if (this.A02 <= 0) goto L21;
        XH[] r3 = this.A06;
        int r4 = this.A02 - 1;
        this.A02 = r4;
        XH r5 = r3[r4];
    L5:
        int r6 = this.A01;
        int r9 = r6 + 1;
        if (A07[1].length() == 23) goto L24;
        String[] r10 = A07;
        r10[3] = "tx";
        r10[4] = "Cytbm";
        this.A01 = r9;
        r5.A01 = r6;
        r5.A02 = r7;
        r5.A00 = r8;
        this.A05.add(r5);
        this.A03 += r7;
    L9:
        if (this.A03 <= this.A04) goto L22;
        int excessWeight = this.A03 - this.A04;
        XH r11 = this.A05.get(0);
        if (r11.A02 <= excessWeight) goto L12;
        r11.A02 -= excessWeight;
        this.A03 -= excessWeight;
        goto L9
    L12:
        int r12 = this.A03 - r11.A02;
        if (A07[1].length() != 23) goto L14;
        this.A03 = r12;
        this.A05.remove(0);
        if (this.A02 >= 5) goto L9;
    L16:
        XH[] r13 = this.A06;
        int excessWeight2 = this.A02;
        this.A02 = excessWeight2 + 1;
        r13[excessWeight2] = r11;
        goto L9
    L14:
        A07[1] = "iK6rAqTjljbq1HGtDKPwExRBICI";
        this.A03 = r12;
        this.A05.remove(0);
        if (this.A02 >= 5) goto L9;
    L22:
        return;
    L24:
        throw new RuntimeException();
    L21:
        r5 = new XH(null);
        goto L5
    }

    public final float A05(float r6) {
        A03();
        float r4 = this.A03 * r6;
        int r3 = 0;
        int i3 = 0;
    L4:
        if (i3 >= this.A05.size()) goto L15;
        XH r5 = this.A05.get(i3);
        r3 = r3 + r5.A02;
        float desiredWeight = r3;
        if (desiredWeight >= r4) goto L7;
        i3 = i3 + 1;
        goto L4
    L7:
        float r7 = r5.A00;
        String[] r8 = A07;
        String r9 = r8[3];
        String r10 = r8[4];
        int accumulatedWeight = r9.length();
        if (accumulatedWeight == r10.length()) goto L13;
        A07[1] = "LM2kE3OEQiAHdQbzclDHHP2b570";
        return r7;
    L13:
        throw new RuntimeException();
    L15:
        if (this.A05.isEmpty() == false) goto L18;
        return Float.NaN;
    L18:
        float desiredWeight2 = this.A05.get(this.A05.size() - 1).A00;
        return desiredWeight2;
    }

    public final void A06() {
        this.A05.clear();
        this.A00 = -1;
        this.A01 = 0;
        this.A03 = 0;
    }

    @MetaExoPlayerCustomization
    public final void A07(int r7, float r8) {
        if (C1339Wy.A03(XA.A1n) == false) goto L6;
        A04(r7, r8);
        return;
    L6:
        A02();
        String[] r3 = A07;
        if (r3[7].charAt(9) == r3[5].charAt(9)) goto L35;
        String[] r4 = A07;
        r4[0] = "zkIkQE4vw";
        r4[2] = "ei2OspDjP";
        if (this.A02 <= 0) goto L32;
        XH[] r5 = this.A06;
        int r6 = this.A02 - 1;
        this.A02 = r6;
        XH oldestSample = r5[r6];
    L11:
        int r9 = this.A01;
        this.A01 = r9 + 1;
        oldestSample.A01 = r9;
        oldestSample.A02 = r7;
        oldestSample.A00 = r8;
        this.A05.add(oldestSample);
        this.A03 += r7;
    L12:
        int r10 = this.A03;
        int r11 = this.A04;
        String[] r12 = A07;
        if (r12[7].charAt(9) == r12[5].charAt(9)) goto L35;
        A07[6] = "F6YFYVlBgXERFPtKFV4lv1CICYcfTGVo";
        if (r10 <= r11) goto L33;
        ArrayList<XH> r13 = this.A05;
        String[] r14 = A07;
        if (r14[7].charAt(9) == r14[5].charAt(9)) goto L30;
        A07[6] = "hottrnPVG9ifpHTuxC4Tx7ebLUp6xEhD";
        if (r13.isEmpty() == true) goto L50;
    L20:
        int r15 = this.A03 - this.A04;
        XH r16 = this.A05.get(0);
        if (r16.A02 <= r15) goto L22;
        int r17 = r16.A02 - r15;
        String[] r18 = A07;
        String r19 = r18[3];
        String r20 = r18[4];
        int excessWeight = r19.length();
        if (excessWeight != r20.length()) goto L27;
        r16.A02 = r17;
        this.A03 -= r15;
        goto L12
    L27:
        String[] r21 = A07;
        r21[7] = "jmbvMYrVwuWvc1mE37VU2RasZNKbjjSR";
        r21[5] = "cSMwL11sz12qR2gtu26xKPWjKDn4UGBq";
        r16.A02 = r17;
        this.A03 -= r15;
        goto L12
    L22:
        int excessWeight2 = this.A03;
        this.A03 = excessWeight2 - r16.A02;
        this.A05.remove(0);
        int excessWeight3 = this.A02;
        if (excessWeight3 >= 5) goto L12;
        XH[] r22 = this.A06;
        int excessWeight4 = this.A02;
        this.A02 = excessWeight4 + 1;
        r22[excessWeight4] = r16;
        goto L12
    L50:
        return;
    L30:
        if (r13.isEmpty() == false) goto L20;
        return;
    L33:
        return;
    L32:
        oldestSample = new XH(null);
    L35:
        throw new RuntimeException();
    }
}
