package com.facebook.ads.redexgen.X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cN, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1562cN {
    public static byte[] A0I;
    public static String[] A0J;
    public float A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;

    @MetaExoPlayerCustomization
    public Layout.Alignment A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public Set<String> A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;

    public static String A01(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A0I, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 51);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        A0I = new byte[]{-127, -96, -94, -86, -90, -79, -82, -76, -83, -93, 95, -94, -82, -85, -82, -79, 95, -83, -82, -77, 95, -93, -92, -91, -88, -83, -92, -93, 109, -28, 13, 12, 18, -66, 1, 13, 10, 13, 16, -66, 12, 13, 18, -66, 2, 3, 4, 7, 12, 3, 2};
    }

    static {
        A0J = new String[]{"RQorwCVpGDE2pJLs6fDsbhosqFkaCNSL", "1dqAnV9IUi3ZrokLn9f9uYFqVrD2Uqrt", "Teu1d", "foOmel", "dYsIEKGYd6tZmSZIu", "vZdWwzWHyRc9WBRqATNoKQidpNFhza2n", "7Yllb", "XnK8mTLkR9xXDI5NOcsVSTlI"};
        A02();
    }

    public C1562cN() {
        String r3 = A01(0, 0, 30);
        this.A0B = r3;
        this.A0C = r3;
        this.A0E = Collections.emptySet();
        this.A0D = r3;
        this.A0A = null;
        this.A0H = false;
        this.A0G = false;
        this.A06 = -1;
        this.A08 = -1;
        this.A02 = -1;
        this.A05 = -1;
        this.A04 = -1;
        this.A09 = null;
        this.A07 = -1;
        this.A0F = false;
    }

    public static int A00(int r3, String r4, String r5, int r6) {
        if (r4.isEmpty() == false) goto L5;
    L6:
        return r3;
    L5:
        if (r3 == (-1)) goto L6;
        if (r4.equals(r5) == true) goto L10;
        return -1;
    L10:
        return r3 + r6;
    }

    public final float A03() {
        return this.A00;
    }

    public final int A04() {
        if (this.A0G == false) goto L7;
        return this.A01;
    L7:
        throw new IllegalStateException(A01(0, 29, 12));
    }

    public final int A05() {
        if (this.A0H == false) goto L7;
        return this.A03;
    L7:
        throw new IllegalStateException(A01(29, 22, 107));
    }

    public final int A06() {
        return this.A04;
    }

    public final int A07() {
        return this.A07;
    }

    public final int A08() {
        if (this.A02 == (-1)) goto L5;
    L7:
        int r5 = this.A02;
        int r4 = 0;
        String[] r3 = A0J;
        String r6 = r3[3];
        String r7 = r3[7];
        if (r6.length() == r7.length()) goto L19;
        String[] r8 = A0J;
        r8[3] = "7ZAyjm";
        r8[7] = "PKKZFpDzmhjAmIAnRRYXCYKP";
        if (r5 != 1) goto L17;
        int r9 = 1;
    L13:
        if (this.A05 != 1) goto L16;
        r4 = 2;
    L16:
        return r9 | r4;
    L17:
        r9 = 0;
        goto L13
    L19:
        throw new RuntimeException();
    L5:
        if (this.A05 != (-1)) goto L7;
        return -1;
    }

    public final int A09(String r5, String r6, Set<String> r7, String r8) {
        if (this.A0B.isEmpty() == true) goto L5;
    L16:
        int r3 = A00(A00(A00(0, this.A0B, r5, 1073741824), this.A0C, r6, 2), this.A0D, r8, 4);
        if (r3 != (-1)) goto L19;
    L20:
        String[] r4 = A0J;
        String r9 = r4[3];
        String r10 = r4[7];
        if (r9.length() == r10.length()) goto L24;
        String[] r11 = A0J;
        r11[3] = "NZJPXA";
        r11[7] = "E1sJXtYfVF2zzetQQA77oDOY";
        return 0;
    L24:
        String[] r12 = A0J;
        r12[6] = "sHcTn";
        r12[2] = "R4wpe";
        return 0;
    L19:
        if (r7.containsAll(this.A0E) == false) goto L20;
        return r3 + (this.A0E.size() * 4);
    L5:
        if (this.A0C.isEmpty() == false) goto L16;
        boolean r13 = this.A0E.isEmpty();
        String[] r14 = A0J;
        String r15 = r14[3];
        String r16 = r14[7];
        if (r15.length() == r16.length()) goto L15;
        String[] r17 = A0J;
        r17[3] = "oTECEB";
        r17[7] = "LXYF9D6SuzP0yEQqNzBSf7mL";
        if (r13 == false) goto L16;
        if (this.A0D.isEmpty() == false) goto L16;
        return TextUtils.isEmpty(r6) ? 1 : 0;
    L15:
        throw new RuntimeException();
    }

    public final C1562cN A0A(float r3) {
        this.A00 = r3;
        return this;
    }

    public final C1562cN A0B(int r3) {
        this.A01 = r3;
        this.A0G = true;
        return this;
    }

    public final C1562cN A0C(int r3) {
        this.A03 = r3;
        this.A0H = true;
        return this;
    }

    public final C1562cN A0D(int r3) {
        this.A04 = r3;
        return this;
    }

    public final C1562cN A0E(int r3) {
        this.A07 = r3;
        return this;
    }

    public final C1562cN A0F(String r3) {
        if (r3 != null) goto L6;
        String r4 = null;
    L4:
        this.A0A = r4;
        return this;
    L6:
        r4 = AbstractC1335Wu.A01(r3);
        goto L4
    }

    public final C1562cN A0G(boolean r3) {
        this.A02 = r3 ? 1 : 0;
        return this;
    }

    public final C1562cN A0H(boolean r3) {
        this.A0F = r3;
        return this;
    }

    public final C1562cN A0I(boolean r3) {
        this.A05 = r3 ? 1 : 0;
        return this;
    }

    public final C1562cN A0J(boolean r3) {
        this.A08 = r3 ? 1 : 0;
        return this;
    }

    public final String A0K() {
        return this.A0A;
    }

    public final void A0L(String r3) {
        this.A0B = r3;
    }

    public final void A0M(String r3) {
        this.A0C = r3;
    }

    public final void A0N(String r3) {
        this.A0D = r3;
    }

    public final void A0O(String[] r3) {
        this.A0E = new HashSet(Arrays.asList(r3));
    }

    public final boolean A0P() {
        return this.A0F;
    }

    public final boolean A0Q() {
        return this.A0G;
    }

    public final boolean A0R() {
        return this.A0H;
    }

    public final boolean A0S() {
        if (this.A06 != 1) goto L5;
        return true;
    L5:
        return false;
    }

    public final boolean A0T() {
        if (this.A08 != 1) goto L5;
        return true;
    L5:
        return false;
    }
}
