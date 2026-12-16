package com.facebook.ads.redexgen.X;

import android.util.SparseArray;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.co, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1589co {
    public static String[] A0I;
    public int A00;
    public int A01;
    public long A02;
    public long A03;
    public long A04;
    public long A05;
    public C1588cn A06;
    public C1588cn A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public byte[] A0B;
    public final SparseArray<ZC> A0C;
    public final SparseArray<ZD> A0D;
    public final ZG A0E;
    public final ZP A0F;
    public final boolean A0G;
    public final boolean A0H;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 26 out of bounds for length 26
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public final void A05(byte[] r23, int r24, int r25) {
        if (this.A08 == true) goto L5;
        return;
    L5:
        int r3 = r25 - r24;
        if (this.A0B.length >= (this.A00 + r3)) goto L8;
        this.A0B = Arrays.copyOf(this.A0B, (this.A00 + r3) * 2);
    L8:
        System.arraycopy(r23, r24, this.A0B, this.A00, r3);
        this.A00 += r3;
        this.A0E.A08(this.A0B, 0, this.A00);
        if (this.A0E.A0B(8) == true) goto L11;
        return;
    L11:
        this.A0E.A06();
        int r9 = this.A0E.A05(2);
        this.A0E.A07(5);
        if (this.A0E.A09() == true) goto L14;
        return;
    L14:
        this.A0E.A04();
        if (this.A0E.A09() == true) goto L17;
        return;
    L17:
        int r10 = this.A0E.A04();
        if (this.A0H == true) goto L22;
        this.A08 = false;
        this.A07.A03(r10);
        return;
    L22:
        if (this.A0E.A09() == true) goto L24;
        return;
    L24:
        int r12 = this.A0E.A04();
        if (this.A0C.indexOfKey(r12) >= 0) goto L28;
        this.A08 = false;
        return;
    L28:
        ZC r4 = this.A0C.get(r12);
        ZD r8 = this.A0D.get(r4.A01);
        if (r8.A0D == false) goto L35;
        if (this.A0E.A0B(2) == true) goto L33;
        return;
    L33:
        this.A0E.A07(2);
    L35:
        if (this.A0E.A0B(r8.A02) == true) goto L37;
        return;
    L37:
        boolean r13 = false;
        boolean r14 = false;
        boolean r15 = false;
        int r11 = this.A0E.A05(r8.A02);
        if (r8.A0C == true) goto L53;
        if (this.A0E.A0B(1) == true) goto L42;
        return;
    L42:
        r13 = this.A0E.A0A();
        if (r13 == false) goto L53;
        ZG r7 = this.A0E;
        if (A0I[5].length() == 21) goto L50;
        A0I[5] = "IpXuah1Far9fzL3cOlu0";
        if (r7.A0B(1) == true) goto L51;
        return;
    L51:
        r15 = this.A0E.A0A();
        r14 = true;
        goto L53
    L50:
        throw new RuntimeException();
    L53:
        if (this.A01 != 5) goto L60;
        boolean r16 = true;
    L55:
        int r17 = 0;
        if (r16 == true) goto L58;
    L62:
        int r18 = 0;
        int r19 = 0;
        int r20 = 0;
        int r21 = 0;
        if (r8.A07 != 0) goto L75;
        if (this.A0E.A0B(r8.A06) == true) goto L67;
        return;
    L67:
        r18 = this.A0E.A05(r8.A06);
        if (r4.A02 == false) goto L92;
        if (r13 == true) goto L92;
        if (this.A0E.A09() == true) goto L73;
        return;
    L73:
        r19 = this.A0E.A03();
    L92:
        this.A07.A04(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21);
        this.A08 = false;
        return;
    L75:
        if (r8.A07 != 1) goto L92;
        if (r8.A0B == true) goto L92;
        if (this.A0E.A09() == true) goto L81;
        return;
    L81:
        r20 = this.A0E.A03();
        boolean r5 = r4.A02;
        String[] r6 = A0I;
        if (r6[3].charAt(11) == r6[7].charAt(11)) goto L90;
        String[] r22 = A0I;
        r22[3] = "fR8fvJivqB2uRnCgnwS3dRrhYpBAVfIB";
        r22[7] = "Uh8RDC5mpi1TZBNrH7APOf2CdU3JNOiF";
        if (r5 == false) goto L92;
        if (r13 == true) goto L92;
        if (this.A0E.A09() == true) goto L91;
        return;
    L91:
        r21 = this.A0E.A03();
        goto L92
    L90:
        throw new RuntimeException();
    L58:
        if (this.A0E.A09() == true) goto L61;
        return;
    L61:
        r17 = this.A0E.A04();
        goto L62
    L60:
        r16 = false;
        goto L55
    }

    static {
        A0I = new String[]{"zorcH0HQPQgzHnkweoL4sf0jfX8i5q6J", "rVxqpu0T4ltanYXApGkISjx4fCHwA2iU", "crOs1I9rituf86jZV", "nQGbvGxlTAQsq5WIEo1XrHiZ1y0lEIUj", "iQe", "JAEFAkeJNOmxVKjiYawuVCOFrihrw", "rEUu1I8BajWKwbQCHk", "CO1NGipHaspfxNWwoT3crtaOgXOw7YVd"};
    }

    public C1589co(ZP r4, boolean r5, boolean r6) {
        this.A0F = r4;
        this.A0G = r5;
        this.A0H = r6;
        this.A0D = new SparseArray();
        this.A0C = new SparseArray();
        this.A06 = new C1588cn(null);
        this.A07 = new C1588cn(null);
        this.A0B = new byte[128];
        this.A0E = new ZG(this.A0B, 0, 0);
        A01();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private void A00(int r9) {
        if (this.A05 != (-9223372036854775807L)) goto L5;
        return;
    L5:
        boolean r4 = this.A0A;
        int r5 = (int) (this.A02 - this.A04);
        this.A0F.AKD(this.A05, r4 ? 1 : 0, r5, r9, null);
    }

    public final void A01() {
        this.A08 = false;
        this.A09 = false;
        this.A07.A02();
    }

    public final void A02(long r6, int r8, long r9) {
        this.A01 = r8;
        this.A03 = r9;
        this.A02 = r6;
        if (this.A0G == false) goto L7;
        if (this.A01 != 1) goto L7;
    L16:
        C1588cn r3 = this.A06;
        C1588cn newSliceHeader = this.A07;
        this.A06 = newSliceHeader;
        this.A07 = r3;
        C1588cn newSliceHeader2 = this.A07;
        newSliceHeader2.A02();
        this.A00 = 0;
        this.A08 = true;
        return;
    L7:
        if (this.A0H == true) goto L9;
        return;
    L9:
        if (this.A01 == 5) goto L16;
        if (this.A01 == 1) goto L16;
        int r4 = this.A01;
        if (A0I[5].length() == 21) goto L19;
        A0I[2] = "ttXAM0";
        if (r4 == 2) goto L16;
        return;
    L19:
        throw new RuntimeException();
    }

    public final void A03(ZC r3) {
        this.A0C.append(r3.A00, r3);
    }

    public final void A04(ZD r3) {
        this.A0D.append(r3.A09, r3);
    }

    public final boolean A06() {
        return this.A0H;
    }

    public final boolean A07(long r6, int r8, boolean r9, boolean r10) {
        boolean r4 = false;
        if (this.A01 != 9) goto L5;
    L8:
        if (r9 == true) goto L10;
    L12:
        this.A04 = this.A02;
        this.A05 = this.A03;
        this.A0A = false;
        this.A09 = true;
    L14:
        if (this.A0G == false) goto L16;
        r10 = this.A07.A05();
    L16:
        boolean r3 = this.A0A;
        if (this.A01 == 5) goto L21;
        if (r10 == true) goto L20;
    L22:
        this.A0A = r3 | r4;
        boolean treatIFrameAsKeyframe = this.A0A;
        return treatIFrameAsKeyframe;
    L20:
        if (this.A01 != 1) goto L22;
    L21:
        r4 = true;
        goto L22
    L10:
        if (this.A09 == false) goto L12;
        A00(r8 + ((int) (r6 - this.A02)));
        goto L12
    L5:
        if (this.A0H == false) goto L14;
        if (C1588cn.A01(this.A07, this.A06) == false) goto L14;
        goto L8
    }
}
