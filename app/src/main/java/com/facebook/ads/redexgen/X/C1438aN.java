package com.facebook.ads.redexgen.X;

import android.os.Parcel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aN, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1438aN {
    public static String[] A0B;
    public final int A00;
    public final int A01;
    public final int A02;
    public final long A03;
    public final long A04;
    public final long A05;
    public final List<C1437aM> A06;
    public final boolean A07;
    public final boolean A08;
    public final boolean A09;
    public final boolean A0A;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 24 out of bounds for length 23
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static C1438aN A02(C1084Mk r22) {
        long r8 = r22.A0Q();
        if ((r22.A0I() & 128) == 0) goto L37;
        boolean r10 = true;
    L5:
        boolean r11 = false;
        boolean r12 = false;
        long r14 = -9223372036854775807L;
        ArrayList r13 = new ArrayList();
        int r19 = 0;
        int r20 = 0;
        int r21 = 0;
        boolean r16 = false;
        long r17 = -9223372036854775807L;
        if (r10 == true) goto L39;
        int r3 = r22.A0I();
        if ((r3 & 128) == 0) goto L36;
        r11 = true;
    L11:
        if ((r3 & 64) == 0) goto L35;
        r12 = true;
    L13:
        int r4 = r3 & 32;
        if (A0B[2].length() != 27) goto L16;
        A0B[6] = "yPbBo5TlAYvVAZsTQtkRlLZD09kTQCIb";
        if (r4 == 0) goto L26;
        boolean r7 = true;
    L20:
        if (r12 == false) goto L22;
        r14 = r22.A0Q();
    L22:
        if (r12 == true) goto L27;
        int r5 = r22.A0I();
        r13 = new ArrayList(r5);
        int r6 = 0;
    L24:
        if (r6 >= r5) goto L27;
        r13.add(new C1437aM(r22.A0I(), r22.A0Q(), null));
        r6 = r6 + 1;
    L27:
        if (r7 == false) goto L44;
        long r9 = r22.A0I();
        if ((128 & r9) == 0) goto L34;
        r16 = true;
    L31:
        long r18 = 1000 * (((1 & r9) << 32) | r22.A0Q());
        String[] r15 = A0B;
        if (r15[4].length() != r15[1].length()) goto L16;
        A0B[6] = "3XRcy1Vew1SlJt9fmQEfcYY2rwVcqbzh";
        r17 = r18 / 90;
        goto L44
    L34:
        r16 = false;
    L44:
        r19 = r22.A0M();
        r20 = r22.A0I();
        r21 = r22.A0I();
    L46:
        return new C1438aN(r8, r10, r11, r12, r13, r14, r16, r17, r19, r20, r21);
    L26:
        r7 = false;
    L16:
        throw new RuntimeException();
    L35:
        r12 = false;
        goto L13
    L36:
        r11 = false;
        goto L11
    L39:
        if (A0B[7].length() != 22) goto L41;
        A0B[6] = "giHFEu5da3Ixfww9pGn6bENrbqC0BS1p";
        goto L46
    L41:
        throw new RuntimeException();
    L37:
        r10 = false;
        goto L5
    }

    static {
        A0B = new String[]{"TuWJi2cYsoT9dLii3npux0sZAy1jwC08", "eBFWvkTBVMtxqTmj6jG5SyAgPlI", "inierKVZuj4rSUavhHrLi14WvYj", "EQCV1o2WFIzNzDZKwXuuyyerWBD2I41v", "B7gJvdb5AbzKTDl5rGb812n4c7p", "tWnRqg1Vt6gw8C8JiPUc47txRTHcpVPV", "BpxNItbcjJjc0HwOpOMsLISsyRB4GAZw", "tza1ufjZfaVgjTRhu6xOUN"};
    }

    public C1438aN(long r3, boolean r4, boolean r5, boolean r6, List<C1437aM> r7, long r8, boolean r10, long r11, int r13, int r14, int r15) {
        this.A04 = r3;
        this.A0A = r4;
        this.A08 = r5;
        this.A09 = r6;
        this.A06 = Collections.unmodifiableList(r7);
        this.A05 = r8;
        this.A07 = r10;
        this.A03 = r11;
        this.A02 = r13;
        this.A00 = r14;
        this.A01 = r15;
    }

    public C1438aN(Parcel r7) {
        this.A04 = r7.readLong();
        boolean r5 = false;
        if (r7.readByte() != 1) goto L16;
        boolean r3 = true;
    L5:
        this.A0A = r3;
        if (r7.readByte() != 1) goto L15;
        boolean r4 = true;
    L8:
        this.A08 = r4;
        if (r7.readByte() != 1) goto L14;
        boolean r6 = true;
    L11:
        this.A09 = r6;
        int r8 = r7.readInt();
        ArrayList r9 = new ArrayList(r8);
        int r10 = 0;
    L12:
        if (r10 >= r8) goto L17;
        r9.add(C1437aM.A01(r7));
        r10 = r10 + 1;
        goto L12
    L17:
        this.A06 = Collections.unmodifiableList(r9);
        this.A05 = r7.readLong();
        int componentSpliceListLength = r7.readByte();
        if (componentSpliceListLength != 1) goto L20;
        r5 = true;
    L20:
        this.A07 = r5;
        this.A03 = r7.readLong();
        int componentSpliceListLength2 = r7.readInt();
        this.A02 = componentSpliceListLength2;
        int componentSpliceListLength3 = r7.readInt();
        this.A00 = componentSpliceListLength3;
        int componentSpliceListLength4 = r7.readInt();
        this.A01 = componentSpliceListLength4;
        return;
    L14:
        r6 = false;
        goto L11
    L15:
        r4 = false;
        goto L8
    L16:
        r3 = false;
        goto L5
    }

    public static C1438aN A00(Parcel r3) {
        return new C1438aN(r3);
    }

    public static /* synthetic */ C1438aN A01(Parcel r3) {
        return A00(r3);
    }

    public static /* synthetic */ C1438aN A03(C1084Mk r3) {
        return A02(r3);
    }

    private void A04(Parcel r4) {
        r4.writeLong(this.A04);
        r4.writeByte(this.A0A ? 1 : 0);
        r4.writeByte(this.A08 ? 1 : 0);
        r4.writeByte(this.A09 ? 1 : 0);
        int r3 = this.A06.size();
        r4.writeInt(r3);
        int r5 = 0;
    L3:
        if (r5 >= r3) goto L5;
        C1437aM.A03(this.A06.get(r5), r4);
        r5 = r5 + 1;
        goto L3
    L5:
        r4.writeLong(this.A05);
        r4.writeByte(this.A07 ? 1 : 0);
        r4.writeLong(this.A03);
        r4.writeInt(this.A02);
        r4.writeInt(this.A00);
        r4.writeInt(this.A01);
    }

    public static /* synthetic */ void A05(C1438aN r3, Parcel r4) {
        r3.A04(r4);
    }
}
