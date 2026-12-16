package com.facebook.ads.androidx.media3.extractor.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.redexgen.X.C1084Mk;
import com.facebook.ads.redexgen.X.C1092Ms;
import com.facebook.ads.redexgen.X.C1433aI;
import com.facebook.ads.redexgen.X.C1434aJ;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class SpliceInsertCommand extends SpliceCommand {
    public static String[] A0D;
    public static final Parcelable.Creator<SpliceInsertCommand> CREATOR = null;
    public final int A00;
    public final int A01;
    public final int A02;
    public final long A03;
    public final long A04;
    public final long A05;
    public final long A06;
    public final List<C1434aJ> A07;
    public final boolean A08;
    public final boolean A09;
    public final boolean A0A;
    public final boolean A0B;
    public final boolean A0C;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 27 out of bounds for length 20
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public SpliceInsertCommand(long r3, boolean r5, boolean r6, boolean r7, boolean r8, long r9, long r11, List<C1434aJ> r13, boolean r14, long r15, int r17, int r18, int r19) {
        this.A06 = r3;
        this.A0B = r5;
        this.A09 = r6;
        this.A0A = r7;
        this.A0C = r8;
        this.A05 = r9;
        this.A04 = r11;
        this.A07 = Collections.unmodifiableList(r13);
        this.A08 = r14;
        this.A03 = r15;
        this.A02 = r17;
        this.A00 = r18;
        this.A01 = r19;
    }

    static {
        A0D = new String[]{"bQjU", "lDOOg9IOKycthmf3moi8TWpc", "mq8taTyObxEnETGJK2snRsGGUnFN", "tHlzPpr4jJ1ZDU", "2ZBX7AdMaENlXNaVwRncxy7CKdlVjwqp", "5mUBmesNVC8eBzYCNPYtJGFmIZEY", "z3qhQV", "J3XiIOF3cceaw5H1"};
        CREATOR = new C1433aI();
    }

    public SpliceInsertCommand(Parcel r7) {
        this.A06 = r7.readLong();
        boolean r5 = false;
        if (r7.readByte() != 1) goto L20;
        boolean r3 = true;
    L5:
        this.A0B = r3;
        if (r7.readByte() != 1) goto L19;
        boolean r4 = true;
    L8:
        this.A09 = r4;
        if (r7.readByte() != 1) goto L18;
        boolean r6 = true;
    L11:
        this.A0A = r6;
        if (r7.readByte() != 1) goto L17;
        boolean r8 = true;
    L14:
        this.A0C = r8;
        this.A05 = r7.readLong();
        this.A04 = r7.readLong();
        int r9 = r7.readInt();
        ArrayList r10 = new ArrayList(r9);
        int r11 = 0;
    L15:
        if (r11 >= r9) goto L21;
        r10.add(C1434aJ.A00(r7));
        r11 = r11 + 1;
        goto L15
    L21:
        this.A07 = Collections.unmodifiableList(r10);
        int componentSpliceListSize = r7.readByte();
        if (componentSpliceListSize != 1) goto L24;
        r5 = true;
    L24:
        this.A08 = r5;
        this.A03 = r7.readLong();
        int componentSpliceListSize2 = r7.readInt();
        this.A02 = componentSpliceListSize2;
        int componentSpliceListSize3 = r7.readInt();
        this.A00 = componentSpliceListSize3;
        int componentSpliceListSize4 = r7.readInt();
        this.A01 = componentSpliceListSize4;
        return;
    L17:
        r8 = false;
        goto L14
    L18:
        r6 = false;
        goto L11
    L19:
        r4 = false;
        goto L8
    L20:
        r3 = false;
        goto L5
    }

    public /* synthetic */ SpliceInsertCommand(Parcel r3, C1433aI r4) {
        this(r3);
    }

    public static SpliceInsertCommand A00(C1084Mk r31, long r32, C1092Ms r34) {
        long r14 = r31.A0Q();
        if ((r31.A0I() & 128) == 0) goto L40;
        boolean r16 = true;
    L5:
        boolean r17 = false;
        boolean outOfNetworkIndicator = false;
        boolean r19 = false;
        long r4 = -9223372036854775807L;
        List r6 = Collections.emptyList();
        int r28 = 0;
        int r29 = 0;
        int r30 = 0;
        boolean r25 = false;
        long r26 = -9223372036854775807L;
        if (r16 == true) goto L50;
        int r3 = r31.A0I();
        String[] r5 = A0D;
        if (r5[6].length() == r5[7].length()) goto L42;
        A0D[1] = "TYWB5U4XEobqurYG6LzX57FR";
        if ((r3 & 128) == 0) goto L39;
        r17 = true;
    L13:
        if ((r3 & 64) == 0) goto L38;
        outOfNetworkIndicator = true;
    L16:
        if ((r3 & 32) == 0) goto L37;
        boolean autoReturn = true;
    L19:
        if ((r3 & 16) == 0) goto L36;
        r19 = true;
    L22:
        if (A0D[3].length() == 17) goto L34;
        A0D[1] = "4O0buXygssTTRhmDywTA31Dw";
        if (outOfNetworkIndicator == false) goto L27;
    L25:
        if (r19 == true) goto L27;
        r4 = TimeSignalCommand.A00(r31, r32);
    L27:
        if (outOfNetworkIndicator == true) goto L43;
        int componentCount = r31.A0I();
        r6 = new ArrayList(componentCount);
        int r7 = 0;
    L29:
        if (r7 >= componentCount) goto L43;
        int componentTag = r31.A0I();
        long r8 = -9223372036854775807L;
        if (r19 == true) goto L33;
        r8 = TimeSignalCommand.A00(r31, r32);
    L33:
        r6.add(new C1434aJ(componentTag, r8, r34.A06(r8), null));
        r7 = r7 + 1;
    L43:
        if (autoReturn == false) goto L48;
        long r9 = r31.A0I();
        if ((r9 & 128) == 0) goto L51;
        r25 = true;
    L47:
        r26 = (1000 * (((r9 & 1) << 32) | r31.A0Q())) / 90;
        goto L48
    L51:
        r25 = false;
    L48:
        r28 = r31.A0M();
        r29 = r31.A0I();
        r30 = r31.A0I();
        goto L50
    L34:
        if (outOfNetworkIndicator == false) goto L27;
    L36:
        r19 = false;
        goto L22
    L37:
        autoReturn = false;
        goto L19
    L38:
        outOfNetworkIndicator = false;
        goto L16
    L39:
        r17 = false;
        goto L13
    L42:
        throw new RuntimeException();
    L50:
        return new SpliceInsertCommand(r14, r16, r17, outOfNetworkIndicator, r19, r4, r34.A06(r4), r6, r25, r26, r28, r29, r30);
    L40:
        r16 = false;
        goto L5
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r4, int r5) {
        r4.writeLong(this.A06);
        r4.writeByte(this.A0B ? 1 : 0);
        r4.writeByte(this.A09 ? 1 : 0);
        r4.writeByte(this.A0A ? 1 : 0);
        r4.writeByte(this.A0C ? 1 : 0);
        r4.writeLong(this.A05);
        r4.writeLong(this.A04);
        int r3 = this.A07.size();
        r4.writeInt(r3);
        int r6 = 0;
    L3:
        if (r6 >= r3) goto L5;
        this.A07.get(r6).A01(r4);
        r6 = r6 + 1;
        goto L3
    L5:
        r4.writeByte(this.A08 ? 1 : 0);
        r4.writeLong(this.A03);
        r4.writeInt(this.A02);
        r4.writeInt(this.A00);
        r4.writeInt(this.A01);
    }
}
