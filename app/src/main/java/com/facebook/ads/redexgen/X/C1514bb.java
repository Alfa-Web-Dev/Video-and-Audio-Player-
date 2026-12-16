package com.facebook.ads.redexgen.X;

import android.graphics.Color;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1514bb {
    public static byte[] A0M;
    public static String[] A0N;
    public static final int A0O = 0;
    public static final int A0P = 0;
    public static final int A0Q = 0;
    public static final int[] A0R = null;
    public static final int[] A0S = null;
    public static final int[] A0T = null;
    public static final int[] A0U = null;
    public static final int[] A0V = null;
    public static final int[] A0W = null;
    public static final int[] A0X = null;
    public static final boolean[] A0Y = null;
    public int A00;
    public int A01;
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
    public int A0C;
    public int A0D;
    public int A0E;
    public int A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;
    public final SpannableStringBuilder A0K;
    public final List<SpannableString> A0L;

    public static String A03(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A0M, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 89);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A04() {
        A0M = new byte[]{-19, 6, -3, 16, 8, -3, -5, 12, -3, -4, -72, 2, 13, 11, 12, 1, -2, 1, -5, -7, 12, 1, 7, 6, -72, 14, -7, 4, 13, -3, -46, -72};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 18 out of bounds for length 18
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public final C1513ba A05() {
        if (A0H() == false) goto L6;
        return null;
    L6:
        SpannableStringBuilder r6 = new SpannableStringBuilder();
        int r3 = 0;
    L8:
        if (r3 >= this.A0L.size()) goto L10;
        r6.append(this.A0L.get(r3));
        r6.append('\n');
        r3 = r3 + 1;
        goto L8
    L10:
        r6.append(A02());
        switch(this.A07) {
            case 0: goto L15;
            case 1: goto L41;
            case 2: goto L14;
            case 3: goto L15;
            default: goto L13;
        };
    L14:
        Layout.Alignment r7 = Layout.Alignment.ALIGN_CENTER;
    L17:
        if (this.A0H == false) goto L46;
        float r11 = this.A05 / 99.0f;
        int r4 = this.A0D;
        String[] r5 = A0N;
        if (r5[6].length() == r5[4].length()) goto L44;
        A0N[3] = "XSEqDsrxmPYtiSwohhXeIwmwCtZ6B8mV";
        float r8 = r4 / 99.0f;
    L21:
        float r12 = (r11 * 0.9f) + 0.05f;
        float r9 = (0.9f * r8) + 0.05f;
        if ((this.A00 / 3) != 0) goto L38;
        int r10 = 0;
    L25:
        if ((this.A00 % 3) != 0) goto L34;
        int r13 = 0;
    L28:
        if (this.A0E == A0O) goto L32;
        boolean r14 = true;
    L31:
        return new C1513ba(r6, r7, r9, 0, r10, r12, r13, -3.4028235E38f, r14, this.A0E, this.A09);
    L32:
        r14 = false;
        goto L31
    L34:
        if ((this.A00 % 3) != 1) goto L36;
        r13 = 1;
        goto L28
    L36:
        r13 = 2;
        goto L28
    L38:
        if ((this.A00 / 3) != 1) goto L40;
        r10 = 1;
        goto L25
    L40:
        r10 = 2;
    L44:
        throw new RuntimeException();
    L46:
        float r15 = this.A05;
        if (A0N[7].charAt(13) == 't') goto L49;
        A0N[5] = "k21zHcXflW0U4JhufvFegY4pSXmn4QVf";
        r11 = r15 / 209.0f;
        r8 = this.A0D / 74.0f;
        goto L21
    L49:
        String[] r16 = A0N;
        r16[6] = "oGU0LgIASHma";
        r16[4] = "dS3mtnN1rWlWqNJqRoD6xdpzPUbm";
        r11 = r15 / 30.967285f;
        r8 = this.A0D / 2.1131198E-35f;
        goto L21
    L15:
        r7 = Layout.Alignment.ALIGN_NORMAL;
        goto L17
    L41:
        r7 = Layout.Alignment.ALIGN_OPPOSITE;
        String[] r17 = A0N;
        if (r17[2].charAt(26) != r17[0].charAt(26)) goto L44;
        String[] r18 = A0N;
        r18[2] = "gY2wVxa0145iB596FPo2BDWqtYYDpcKE";
        r18[0] = "igJbCG59JYSEJf0P44QU5S9yXPY6ig2p";
        goto L17
    L13:
        throw new IllegalArgumentException(A03(0, 32, 63) + this.A07);
    }

    static {
        A0N = new String[]{"ArNd5eFfRZBBWsuTOVj5CRKaXWYTk2BH", "BEFwit5856KS1", "sWOqBaFhx5HMLQa9Bqo230gF4aYqQzJy", "DJhnQv4i2rnTuSYSjfTShuEcyWa8rb5o", "CTsavOjyUFmVQYpprKq7uh86hk2X", "xVIRrqY9FWl1ASu3qmZC25YViKmcP7Gl", "fEGsdBhBDzJu", "TK872Kar81pWrXrBTqpL0M91e8VlYjUb"};
        A04();
        A0P = A01(2, 2, 2, 0);
        A0O = A01(0, 0, 0, 0);
        A0Q = A01(0, 0, 0, 3);
        A0V = new int[]{0, 0, 0, 0, 0, 2, 0};
        A0W = new int[]{0, 0, 0, 0, 0, 0, 2};
        A0X = new int[]{3, 3, 3, 3, 3, 3, 1};
        A0Y = new boolean[]{false, false, false, true, true, true, false};
        A0U = new int[]{A0O, A0Q, A0O, A0O, A0Q, A0O, A0O};
        A0T = new int[]{0, 1, 2, 3, 4, 3, 4};
        A0S = new int[]{0, 0, 0, 0, 0, 3, 3};
        A0R = new int[]{A0O, A0O, A0O, A0O, A0O, A0Q, A0Q};
    }

    public C1514bb() {
        this.A0L = new ArrayList();
        this.A0K = new SpannableStringBuilder();
        A08();
    }

    public static int A00(int r3, int r4, int r5) {
        return A01(r3, r4, r5, 0);
    }

    public static int A01(int r5, int r6, int r7, int r8) {
        int r4 = 0;
        AbstractC1062Ln.A00(r5, 0, 4);
        AbstractC1062Ln.A00(r6, 0, 4);
        AbstractC1062Ln.A00(r7, 0, 4);
        AbstractC1062Ln.A00(r8, 0, 4);
        switch(r8) {
            case 0: goto L18;
            case 1: goto L18;
            case 2: goto L17;
            case 3: goto L16;
            default: goto L4;
        };
    L4:
        int r3 = 255;
    L6:
        if (r5 <= 1) goto L15;
        int alpha = 255;
    L8:
        if (r6 <= 1) goto L14;
        int r9 = 255;
    L10:
        if (r7 <= 1) goto L13;
        r4 = 255;
    L13:
        return Color.argb(r3, alpha, r9, r4);
    L14:
        r9 = 0;
        goto L10
    L15:
        alpha = 0;
        goto L8
    L16:
        r3 = 0;
        goto L6
    L17:
        r3 = 127;
        goto L6
    L18:
        r3 = 255;
        goto L6
    }

    private final SpannableString A02() {
        SpannableStringBuilder r3 = new SpannableStringBuilder(this.A0K);
        int r4 = r3.length();
        if (r4 <= 0) goto L17;
        if (this.A06 == (-1)) goto L8;
        r3.setSpan(new StyleSpan(2), this.A06, r4, 33);
    L8:
        if (this.A0C == (-1)) goto L11;
        r3.setSpan(new UnderlineSpan(), this.A0C, r4, 33);
    L11:
        if (this.A04 == (-1)) goto L14;
        r3.setSpan(new ForegroundColorSpan(this.A03), this.A04, r4, 33);
    L14:
        if (this.A02 == (-1)) goto L17;
        r3.setSpan(new BackgroundColorSpan(this.A01), this.A02, r4, 33);
    L17:
        return new SpannableString(r3);
    }

    public final void A06() {
        int r3 = this.A0K.length();
        if (r3 <= 0) goto L6;
        int length = r3 - 1;
        this.A0K.delete(length, r3);
        return;
    }

    public final void A07() {
        this.A0L.clear();
        this.A0K.clear();
        this.A06 = -1;
        this.A0C = -1;
        this.A04 = -1;
        this.A02 = -1;
        this.A0A = 0;
    }

    public final void A08() {
        A07();
        this.A0G = false;
        this.A0J = false;
        this.A09 = 4;
        this.A0H = false;
        this.A0D = 0;
        this.A05 = 0;
        this.A00 = 0;
        this.A0B = 15;
        this.A0I = true;
        this.A07 = 0;
        this.A0F = 0;
        this.A08 = 0;
        this.A0E = A0O;
        this.A03 = A0P;
        this.A01 = A0O;
    }

    public final void A09(char r7) {
        if (r7 != '\n') goto L27;
        this.A0L.add(A02());
        this.A0K.clear();
        if (this.A06 == (-1)) goto L7;
        this.A06 = 0;
    L7:
        int r5 = this.A0C;
        if (A0N[5].charAt(21) == 'A') goto L26;
        String[] r3 = A0N;
        r3[2] = "yiMP5uMgRhWf0DhXWWpw71X57ZY0bktO";
        r3[0] = "Vb811ABrn5MKph1zfNz3zyooE6YLHKmU";
        if (r5 == (-1)) goto L13;
        this.A0C = 0;
    L13:
        if (this.A04 == (-1)) goto L16;
        this.A04 = 0;
    L16:
        if (this.A02 == (-1)) goto L19;
        this.A02 = 0;
    L19:
        if (this.A0I == false) goto L23;
        if (this.A0L.size() < this.A0B) goto L23;
    L24:
        this.A0L.remove(0);
    L23:
        if (this.A0L.size() >= 15) goto L24;
        return;
    L26:
        throw new RuntimeException();
    L27:
        this.A0K.append(r7);
    }

    public final void A0A(int r3, int r4) {
        if (this.A0A == r3) goto L5;
        A09('\n');
    L5:
        this.A0A = r3;
    }

    public final void A0B(int r7, int r8, int r9) {
        if (this.A04 == (-1)) goto L8;
        if (this.A03 == r7) goto L8;
        this.A0K.setSpan(new ForegroundColorSpan(this.A03), this.A04, this.A0K.length(), 33);
    L8:
        if (r7 == A0P) goto L13;
        int r5 = this.A0K.length();
        String[] r3 = A0N;
        String r4 = r3[6];
        String r6 = r3[4];
        if (r4.length() == r6.length()) goto L22;
        A0N[3] = "0Vb0MNxPa5nWYYVLmQvHqg2UywhwN7LO";
        this.A04 = r5;
        this.A03 = r7;
        goto L13
    L22:
        throw new RuntimeException();
    L13:
        if (this.A02 == (-1)) goto L18;
        if (this.A01 == r8) goto L18;
        this.A0K.setSpan(new BackgroundColorSpan(this.A01), this.A02, this.A0K.length(), 33);
    L18:
        if (r8 == A0O) goto L23;
        this.A02 = this.A0K.length();
        this.A01 = r8;
        return;
    }

    public final void A0C(int r7, int r8, int r9, boolean r10, boolean r11, int r12, int r13) {
        if (this.A06 == (-1)) goto L13;
        if (r10 == true) goto L7;
        this.A0K.setSpan(new StyleSpan(2), this.A06, this.A0K.length(), 33);
        this.A06 = -1;
    L7:
        if (this.A0C == (-1)) goto L11;
        if (r11 == true) goto L15;
        this.A0K.setSpan(new UnderlineSpan(), this.A0C, this.A0K.length(), 33);
        this.A0C = -1;
        return;
    L15:
        return;
    L11:
        if (r11 == false) goto L16;
        this.A0C = this.A0K.length();
        return;
    L16:
        return;
    L13:
        if (r10 == false) goto L7;
        this.A06 = this.A0K.length();
        goto L7
    }

    public final void A0D(int r3, int r4, boolean r5, int r6, int r7, int r8, int r9) {
        this.A0E = r3;
        this.A07 = r9;
    }

    public final void A0E(boolean r3) {
        this.A0J = r3;
    }

    public final void A0F(boolean r12, boolean r13, boolean r14, int r15, boolean r16, int r17, int r18, int r19, int r20, int r21, int r22, int r23) {
        this.A0G = true;
        this.A0J = r12;
        this.A0I = r13;
        this.A09 = r15;
        this.A0H = r16;
        this.A0D = r17;
        this.A05 = r18;
        this.A00 = r21;
        if (this.A0B == (r19 + 1)) goto L12;
        this.A0B = r19 + 1;
    L5:
        if (r13 == false) goto L9;
        if (this.A0L.size() < this.A0B) goto L9;
    L10:
        this.A0L.remove(0);
    L9:
        if (this.A0L.size() >= 15) goto L10;
    L12:
        if (r22 == 0) goto L17;
        if (this.A0F == r22) goto L17;
        this.A0F = r22;
        int r3 = r22 - 1;
        A0D(A0U[r3], A0Q, A0Y[r3], 0, A0W[r3], A0X[r3], A0V[r3]);
    L17:
        if (r23 != 0) goto L19;
        return;
    L19:
        if (this.A08 == r23) goto L26;
        this.A08 = r23;
        int r4 = r23 - 1;
        A0C(0, 1, 1, false, false, A0S[r4], A0T[r4]);
        A0B(A0P, A0R[r4], A0O);
        return;
    }

    public final boolean A0G() {
        return this.A0G;
    }

    public final boolean A0H() {
        if (A0G() == true) goto L5;
    L8:
        return true;
    L5:
        if (this.A0L.isEmpty() == true) goto L7;
    L10:
        return false;
    L7:
        if (this.A0K.length() != 0) goto L10;
        goto L8
    }

    public final boolean A0I() {
        return this.A0J;
    }
}
