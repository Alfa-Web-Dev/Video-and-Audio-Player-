package com.facebook.ads.redexgen.X;

import android.text.Layout;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cF, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1554cF {
    public static byte[] A0J;
    public static String[] A0K;
    public float A00;
    public float A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public int A09;
    public int A0A;
    public int A0B;
    public Layout.Alignment A0C;
    public Layout.Alignment A0D;
    public C1543c4 A0E;
    public String A0F;
    public String A0G;
    public boolean A0H;
    public boolean A0I;

    public static String A01(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A0J, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 54);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        A0J = new byte[]{-14, 17, 19, 27, 23, 34, 31, 37, 30, 20, -48, 19, 31, 28, 31, 34, -48, 24, 17, 35, -48, 30, 31, 36, -48, 18, 21, 21, 30, -48, 20, 21, 22, 25, 30, 21, 20, -34, -36, 5, 4, 10, -74, -7, 5, 2, 5, 8, -74, -2, -9, 9, -74, 4, 5, 10, -74, -8, -5, -5, 4, -74, -6, -5, -4, -1, 4, -5, -6, -60};
    }

    static {
        A0K = new String[]{"GXKgEWfHvG7", "GqbyvuJGG2MKM5jnqtiNiJAasHHmqFT9", "lPYLPsU2I0JSxgwheh3ik", "2nmNY1piJTFydJJKWeHf6tV21yZ5RpcT", "tKePLQ4mCbBKoYGrN92L9PVA35GsWYPs", "TaDh8u46Xc3SRCZW6ZVVRJltgL2Rqqh0", "GuPetQpVTDou938KQIEGIzuV91PeTIB9", "q0urYbenhW9dsivG3Xt9PT50M1"};
        A02();
    }

    public C1554cF() {
        this.A07 = -1;
        this.A0B = -1;
        this.A03 = -1;
        this.A06 = -1;
        this.A05 = -1;
        this.A09 = -1;
        this.A08 = -1;
        this.A0A = -1;
        this.A01 = Float.MAX_VALUE;
    }

    private C1554cF A00(C1554cF r6, boolean r7) {
        if (r6 != null) goto L4;
    L74:
        return this;
    L4:
        if (this.A0I == true) goto L9;
        if (r6.A0I == false) goto L9;
        A0H(r6.A04);
    L9:
        if (this.A03 != (-1)) goto L12;
        this.A03 = r6.A03;
    L12:
        if (this.A06 != (-1)) goto L15;
        this.A06 = r6.A06;
    L15:
        if (this.A0F != null) goto L24;
        String r4 = r6.A0F;
        String[] r3 = A0K;
        String r5 = r3[6];
        String r8 = r3[4];
        if (r5.charAt(5) != r8.charAt(5)) goto L19;
        String[] r9 = A0K;
        r9[6] = "H02bgQyexS7m2mwUtl7srHYu2GQcRVBz";
        r9[4] = "qWjUuQaC8QKPF1WbUZaum7EfarEslz5x";
        if (r4 == null) goto L24;
        this.A0F = r6.A0F;
    L19:
        throw new RuntimeException();
    L24:
        if (this.A07 != (-1)) goto L27;
        this.A07 = r6.A07;
    L27:
        if (this.A0B != (-1)) goto L30;
        this.A0B = r6.A0B;
    L30:
        if (this.A08 != (-1)) goto L33;
        this.A08 = r6.A08;
    L33:
        if (this.A0D == null) goto L35;
    L37:
        Layout.Alignment r10 = this.A0C;
        if (A0K[3].charAt(25) == 'X') goto L77;
        String[] r11 = A0K;
        r11[1] = "oMN0xgON7O8lqyXK4VjfvoF3UpiUPahK";
        r11[5] = "q3LB8OC5KgSfBZrEoWF45g5YFqlpijDP";
        if (r10 != null) goto L47;
    L42:
        if (r6.A0C == null) goto L47;
        Layout.Alignment r12 = r6.A0C;
        String[] r13 = A0K;
        String r14 = r13[6];
        String r15 = r13[4];
        if (r14.charAt(5) == r15.charAt(5)) goto L76;
        String[] r16 = A0K;
        r16[1] = "NSnvIkmHdti12yejssrz870tQtOyVJqU";
        r16[5] = "fO7Ea2oIuriaEjFRqBPaK08SsWKXYggu";
        this.A0C = r12;
        goto L47
    L76:
        String[] r17 = A0K;
        r17[2] = "aaIbBUtoeVGzsBM3LY2OT";
        r17[0] = "OVs37zAMTGW";
        this.A0C = r12;
    L47:
        if (this.A0A != (-1)) goto L50;
        this.A0A = r6.A0A;
    L50:
        if (this.A05 != (-1)) goto L53;
        this.A05 = r6.A05;
        this.A00 = r6.A00;
    L53:
        if (this.A0E != null) goto L56;
        this.A0E = r6.A0E;
    L56:
        if (this.A01 != Float.MAX_VALUE) goto L58;
        this.A01 = r6.A01;
    L58:
        if (r7 == true) goto L60;
    L66:
        if (r7 == false) goto L74;
        if (this.A09 != (-1)) goto L74;
        if (r6.A09 == (-1)) goto L74;
        int r18 = r6.A09;
        String[] r19 = A0K;
        String r20 = r19[6];
        String r21 = r19[4];
        if (r20.charAt(5) == r21.charAt(5)) goto L75;
        this.A09 = r18;
        goto L74
    L75:
        String[] r22 = A0K;
        r22[2] = "oHDxiDeIhl30nkMDqvKjM";
        r22[0] = "kvUtUzE0aFy";
        this.A09 = r18;
        goto L74
    L60:
        if (this.A0H == true) goto L66;
        boolean r23 = r6.A0H;
        if (A0K[3].charAt(25) == 'X') goto L19;
        String[] r24 = A0K;
        r24[6] = "4ufxzQXQFD0Dbjwxm6uNuqygYv71Hn9D";
        r24[4] = "dwLOtQ5Gu2Va22WHl1mu8dmfNpbxO0AT";
        if (r23 == false) goto L66;
        A0G(r6.A02);
        goto L66
    L77:
        A0K[7] = "xxseb1ffWU1aVfvH0H";
        if (r10 != null) goto L47;
    L35:
        if (r6.A0D == null) goto L37;
        this.A0D = r6.A0D;
        goto L37
    }

    public final float A03() {
        return this.A00;
    }

    public final float A04() {
        return this.A01;
    }

    public final int A05() {
        if (this.A0H == false) goto L7;
        return this.A02;
    L7:
        throw new IllegalStateException(A01(0, 38, 122));
    }

    public final int A06() {
        if (this.A0I == false) goto L7;
        return this.A04;
    L7:
        throw new IllegalStateException(A01(38, 32, 96));
    }

    public final int A07() {
        return this.A05;
    }

    public final int A08() {
        return this.A08;
    }

    public final int A09() {
        return this.A09;
    }

    public final int A0A() {
        if (this.A03 == (-1)) goto L5;
    L7:
        int r3 = 0;
        if (this.A03 != 1) goto L15;
        int r4 = 1;
    L11:
        if (this.A06 != 1) goto L14;
        r3 = 2;
    L14:
        return r4 | r3;
    L15:
        r4 = 0;
        goto L11
    L5:
        if (this.A06 != (-1)) goto L7;
        return -1;
    }

    public final Layout.Alignment A0B() {
        return this.A0C;
    }

    public final Layout.Alignment A0C() {
        return this.A0D;
    }

    public final C1543c4 A0D() {
        return this.A0E;
    }

    public final C1554cF A0E(float r3) {
        this.A00 = r3;
        return this;
    }

    public final C1554cF A0F(float r3) {
        this.A01 = r3;
        return this;
    }

    public final C1554cF A0G(int r3) {
        this.A02 = r3;
        this.A0H = true;
        return this;
    }

    public final C1554cF A0H(int r3) {
        this.A04 = r3;
        this.A0I = true;
        return this;
    }

    public final C1554cF A0I(int r3) {
        this.A05 = r3;
        return this;
    }

    public final C1554cF A0J(int r3) {
        this.A08 = r3;
        return this;
    }

    public final C1554cF A0K(int r3) {
        this.A09 = r3;
        return this;
    }

    public final C1554cF A0L(Layout.Alignment r3) {
        this.A0C = r3;
        return this;
    }

    public final C1554cF A0M(Layout.Alignment r3) {
        this.A0D = r3;
        return this;
    }

    public final C1554cF A0N(C1543c4 r3) {
        this.A0E = r3;
        return this;
    }

    public final C1554cF A0O(C1554cF r3) {
        return A00(r3, true);
    }

    public final C1554cF A0P(String r3) {
        this.A0F = r3;
        return this;
    }

    public final C1554cF A0Q(String r3) {
        this.A0G = r3;
        return this;
    }

    public final C1554cF A0R(boolean r3) {
        this.A03 = r3 ? 1 : 0;
        return this;
    }

    public final C1554cF A0S(boolean r3) {
        this.A06 = r3 ? 1 : 0;
        return this;
    }

    public final C1554cF A0T(boolean r3) {
        this.A07 = r3 ? 1 : 0;
        return this;
    }

    public final C1554cF A0U(boolean r3) {
        this.A0A = r3 ? 1 : 0;
        return this;
    }

    public final C1554cF A0V(boolean r3) {
        this.A0B = r3 ? 1 : 0;
        return this;
    }

    public final String A0W() {
        return this.A0F;
    }

    public final String A0X() {
        return this.A0G;
    }

    public final boolean A0Y() {
        if (this.A0A != 1) goto L5;
        return true;
    L5:
        return false;
    }

    public final boolean A0Z() {
        return this.A0H;
    }

    public final boolean A0a() {
        return this.A0I;
    }

    public final boolean A0b() {
        if (this.A07 != 1) goto L5;
        return true;
    L5:
        return false;
    }

    public final boolean A0c() {
        if (this.A0B != 1) goto L5;
        return true;
    L5:
        return false;
    }
}
