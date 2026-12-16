package com.facebook.ads.redexgen.X;

import android.os.Bundle;
import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class U7 implements InterfaceC1018Jt {
    public static String[] A07;
    public static final InterfaceC1017Js<U7> A08 = null;
    public static final String A09 = null;
    public static final String A0A = null;
    public static final String A0B = null;
    public static final String A0C = null;
    public static final String A0D = null;
    public int A00;
    public long A01;
    public long A02;
    public Object A03;
    public Object A04;
    public boolean A05;
    public VD A06;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 13 out of bounds for length 12
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static U7 A01(Bundle r11) {
        int r4 = r11.getInt(A0D, 0);
        long r5 = r11.getLong(A0A, -9223372036854775807L);
        long r7 = r11.getLong(A0C, 0);
        boolean r10 = r11.getBoolean(A0B, false);
        Bundle r3 = r11.getBundle(A09);
        if (r3 == null) goto L7;
        VD r9 = (VD) VD.A09.A7F(r3);
    L5:
        U7 r6 = new U7();
        r6.A0G(null, null, r4, r5, r7, r9, r10);
        return r6;
    L7:
        r9 = VD.A08;
        goto L5
    }

    public static /* synthetic */ U7 A02(Bundle r3) {
        return A01(r3);
    }

    static {
        A07 = new String[]{"ItkeaFWe", "6WrAg6mcAWGGzBTROw7zDRZDD", "Wwao0SLW56a29WTNGp8", "gT", "teHmZwDwoCq4FS69CeBPRJPaC2EVPwIf", "aR9jBsCZ", "MoKyYvb2Zous5roum4h7scGWjPpV56", "sJ6adnpeEW7MCvJCPyuVOyRgq"};
        A0D = N1.A0h(0);
        A0A = N1.A0h(1);
        A0C = N1.A0h(2);
        A0B = N1.A0h(3);
        A09 = N1.A0h(4);
        A08 = new U8();
    }

    public U7() {
        this.A06 = VD.A08;
    }

    public static /* synthetic */ VD A00(U7 r3) {
        return r3.A06;
    }

    public final int A03() {
        return this.A06.A00;
    }

    public final int A04(int r3) {
        return this.A06.A07(r3).A00;
    }

    public final int A05(int r3) {
        return this.A06.A07(r3).A04();
    }

    public final int A06(int r3, int r4) {
        return this.A06.A07(r3).A05(r4);
    }

    public final int A07(long r4) {
        return this.A06.A05(r4, this.A01);
    }

    public final int A08(long r4) {
        return this.A06.A06(r4, this.A01);
    }

    public final long A09() {
        return this.A06.A02;
    }

    public final long A0A() {
        return this.A01;
    }

    public final long A0B() {
        return N1.A0P(this.A02);
    }

    public final long A0C() {
        return this.A02;
    }

    public final long A0D(int r3) {
        return this.A06.A07(r3).A03;
    }

    public final long A0E(int r4, int r5) {
        VE r3 = this.A06.A07(r4);
        if (r3.A00 != (-1)) goto L5;
        return -9223372036854775807L;
    L5:
        return r3.A06[r5];
    }

    public final U7 A0F(Object r11, Object r12, int r13, long r14, long r16) {
        return A0G(r11, r12, r13, r14, r16, VD.A08, false);
    }

    public final U7 A0G(Object r3, Object r4, int r5, long r6, long r7, VD r8, boolean r9) {
        this.A03 = r3;
        this.A04 = r4;
        this.A00 = r5;
        this.A01 = r6;
        this.A02 = r7;
        this.A06 = r8;
        this.A05 = r9;
        return this;
    }

    public final boolean A0H(int r3) {
        return !this.A06.A07(r3).A07();
    }

    @MetaExoPlayerCustomization
    public final boolean A0I(int r5, int r6) {
        VE r3 = this.A06.A05[r5];
        if (r3.A00 == (-1)) goto L8;
        int r4 = r3.A05[r6];
        String[] r7 = A07;
        String r8 = r7[5];
        String r9 = r7[0];
        if (r8.length() != r9.length()) goto L7;
        A07[2] = "Yvo2wLmR2r8OIZXUYlP";
        if (r4 == 0) goto L8;
        return true;
    L7:
        throw new RuntimeException();
    L8:
        return false;
    }

    public final boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (A07[2].length() != 19) goto L8;
        A07[6] = "hST1TXBrmO9yZIniBEaiaCVgYsZxXf";
        if (r7 != null) goto L12;
    L13:
        return false;
    L12:
        if (getClass().equals(r7.getClass()) == false) goto L13;
        U7 r8 = (U7) r7;
        if (N1.A1E(this.A03, r8.A03) == true) goto L17;
    L33:
        return false;
    L17:
        if (N1.A1E(this.A04, r8.A04) == false) goto L33;
        if (this.A00 != r8.A00) goto L33;
        if (this.A01 != r8.A01) goto L33;
        long r3 = this.A02;
        if (A07[4].charAt(11) == '4') goto L30;
        A07[1] = "csM5FhKFs8XgaJtUutSMYjOc1";
        if (r3 != r8.A02) goto L33;
    L26:
        boolean r4 = this.A05;
        boolean r5 = r8.A05;
        if (A07[2].length() != 19) goto L29;
        A07[4] = "WuW3YLMz4cH4rfaQ7XUgW07gMnzYnWkW";
        if (r4 != r5) goto L33;
        if (N1.A1E(this.A06, r8.A06) == false) goto L33;
        return true;
    L29:
        throw new RuntimeException();
    L30:
        A07[2] = "abUE0hdqLPAw0DMnYJb";
        if (r3 != r8.A02) goto L33;
    L8:
        throw new RuntimeException();
    }

    public final int hashCode() {
        int r3 = 7 * 31;
        int r4 = 0;
        if (this.A03 != null) goto L10;
        int r5 = 0;
    L5:
        int r6 = (r3 + r5) * 31;
        if (this.A04 == null) goto L8;
        r4 = this.A04.hashCode();
    L8:
        return ((((((((((r6 + r4) * 31) + this.A00) * 31) + ((int) (this.A01 ^ (this.A01 >>> 32)))) * 31) + ((int) (this.A02 ^ (this.A02 >>> 32)))) * 31) + (this.A05 ? 1 : 0)) * 31) + this.A06.hashCode();
    L10:
        r5 = this.A03.hashCode();
        goto L5
    }
}
