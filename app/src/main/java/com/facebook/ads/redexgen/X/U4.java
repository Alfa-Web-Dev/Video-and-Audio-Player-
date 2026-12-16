package com.facebook.ads.redexgen.X;

import android.net.Uri;
import android.os.Bundle;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class U4 implements InterfaceC1018Jt {
    public static byte[] A0H;
    public static String[] A0I;
    public static final InterfaceC1017Js<U4> A0J = null;
    public static final Object A0K = null;
    public static final UX A0L = null;
    public static final Object A0M = null;
    public static final String A0N = null;
    public static final String A0O = null;
    public static final String A0P = null;
    public static final String A0Q = null;
    public static final String A0R = null;
    public static final String A0S = null;
    public static final String A0T = null;
    public static final String A0U = null;
    public static final String A0V = null;
    public static final String A0W = null;
    public static final String A0X = null;
    public static final String A0Y = null;
    public static final String A0Z = null;
    public int A00;
    public int A01;
    public long A02;
    public long A03;
    public long A04;
    public long A05;
    public long A06;
    public long A07;
    public UZ A08;
    public UX A09;
    public Object A0A;

    @Deprecated
    public Object A0B;
    public Object A0C;
    public boolean A0D;

    @Deprecated
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 30 out of bounds for length 30
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static U4 A00(Bundle r29) {
        Bundle r3 = r29.getBundle(A0W);
        if (r3 == null) goto L11;
        UX r11 = (UX) UX.A07.A7F(r3);
    L5:
        long r13 = r29.getLong(A0Y, -9223372036854775807L);
        long r15 = r29.getLong(A0Z, -9223372036854775807L);
        long r17 = r29.getLong(A0P, -9223372036854775807L);
        boolean r19 = r29.getBoolean(A0T, false);
        boolean r20 = r29.getBoolean(A0R, false);
        Bundle r5 = r29.getBundle(A0V);
        if (r5 == null) goto L10;
        UZ r6 = (UZ) UZ.A06.A7F(r5);
    L8:
        boolean r8 = r29.getBoolean(A0S, false);
        long r22 = r29.getLong(A0N, 0);
        long r24 = r29.getLong(A0O, -9223372036854775807L);
        int r26 = r29.getInt(A0Q, 0);
        int r27 = r29.getInt(A0U, 0);
        long r28 = r29.getLong(A0X, 0);
        U4 r9 = new U4();
        r9.A07(A0M, r11, null, r13, r15, r17, r19, r20, r6, r22, r24, r26, r27, r28);
        r9.A0F = r8;
        return r9;
    L10:
        r6 = null;
        goto L8
    L11:
        r11 = UX.A08;
        goto L5
    }

    public static /* synthetic */ U4 A01(Bundle r3) {
        return A00(r3);
    }

    public static String A02(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A0H, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 88);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A03() {
        A0H = new byte[]{48, 60, 58, -5, 51, 46, 48, 50, 47, 60, 60, 56, -5, 46, 49, 64, -5, 46, 59, 49, 63, 60, 54, 49, 69, -5, 58, 50, 49, 54, 46, 0, -5, 48, 60, 58, 58, 60, 59, -5, 33, 54, 58, 50, 57, 54, 59, 50};
    }

    static {
        A0I = new String[]{"CRN0hGm9pLPRKzlpzE443dmYLVfMUuoy", "rnDEoG", "ItK9AhqRSbWdzc6lXKTPtxjTH0z1DcUl", "JI2gcrD7INQNJp2I4TzyxvCSr3A9oR", "CNqMxmhzBOjtEQdMOhwR", "HJQ3OXuP0FxDG82bkyHAEZvRk", "KBZAcECbAAaQLfP89GkTUbK7uJBbcbRh", "4or5KbzE8wJ6ToGpR"};
        A03();
        A0K = new Object();
        A0M = new Object();
        A0L = new C1034Kj().A03(A02(0, 48, Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE)).A00(Uri.EMPTY).A05();
        A0W = N1.A0h(1);
        A0Y = N1.A0h(2);
        A0Z = N1.A0h(3);
        A0P = N1.A0h(4);
        A0T = N1.A0h(5);
        A0R = N1.A0h(6);
        A0V = N1.A0h(7);
        A0S = N1.A0h(8);
        A0N = N1.A0h(9);
        A0O = N1.A0h(10);
        A0Q = N1.A0h(11);
        A0U = N1.A0h(12);
        A0X = N1.A0h(13);
        A0J = new U6();
    }

    public U4() {
        this.A0C = A0K;
        this.A09 = A0L;
    }

    public final long A04() {
        return N1.A0P(this.A02);
    }

    public final long A05() {
        return this.A02;
    }

    public final long A06() {
        return N1.A0P(this.A03);
    }

    public final U4 A07(Object r6, UX r7, Object r8, long r9, long r11, long r13, boolean r15, boolean r16, UZ r17, long r18, long r20, int r22, int r23, long r24) {
        this.A0C = r6;
        if (r7 == null) goto L11;
        UX r3 = r7;
    L5:
        this.A09 = r3;
        if (r7 == null) goto L12;
        C1042Kr r4 = r7.A03;
        if (A0I[3].length() != 30) goto L10;
        A0I[6] = "h3G8ym5P8t5kbfswind79baZa3Ju2VDk";
        if (r4 == null) goto L12;
        Object r5 = r7.A03.A03;
    L16:
        this.A0B = r5;
        this.A0A = r8;
        this.A06 = r9;
        this.A07 = r11;
        this.A04 = r13;
        this.A0G = r15;
        this.A0D = r16;
        if (r17 == null) goto L22;
        boolean r10 = true;
    L19:
        this.A0E = r10;
        this.A08 = r17;
        this.A02 = r18;
        this.A03 = r20;
        this.A00 = r22;
        this.A01 = r23;
        this.A05 = r24;
        this.A0F = false;
        if (A0I[3].length() == 30) goto L23;
        return this;
    L23:
        String[] r12 = A0I;
        r12[7] = "10uQ3EvA1StLF51Ey";
        r12[4] = "1GYw7E8tdmALiJ1Exlj3";
        return this;
    L22:
        r10 = false;
        goto L19
    L10:
        throw new RuntimeException();
    L12:
        r5 = null;
        goto L16
    L11:
        r3 = A0L;
        goto L5
    }

    public final boolean equals(Object r9) {
        if (this != r9) goto L6;
        return true;
    L6:
        if (r9 != null) goto L8;
    L9:
        return false;
    L8:
        if (getClass().equals(r9.getClass()) == false) goto L9;
        U4 r10 = (U4) r9;
        if (N1.A1E(this.A0C, r10.A0C) == true) goto L13;
    L27:
        return false;
    L13:
        if (N1.A1E(this.A09, r10.A09) == false) goto L27;
        if (N1.A1E(this.A0A, r10.A0A) == false) goto L27;
        boolean r3 = N1.A1E(this.A08, r10.A08);
        if (A0I[6].charAt(13) != 'f') goto L19;
        A0I[5] = "VZCjmgY1";
        if (r3 == false) goto L27;
        if (this.A06 != r10.A06) goto L27;
        long r4 = this.A07;
        long r5 = r10.A07;
        if (A0I[3].length() != 30) goto L19;
        String[] r6 = A0I;
        r6[7] = "Ns7gCmiAWnf8TCTMb";
        r6[4] = "qNDpCiYA7n4834q8C0O8";
        if (r4 != r5) goto L27;
        if (this.A04 != r10.A04) goto L27;
        boolean r7 = this.A0G;
        boolean r8 = r10.A0G;
        if (A0I[5].length() == 7) goto L56;
        A0I[0] = "jKXpBwmT3BpaphLVXOvr3km9c4JXYR51";
        if (r7 != r8) goto L27;
    L37:
        if (this.A0D != r10.A0D) goto L27;
        if (this.A0F != r10.A0F) goto L27;
        long r11 = this.A02;
        if (A0I[2].charAt(21) == 'o') goto L54;
        A0I[0] = "rLVvreRZahpYjM6MuIkPSbmg4vaZeUJ4";
        if (r11 != r10.A02) goto L27;
    L45:
        if (this.A03 != r10.A03) goto L27;
        if (this.A00 != r10.A00) goto L27;
        if (this.A01 != r10.A01) goto L27;
        if (this.A05 != r10.A05) goto L27;
        return true;
    L54:
        if (r11 != r10.A02) goto L27;
    L56:
        if (r7 != r8) goto L27;
    L19:
        throw new RuntimeException();
    }

    public final int hashCode() {
        int r3 = ((((7 * 31) + this.A0C.hashCode()) * 31) + this.A09.hashCode()) * 31;
        int r4 = 0;
        if (this.A0A != null) goto L10;
        int r5 = 0;
    L5:
        int r6 = (r3 + r5) * 31;
        if (this.A08 == null) goto L8;
        r4 = this.A08.hashCode();
    L8:
        return ((((((((((((((((((((((r6 + r4) * 31) + ((int) (this.A06 ^ (this.A06 >>> 32)))) * 31) + ((int) (this.A07 ^ (this.A07 >>> 32)))) * 31) + ((int) (this.A04 ^ (this.A04 >>> 32)))) * 31) + (this.A0G ? 1 : 0)) * 31) + (this.A0D ? 1 : 0)) * 31) + (this.A0F ? 1 : 0)) * 31) + ((int) (this.A02 ^ (this.A02 >>> 32)))) * 31) + ((int) (this.A03 ^ (this.A03 >>> 32)))) * 31) + this.A00) * 31) + this.A01) * 31) + ((int) (this.A05 ^ (this.A05 >>> 32)));
    L10:
        r5 = this.A0A.hashCode();
        goto L5
    }
}
