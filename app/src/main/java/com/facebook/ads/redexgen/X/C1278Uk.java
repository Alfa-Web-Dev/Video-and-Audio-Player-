package com.facebook.ads.redexgen.X;

import android.os.Bundle;
import com.facebook.ads.androidx.media3.common.ColorInfo;
import com.facebook.ads.androidx.media3.common.DrmInitData;
import com.facebook.ads.androidx.media3.common.Metadata;
import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import com.inmobi.media.core.config.models.AdConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Uk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1278Uk implements InterfaceC1018Jt {
    public static byte[] A0Z;
    public static String[] A0a;
    public static final InterfaceC1017Js<C1278Uk> A0b = null;
    public static final C1278Uk A0c = null;
    public static final String A0d = null;
    public static final String A0e = null;
    public static final String A0f = null;
    public static final String A0g = null;
    public static final String A0h = null;
    public static final String A0i = null;
    public static final String A0j = null;
    public static final String A0k = null;
    public static final String A0l = null;
    public static final String A0m = null;
    public static final String A0n = null;
    public static final String A0o = null;
    public static final String A0p = null;
    public static final String A0q = null;
    public static final String A0r = null;
    public static final String A0s = null;
    public static final String A0t = null;
    public static final String A0u = null;
    public static final String A0v = null;
    public static final String A0w = null;
    public static final String A0x = null;
    public static final String A0y = null;
    public static final String A0z = null;
    public static final String A10 = null;
    public static final String A11 = null;
    public static final String A12 = null;
    public static final String A13 = null;
    public static final String A14 = null;
    public static final String A15 = null;
    public static final String A16 = null;
    public static final String A17 = null;
    public static final String A18 = null;
    public int A00;
    public final float A01;
    public final float A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final int A06;
    public final int A07;
    public final int A08;
    public final int A09;
    public final int A0A;
    public final int A0B;
    public final int A0C;
    public final int A0D;
    public final int A0E;
    public final int A0F;
    public final int A0G;
    public final int A0H;
    public final int A0I;
    public final int A0J;
    public final int A0K;
    public final int A0L;
    public final long A0M;
    public final ColorInfo A0N;
    public final DrmInitData A0O;
    public final Metadata A0P;
    public final Object A0Q;
    public final String A0R;
    public final String A0S;
    public final String A0T;
    public final String A0U;
    public final String A0V;
    public final String A0W;
    public final List<byte[]> A0X;
    public final byte[] A0Y;

    public static /* synthetic */ C1278Uk A01(Bundle r3) {
        return A00(r3);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 2 out of bounds for length 2
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static <T> T A02(T r3, T r4) {
        if (r3 == null) goto L5;
        return r3;
    L5:
        return r4;
    }

    public static String A04(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A0Z, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 66);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A05() {
        A0Z = new byte[]{-58, -70, -26, -38, 21, -99, -58, -55, -60, -72, -53, 127, -10, -62, -56, -105, -117, -58, 25};
    }

    static {
        A0a = new String[]{"qGOchCJllOLBbt", "pUd3NyO4RtPx3Y", "Uuw8py", "d0u3F879rfvUz2Wi4yi0kJTujXANnPkU", "b5mXRkiQKj0CBYWrCQmO9pUTcSlmphfm", "UnyAxyvogaCmtv8YgLsWCT4CmFNsYN0R", "Q8MHHNxqvFcKyVKHaVBTDC3TQFoLF2Y", "EINMRxZAGwlX9VfBefivR2NAqOTbxPqw"};
        A05();
        A0c = new C1029Ke().A14();
        A0p = N1.A0h(0);
        A0r = N1.A0h(1);
        A0s = N1.A0h(2);
        A13 = N1.A0h(3);
        A0z = N1.A0h(4);
        A0e = N1.A0h(5);
        A0w = N1.A0h(6);
        A0g = N1.A0h(7);
        A0u = N1.A0h(8);
        A0i = N1.A0h(9);
        A11 = N1.A0h(10);
        A0t = N1.A0h(11);
        A0q = N1.A0h(12);
        A0k = N1.A0h(13);
        A15 = N1.A0h(14);
        A18 = N1.A0h(15);
        A0o = N1.A0h(16);
        A0n = N1.A0h(17);
        A10 = N1.A0h(18);
        A0x = N1.A0h(19);
        A0y = N1.A0h(20);
        A14 = N1.A0h(21);
        A0h = N1.A0h(22);
        A0f = N1.A0h(23);
        A12 = N1.A0h(24);
        A0v = N1.A0h(25);
        A0l = N1.A0h(26);
        A0m = N1.A0h(27);
        A0d = N1.A0h(28);
        A0j = N1.A0h(29);
        A16 = N1.A0h(30);
        A17 = N1.A0h(31);
        A0b = new C1279Ul();
    }

    @MetaExoPlayerCustomization
    public C1278Uk(C1029Ke r5) {
        this.A0T = C1029Ke.A0P(r5);
        this.A0U = C1029Ke.A0S(r5);
        if (C1339Wy.A03(XA.A14) == false) goto L35;
        this.A0V = N1.A0k(C1029Ke.A0T(r5));
    L5:
        this.A0H = C1029Ke.A0G(r5);
        this.A0E = C1029Ke.A0H(r5);
        this.A04 = C1029Ke.A0I(r5);
        this.A0D = C1029Ke.A0J(r5);
        if (this.A0D == (-1)) goto L34;
        int r3 = this.A0D;
    L8:
        this.A05 = r3;
        this.A0R = C1029Ke.A0U(r5);
        this.A0P = C1029Ke.A0N(r5);
        this.A0Q = C1029Ke.A0O(r5);
        this.A0S = C1029Ke.A0Q(r5);
        this.A0W = C1029Ke.A0R(r5);
        this.A0B = C1029Ke.A02(r5);
        if (C1029Ke.A0V(r5) != null) goto L33;
        List<byte[]> r4 = Collections.emptyList();
    L11:
        this.A0X = r4;
        this.A0O = C1029Ke.A0M(r5);
        this.A0M = C1029Ke.A0K(r5);
        this.A0L = C1029Ke.A03(r5);
        this.A0A = C1029Ke.A04(r5);
        this.A01 = C1029Ke.A00(r5);
        int r6 = 0;
        if (C1029Ke.A05(r5) != (-1)) goto L32;
        int r7 = 0;
    L14:
        this.A0F = r7;
        if (C1029Ke.A01(r5) != (-1.0f)) goto L31;
        float r8 = 1.0f;
    L17:
        this.A02 = r8;
        this.A0Y = C1029Ke.A0W(r5);
        this.A0I = C1029Ke.A06(r5);
        this.A0N = C1029Ke.A0L(r5);
        this.A06 = C1029Ke.A07(r5);
        this.A0G = C1029Ke.A08(r5);
        this.A0C = C1029Ke.A09(r5);
        if (C1029Ke.A0A(r5) != (-1)) goto L30;
        int r9 = 0;
    L20:
        this.A08 = r9;
        if (C1029Ke.A0B(r5) != (-1)) goto L29;
    L22:
        this.A09 = r6;
        this.A03 = C1029Ke.A0C(r5);
        this.A0J = C1029Ke.A0D(r5);
        this.A0K = C1029Ke.A0E(r5);
        if (C1029Ke.A0F(r5) == 0) goto L25;
    L28:
        this.A07 = C1029Ke.A0F(r5);
        return;
    L25:
        if (this.A0O == null) goto L28;
        this.A07 = 1;
        return;
    L29:
        r6 = C1029Ke.A0B(r5);
        goto L22
    L30:
        r9 = C1029Ke.A0A(r5);
        goto L20
    L31:
        r8 = C1029Ke.A01(r5);
        goto L17
    L32:
        r7 = C1029Ke.A05(r5);
        goto L14
    L33:
        r4 = C1029Ke.A0V(r5);
        goto L11
    L34:
        r3 = this.A04;
        goto L8
    L35:
        this.A0V = C1029Ke.A0T(r5);
        goto L5
    }

    public /* synthetic */ C1278Uk(C1029Ke r3, C1028Kd r4) {
        this(r3);
    }

    public static C1278Uk A00(Bundle r5) {
        C1029Ke r3 = new C1029Ke();
        C1068Lt.A02(r5);
        r3.A0y((String) A02(r5.getString(A0p), A0c.A0T)).A0z((String) A02(r5.getString(A0r), A0c.A0U)).A10((String) A02(r5.getString(A0s), A0c.A0V)).A0n(r5.getInt(A13, A0c.A0H)).A0k(r5.getInt(A0z, A0c.A0E)).A0a(r5.getInt(A0e, A0c.A04)).A0j(r5.getInt(A0w, A0c.A0D)).A0w((String) A02(r5.getString(A0g), A0c.A0R)).A0v((Metadata) A02((Metadata) r5.getParcelable(A0u), A0c.A0P)).A0x((String) A02(r5.getString(A0i), A0c.A0S)).A11((String) A02(r5.getString(A11), A0c.A0W)).A0h(r5.getInt(A0t, A0c.A0B));
        ArrayList r4 = new ArrayList();
        int r6 = 0;
    L3:
        byte[] r7 = r5.getByteArray(A03(r6));
        if (r7 == null) goto L5;
        r4.add(r7);
        r6 = r6 + 1;
        goto L3
    L5:
        r3.A12(r4).A0u((DrmInitData) r5.getParcelable(A0k)).A0s(r5.getLong(A15, A0c.A0M)).A0r(r5.getInt(A18, A0c.A0L)).A0f(r5.getInt(A0o, A0c.A0A)).A0X(r5.getFloat(A0n, A0c.A01)).A0l(r5.getInt(A10, A0c.A0F)).A0Y(r5.getFloat(A0x, A0c.A02)).A13(r5.getByteArray(A0y)).A0o(r5.getInt(A14, A0c.A0I));
        Bundle r8 = r5.getBundle(A0h);
        if (r8 == null) goto L8;
        r3.A0t((ColorInfo) ColorInfo.A08.A7F(r8));
    L8:
        r3.A0b(r5.getInt(A0f, A0c.A06)).A0m(r5.getInt(A12, A0c.A0G)).A0i(r5.getInt(A0v, A0c.A0C)).A0d(r5.getInt(A0l, A0c.A08)).A0e(r5.getInt(A0m, A0c.A09)).A0Z(r5.getInt(A0d, A0c.A03)).A0p(r5.getInt(A16, A0c.A0J)).A0q(r5.getInt(A17, A0c.A0K)).A0c(r5.getInt(A0j, A0c.A07));
        return r3.A14();
    }

    public static String A03(int r4) {
        return A0q + A04(18, 1, AdConfig.DEFAULT_PING_V2_INTERVAL_NORMAL) + Integer.toString(r4, 36);
    }

    public final int A06() {
        if (this.A0L != (-1)) goto L5;
        return -1;
    L5:
        if (this.A0A == (-1)) goto L8;
        int r3 = this.A0L;
        return this.A0A * r3;
    L8:
        return -1;
    }

    public final C1029Ke A07() {
        return new C1029Ke(this, null);
    }

    public final C1278Uk A08(int r3) {
        return A07().A0c(r3).A14();
    }

    @Deprecated
    public final C1278Uk A09(DrmInitData r3) {
        return A07().A0u(r3).A14();
    }

    public final boolean A0A(C1278Uk r5) {
        if (this.A0X.size() == r5.A0X.size()) goto L5;
        return false;
    L5:
        int r3 = 0;
    L6:
        int i3 = this.A0X.size();
        if (r3 >= i3) goto L12;
        if (Arrays.equals(this.A0X.get(r3), r5.A0X.get(r3)) == false) goto L10;
        r3 = r3 + 1;
        goto L6
    L10:
        return false;
    L12:
        return true;
    }

    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if (r8 == null) goto L13;
        Class<?> r4 = getClass();
        Class<?> r3 = r8.getClass();
        if (A0a[5].charAt(13) != 'v') goto L10;
        A0a[0] = "WiJMLVtL4v6aNZ";
        if (r4 != r3) goto L13;
        C1278Uk r9 = (C1278Uk) r8;
        if (this.A00 == 0) goto L22;
        if (r9.A00 == 0) goto L22;
        if (this.A00 == r9.A00) goto L22;
        return false;
    L22:
        if (this.A0H == r9.A0H) goto L24;
    L95:
        return false;
    L24:
        if (this.A0E != r9.A0E) goto L95;
        if (this.A04 != r9.A04) goto L95;
        if (this.A0D != r9.A0D) goto L95;
        if (this.A0B != r9.A0B) goto L95;
        if (this.A0M != r9.A0M) goto L95;
        if (this.A0L != r9.A0L) goto L95;
        if (this.A0A != r9.A0A) goto L95;
        if (this.A0F != r9.A0F) goto L95;
        if (this.A0I != r9.A0I) goto L95;
        if (this.A06 != r9.A06) goto L95;
        int r5 = this.A0G;
        int r6 = r9.A0G;
        if (A0a[0].length() != 14) goto L46;
        String[] r7 = A0a;
        r7[7] = "K0LYRLSwU7NMM9yboYBLZsFHSddrNPyN";
        r7[3] = "kiYQqIY5Z6IZhm1bKUxWd9sMtpD2XPJ6";
        if (r5 != r6) goto L95;
        if (this.A0C != r9.A0C) goto L95;
        if (this.A08 != r9.A08) goto L95;
        if (this.A09 != r9.A09) goto L95;
        if (this.A03 != r9.A03) goto L95;
        if (this.A0J != r9.A0J) goto L95;
        if (this.A0K != r9.A0K) goto L95;
        if (this.A07 != r9.A07) goto L95;
        if (Float.compare(this.A01, r9.A01) != 0) goto L95;
        if (Float.compare(this.A02, r9.A02) != 0) goto L95;
        boolean r10 = N1.A1E(this.A0T, r9.A0T);
        if (A0a[4].charAt(15) == 'r') goto L92;
        if (r10 == false) goto L95;
    L71:
        if (N1.A1E(this.A0U, r9.A0U) == false) goto L95;
        if (N1.A1E(this.A0R, r9.A0R) == false) goto L95;
        if (N1.A1E(this.A0S, r9.A0S) == false) goto L95;
        if (N1.A1E(this.A0W, r9.A0W) == false) goto L95;
        if (N1.A1E(this.A0V, r9.A0V) == false) goto L95;
        if (Arrays.equals(this.A0Y, r9.A0Y) == false) goto L95;
        if (N1.A1E(this.A0P, r9.A0P) == false) goto L95;
        if (N1.A1E(this.A0N, r9.A0N) == false) goto L95;
        if (N1.A1E(this.A0O, r9.A0O) == false) goto L95;
        boolean r11 = A0A(r9);
        if (A0a[5].charAt(13) != 'v') goto L91;
        A0a[4] = "PMnMLB3RijMqe0mrN2MtHWg0ymxPO1TR";
        if (r11 == false) goto L95;
        if (N1.A1E(this.A0Q, r9.A0Q) == false) goto L95;
        return true;
    L91:
        throw new RuntimeException();
    L92:
        A0a[2] = "NNi8GU";
        if (r10 == false) goto L95;
    L46:
        throw new RuntimeException();
    L10:
        throw new RuntimeException();
    L13:
        return false;
    }

    public final int hashCode() {
        if (this.A00 != 0) goto L36;
        int r3 = 17 * 31;
        int r5 = 0;
        if (this.A0T != null) goto L19;
        int result = 0;
    L7:
        int result2 = (r3 + result) * 31;
        if (this.A0U == null) goto L18;
        int r4 = this.A0U.hashCode();
    L10:
        int result3 = (result2 + r4) * 31;
        if (this.A0V != null) goto L17;
        int result4 = 0;
    L13:
        int r6 = ((result3 + result4) * 31) + this.A0H;
        int result5 = A0a[4].charAt(15);
        if (result5 != 114) goto L16;
        String[] r7 = A0a;
        r7[7] = "LfBnVfcTlPHc672IU0EnXXuiB26syPrL";
        r7[3] = "61MzOwjqlQTxYmHI5DyOS3ucNL30lPsY";
        int result6 = this.A0E;
        int result7 = ((((r6 * 31) + result6) * 31) + this.A04) * 31;
        int result8 = this.A0D;
        int result9 = (result7 + result8) * 31;
        if (this.A0R != null) goto L47;
        int r8 = 0;
    L23:
        int result10 = (result9 + r8) * 31;
        if (this.A0P != null) goto L46;
        int result11 = 0;
    L26:
        int r9 = (result10 + result11) * 31;
        if (this.A0Q != null) goto L42;
        int r10 = 0;
    L29:
        int r11 = (r9 + r10) * 31;
        if (this.A0S != null) goto L38;
        int result12 = 0;
    L32:
        int result13 = (r11 + result12) * 31;
        if (this.A0W != null) goto L37;
    L34:
        int result14 = this.A0B;
        int result15 = (((((result13 + r5) * 31) + result14) * 31) + ((int) this.A0M)) * 31;
        int result16 = this.A0L;
        int result17 = (((result15 + result16) * 31) + this.A0A) * 31;
        int result18 = Float.floatToIntBits(this.A01);
        int result19 = (((result17 + result18) * 31) + this.A0F) * 31;
        int result20 = Float.floatToIntBits(this.A02);
        int result21 = (((result19 + result20) * 31) + this.A0I) * 31;
        int result22 = this.A06;
        int result23 = (((result21 + result22) * 31) + this.A0G) * 31;
        int result24 = this.A0C;
        int result25 = (((result23 + result24) * 31) + this.A08) * 31;
        int result26 = this.A09;
        int result27 = (((result25 + result26) * 31) + this.A03) * 31;
        int result28 = this.A0J;
        int result29 = (((result27 + result28) * 31) + this.A0K) * 31;
        int result30 = this.A07;
        this.A00 = result29 + result30;
        goto L36
    L37:
        r5 = this.A0W.hashCode();
        goto L34
    L38:
        String r12 = this.A0S;
        String[] r13 = A0a;
        String r14 = r13[6];
        String r15 = r13[1];
        if (r14.length() == r15.length()) goto L41;
        A0a[0] = "7apyZvXCvACueh";
        result12 = r12.hashCode();
        goto L32
    L41:
        String[] r16 = A0a;
        r16[7] = "ljmIur39FAzt9rIRtwxCY5GdKCMDKPBc";
        r16[3] = "sEqqL8ExxOwTdDLDH3rJ6t3hqkihJP7S";
        result12 = r12.hashCode();
        goto L32
    L42:
        Object r17 = this.A0Q;
        String[] r18 = A0a;
        String r19 = r18[7];
        String r20 = r18[3];
        if (r19.charAt(29) == r20.charAt(29)) goto L45;
        String[] r21 = A0a;
        r21[6] = "deXu6sCVEC0OkQAtws66nesVSjVeMAK";
        r21[1] = "lGz0CcyxibEIyA";
        r10 = r17.hashCode();
        goto L29
    L45:
        A0a[0] = "chzPyWMpWUud59";
        r10 = r17.hashCode();
        goto L29
    L46:
        result11 = this.A0P.hashCode();
        goto L26
    L47:
        r8 = this.A0R.hashCode();
        goto L23
    L16:
        throw new RuntimeException();
    L17:
        result4 = this.A0V.hashCode();
        goto L13
    L18:
        r4 = 0;
        goto L10
    L19:
        result = this.A0T.hashCode();
    L36:
        return this.A00;
    }

    public final String toString() {
        StringBuilder r3 = new StringBuilder().append(A04(5, 7, 21)).append(this.A0T);
        String r4 = A04(0, 2, 88);
        return r3.append(r4).append(this.A0U).append(r4).append(this.A0S).append(r4).append(this.A0W).append(r4).append(this.A0R).append(r4).append(this.A05).append(r4).append(this.A0V).append(A04(2, 3, AdConfig.DEFAULT_PING_V2_INTERVAL_NORMAL)).append(this.A0L).append(r4).append(this.A0A).append(r4).append(this.A01).append(A04(14, 4, 41)).append(this.A06).append(r4).append(this.A0G).append(A04(12, 2, 87)).toString();
    }
}
