package com.facebook.ads.redexgen.X;

import android.os.Bundle;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ux, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1290Ux implements InterfaceC1018Jt {
    public static String[] A06;
    public static final C1290Ux A07 = null;
    public static final InterfaceC1017Js<C1290Ux> A08 = null;
    public static final String A09 = null;
    public static final String A0A = null;
    public static final String A0B = null;
    public static final String A0C = null;
    public static final String A0D = null;
    public C1013Jo A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final int A05;

    static {
        A06 = new String[]{"RzYfNoMYcraHdY97o72y5SaeihK1Ztvv", "vjYG0c31y56prRel8vYk8Bpak1PocMUh", "dfxmatFiNvP9hSuL3LPmUKiC9gG3nQht", "JTv6rEt7nFdMJkwWS0x5u0IiQaF5ze30", "vmQpx5ObQbEZCmEzbP9elPWMJRFmrKCr", "uNbuNYUsV0K9GgwPFq3yj1D7AAPzTxzO", "9HMy9JZguRbTXmE2huzWeI0Wqqj6RWZB", "emZZOWdTIcdM1EwrEwZ0sIkDdyRItzd8"};
        A07 = new C1014Jp().A05();
        A0A = N1.A0h(0);
        A0B = N1.A0h(1);
        A0D = N1.A0h(2);
        A09 = N1.A0h(3);
        A0C = N1.A0h(4);
        A08 = new VC();
    }

    public C1290Ux(int r3, int r4, int r5, int r6, int r7) {
        this.A02 = r3;
        this.A03 = r4;
        this.A05 = r5;
        this.A01 = r6;
        this.A04 = r7;
    }

    public /* synthetic */ C1290Ux(int r3, int r4, int r5, int r6, int r7, C1010Jl r8) {
        this(r3, r4, r5, r6, r7);
    }

    public static /* synthetic */ C1290Ux A00(Bundle r5) {
        C1014Jp r3 = new C1014Jp();
        if (r5.containsKey(A0A) == false) goto L5;
        r3.A01(r5.getInt(A0A));
    L5:
        String r4 = A0B;
        String[] r6 = A06;
        String r7 = r6[2];
        String r8 = r6[5];
        if (r7.charAt(11) != r8.charAt(11)) goto L8;
        A06[0] = "BDJMlDo374UketnZHhjsaAQuXMvBfL8j";
        if (r5.containsKey(r4) == false) goto L13;
        r3.A02(r5.getInt(A0B));
    L13:
        if (r5.containsKey(A0D) == false) goto L15;
        r3.A04(r5.getInt(A0D));
    L15:
        boolean r9 = r5.containsKey(A09);
        if (A06[6].charAt(30) != 'Z') goto L18;
        A06[0] = "RtwsZfQG04lSbZehVoP0W9xyBqJj0Gzk";
        if (r9 == false) goto L24;
        int r10 = r5.getInt(A09);
        String[] r11 = A06;
        String r12 = r11[2];
        String r13 = r11[5];
        if (r12.charAt(11) == r13.charAt(11)) goto L34;
        String[] r14 = A06;
        r14[3] = "mEYys3L0sWZXkXwakusUkC67cz3yqHmi";
        r14[7] = "5jsJzopOJGGKQawYRLOazGcM1zbZBInC";
        r3.A00(r10);
        goto L24
    L34:
        String[] r15 = A06;
        r15[3] = "1r5tQTpbk4HuOkw9sEh6hX3jRMRONPTe";
        r15[7] = "ioWFQBHJAMsirtwz30BvtnrZgqC6cgbZ";
        r3.A00(r10);
    L24:
        String r16 = A0C;
        String[] r17 = A06;
        String r18 = r17[3];
        String r19 = r17[7];
        if (r18.charAt(14) != r19.charAt(14)) goto L27;
        A06[0] = "w4sI9LL672mUB7xVTEYvGR6ZeBZDPBEE";
        if (r5.containsKey(r16) == false) goto L30;
    L28:
        r3.A03(r5.getInt(A0C));
    L30:
        return r3.A05();
    L27:
        if (r5.containsKey(r16) == false) goto L30;
    L18:
        throw new RuntimeException();
    L8:
        throw new RuntimeException();
    }

    public final C1013Jo A01() {
        if (this.A00 != null) goto L6;
        this.A00 = new C1013Jo(this, null);
    L6:
        return this.A00;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L9:
        return false;
    L8:
        if (getClass() != r5.getClass()) goto L9;
        C1290Ux r6 = (C1290Ux) r5;
        if (this.A02 == r6.A02) goto L13;
    L21:
        return false;
    L13:
        if (this.A03 != r6.A03) goto L21;
        if (this.A05 != r6.A05) goto L21;
        if (this.A01 != r6.A01) goto L21;
        if (this.A04 != r6.A04) goto L21;
        return true;
    }

    public final int hashCode() {
        int result = this.A02;
        int result2 = ((((17 * 31) + result) * 31) + this.A03) * 31;
        int result3 = this.A05;
        int result4 = (((result2 + result3) * 31) + this.A01) * 31;
        int result5 = this.A04;
        return result4 + result5;
    }
}
