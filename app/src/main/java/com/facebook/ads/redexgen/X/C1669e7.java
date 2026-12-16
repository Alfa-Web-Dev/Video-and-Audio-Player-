package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.e7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1669e7 {
    public static byte[] A0V;
    public static String[] A0W;
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final int A06;
    public final int A07;
    public final int A08;
    public final int A09;
    public final long A0A;
    public final long A0B;
    public final long A0C;
    public final long A0D;
    public final long A0E;
    public final long A0F;
    public final C1667e5 A0G;
    public final C1668e6 A0H;
    public final String A0I;
    public final String A0J;
    public final String A0K;
    public final String A0L;
    public final String A0M;
    public final String A0N;
    public final String A0O;
    public final Map<String, String> A0P;
    public final boolean A0Q;
    public final boolean A0R;
    public final boolean A0S;
    public final boolean A0T;
    public final boolean A0U;

    public static String A00(int r4, int r5, int r6) {
        byte[] r7 = Arrays.copyOfRange(A0V, r4, r4 + r5);
        int r8 = 0;
    L4:
        if (r8 >= r7.length) goto L11;
        byte r3 = (byte) ((r7[r8] ^ r6) ^ 14);
        if (A0W[4].charAt(1) != 'F') goto L8;
        A0W[4] = "AFp2eXAuxRsvaGoV4w54vO9wfi1ysfK0";
        r7[r8] = r3;
        r8 = r8 + 1;
        goto L4
    L8:
        throw new RuntimeException();
    L11:
        return new String(r7);
    }

    public static void A01() {
        A0V = new byte[]{115, 127};
    }

    static {
        A0W = new String[]{"CNW8uQwJK", "6Hk6Q2vWLsdusv9B44NMGeheYytPD5NJ", "6E8NDelRXI5gw1kg3KUx4q3ivzTvhhTL", "ZjydJJ6bPML2iabWeztXE7Wx", "GFiGlJkqxkVd1xCWEJa2gUKMyWl5cPPd", "vTfColNhMTcD9KiBdKSfst9tt8SccEWm", "wjZWolD5xHVGDgAyEauoDZuBzrtHhQqJ", "EptiUqty2vHcl9g"};
        A01();
    }

    public C1669e7() {
        C1668e6 r17 = new C1668e6();
        C1667e5 r30 = C1667e5.A02;
        this(A00(0, 0, 40), -1, false, -1, -1, -1, -1, false, false, -1, -1, r17, false, -1, -1, -1, -1, -1, null, -1, null, null, r30, -1, false, A00(0, 0, 40), A00(0, 0, 40), A00(0, 0, 40), null, -1, -1);
    }

    public C1669e7(C1669e7 r3) {
        this(r3, r3.A0M);
    }

    public C1669e7(C1669e7 r56, String r57) {
        this(r56.A0L, r56.A0A, r56.A0S, r56.A08, r56.A07, r56.A00, r56.A09, r56.A0U, r56.A0R, r56.A05, r56.A0C, r56.A0H, r56.A0T, r56.A06, r56.A02, r56.A0E, r56.A0B, r56.A01, r56.A0P, r56.A04, r56.A0J, r56.A0I, r56.A0G, r56.A03, r56.A0Q, r56.A0N, r56.A0K, r56.A0O, r57, -1, -1);
    }

    public C1669e7(String r5, long r6, boolean r8, int r9, int r10, int r11, int r12, boolean r13, boolean r14, int r15, long r16, C1668e6 r18, boolean r19, int r20, int r21, long r22, long r24, int r26, Map<String, String> r27, int r28, String r29, String r30, C1667e5 r31, int r32, boolean r33, String r34, String r35, String r36, String r37, long r38, long r40) {
        this.A0P = new HashMap();
        this.A0L = r5;
        this.A0A = r6;
        this.A0S = r8;
        this.A08 = r9;
        this.A07 = r10;
        this.A00 = r11;
        this.A09 = r12;
        this.A0U = r13;
        this.A0R = r14;
        this.A05 = r15;
        this.A0C = r16;
        this.A0H = r18;
        this.A0T = r19;
        this.A06 = r20;
        this.A02 = r21;
        this.A0E = r22;
        this.A0B = r24;
        this.A01 = r26;
        this.A04 = r28;
        this.A0I = r30;
        this.A0J = r29;
        if (r27 == null) goto L5;
        this.A0P.putAll(r27);
    L5:
        this.A0G = r31;
        this.A03 = r32;
        this.A0Q = r33;
        this.A0N = r34;
        this.A0K = r35;
        this.A0O = r36;
        this.A0M = r37;
        this.A0F = r38;
        this.A0D = r40;
    }

    public final String toString() {
        StringBuilder r3 = new StringBuilder().append(this.A0L);
        String r4 = A00(0, 2, 81);
        return r3.append(r4).append(this.A0A).append(r4).append(this.A0S).append(r4).append(this.A08).append(r4).append(this.A07).append(r4).append(this.A00).append(r4).append(this.A09).append(r4).append(this.A0U).append(r4).append(this.A0R).append(r4).append(this.A05).append(r4).append(this.A0E).append(r4).append(this.A0B).append(r4).append(this.A01).append(r4).append(this.A04).append(r4).append(this.A06).append(r4).append(this.A02).append(r4).append(this.A03).append(r4).append(this.A0Q).append(r4).append(this.A0N).toString();
    }
}
