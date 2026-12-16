package com.facebook.ads.redexgen.X;

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class VE implements InterfaceC1018Jt {
    public static String[] A08;
    public static final InterfaceC1017Js<VE> A09 = null;
    public static final String A0A = null;
    public static final String A0B = null;
    public static final String A0C = null;
    public static final String A0D = null;
    public static final String A0E = null;
    public static final String A0F = null;
    public static final String A0G = null;
    public static final String A0H = null;
    public final int A00;
    public final int A01;
    public final long A02;
    public final long A03;
    public final boolean A04;
    public final int[] A05;
    public final long[] A06;
    public final Uri[] A07;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 15 out of bounds for length 15
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static VE A00(Bundle r14) {
        long r5 = r14.getLong(A0G);
        int r7 = r14.getInt(A0B);
        int r8 = r14.getInt(A0E);
        ArrayList r3 = r14.getParcelableArrayList(A0H);
        int[] r9 = r14.getIntArray(A0F);
        long[] r11 = r14.getLongArray(A0C);
        long r12 = r14.getLong(A0A);
        boolean r15 = r14.getBoolean(A0D);
        if (r9 != null) goto L5;
        r9 = new int[0];
    L5:
        Uri[] r10 = new Uri[0];
        if (r3 != null) goto L11;
    L7:
        if (r11 != null) goto L10;
        r11 = new long[0];
    L10:
        return new VE(r5, r7, r8, r9, r10, r11, r12, r15);
    L11:
        Object[] r13 = r3.toArray(r10);
        String[] r4 = A08;
        String r6 = r4[1];
        String r16 = r4[0];
        if (r6.length() != r16.length()) goto L14;
        String[] r17 = A08;
        r17[1] = "hk";
        r17[0] = "dz";
        r10 = (Uri[]) r13;
        goto L7
    L14:
        throw new RuntimeException();
    }

    public static /* synthetic */ VE A01(Bundle r3) {
        return A00(r3);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 15 out of bounds for length 15
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public final VE A06(int r14) {
        int[] r7 = A02(this.A05, r14);
        long[] r9 = A03(this.A06, r14);
        Uri[] r8 = (Uri[]) Arrays.copyOf(this.A07, r14);
        return new VE(this.A03, r14, this.A01, r7, r8, r9, this.A02, this.A04);
    }

    static {
        A08 = new String[]{"Oy", "u5", "eyMDe1VPxcseWgRGD7x6dnvE4ZXa9FGP", "m5wEXEzW91ekTJQDqbEoY7M2Viz5uNqS", "4wGXSzkRdQtsgY", "dG1HBzS8O", "NY2HoinqdDUhoFlKPu66HqYUSi2kxly6", "UAsD70KhiIFqGZERIuo6tT1QHkT9LAoT"};
        A0G = N1.A0h(0);
        A0B = N1.A0h(1);
        A0H = N1.A0h(2);
        A0F = N1.A0h(3);
        A0C = N1.A0h(4);
        A0A = N1.A0h(5);
        A0D = N1.A0h(6);
        A0E = N1.A0h(7);
        A09 = new VH();
    }

    public VE(long r12) {
        this(r12, -1, -1, new int[0], new Uri[0], new long[0], 0, false);
    }

    public VE(long r3, int r5, int r6, int[] r7, Uri[] r8, long[] r9, long r10, boolean r12) {
        if (r7.length != r8.length) goto L7;
        boolean r4 = true;
    L5:
        AbstractC1062Ln.A07(r4);
        this.A03 = r3;
        this.A00 = r5;
        this.A01 = r6;
        this.A05 = r7;
        this.A07 = r8;
        this.A06 = r9;
        this.A02 = r10;
        this.A04 = r12;
        return;
    L7:
        r4 = false;
        goto L5
    }

    public static int[] A02(int[] r4, int r5) {
        int r3 = r4.length;
        int r6 = Math.max(r5, r3);
        int[] r7 = Arrays.copyOf(r4, r6);
        Arrays.fill(r7, r3, r6, 0);
        return r7;
    }

    public static long[] A03(long[] r5, int r6) {
        int r4 = r5.length;
        int r3 = Math.max(r6, r4);
        long[] r7 = Arrays.copyOf(r5, r3);
        Arrays.fill(r7, r4, r3, -9223372036854775807L);
        return r7;
    }

    public final int A04() {
        return A05(-1);
    }

    public final int A05(int r6) {
        int r3 = r6 + 1;
    L3:
        int nextAdIndexToPlay = this.A05.length;
        if (r3 >= nextAdIndexToPlay) goto L15;
        boolean r4 = this.A04;
        if (A08[6].charAt(22) == '1') goto L20;
        String[] r5 = A08;
        r5[2] = "wXzuuLzplSU7fe00gnkOtQG4HVUKIEbm";
        r5[3] = "HTdk1COeDneuqKlJWd1wMEh0kFRhi2IN";
        if (r4 == true) goto L15;
        int r7 = this.A05[r3];
        String[] r8 = A08;
        String r9 = r8[5];
        String r10 = r8[4];
        int r11 = r9.length();
        int nextAdIndexToPlay2 = r10.length();
        if (r11 == nextAdIndexToPlay2) goto L17;
        A08[6] = "54DsX3tQhkmFtMCpdkyLWRpb2NsjawWZ";
        if (r7 == 0) goto L15;
    L14:
        if (this.A05[r3] == 1) goto L15;
        r3 = r3 + 1;
        goto L3
    L17:
        if (r7 == 0) goto L15;
    L20:
        throw new RuntimeException();
    L15:
        return r3;
    }

    public final boolean A07() {
        if (this.A00 != (-1)) goto L5;
        return true;
    L5:
        int r3 = 0;
    L6:
        int i3 = this.A00;
        if (r3 >= i3) goto L14;
        int i4 = this.A05[r3];
        if (i4 == 0) goto L12;
        int i5 = this.A05[r3];
        if (i5 == 1) goto L12;
        r3 = r3 + 1;
    L12:
        return true;
    L14:
        return false;
    }

    public final boolean A08() {
        if (this.A00 != (-1)) goto L5;
    L6:
        return true;
    L5:
        if (A04() < this.A00) goto L6;
        return false;
    }

    public final boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L9:
        return false;
    L8:
        if (getClass() != r7.getClass()) goto L9;
        VE r8 = (VE) r7;
        if (this.A03 == r8.A03) goto L13;
    L27:
        return false;
    L13:
        if (this.A00 != r8.A00) goto L27;
        if (this.A01 != r8.A01) goto L27;
        if (Arrays.equals(this.A07, r8.A07) == false) goto L27;
        if (Arrays.equals(this.A05, r8.A05) == false) goto L27;
        if (Arrays.equals(this.A06, r8.A06) == false) goto L27;
        if (this.A02 != r8.A02) goto L27;
        if (this.A04 != r8.A04) goto L27;
        return true;
    }

    public final int hashCode() {
        return (((((((((((((this.A00 * 31) + this.A01) * 31) + ((int) (this.A03 ^ (this.A03 >>> 32)))) * 31) + Arrays.hashCode(this.A07)) * 31) + Arrays.hashCode(this.A05)) * 31) + Arrays.hashCode(this.A06)) * 31) + ((int) (this.A02 ^ (this.A02 >>> 32)))) * 31) + (this.A04 ? 1 : 0);
    }
}
