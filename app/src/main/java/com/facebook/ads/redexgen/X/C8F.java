package com.facebook.ads.redexgen.X;

import android.util.Pair;
import com.facebook.ads.androidx.media3.extractor.metadata.id3.MlltFrame;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.8F, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C8F implements PA {
    public static String[] A03;
    public final long A00;
    public final long[] A01;
    public final long[] A02;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 16 out of bounds for length 16
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static Pair<Long, Long> A00(long r12, long[] r14, long[] r15) {
        int r3 = N1.A0L(r14, r12, true, true);
        long r4 = r14[r3];
        long r10 = r15[r3];
        int r5 = r3 + 1;
        if (r5 == r14.length) goto L5;
        long r6 = r14[r5];
        long r7 = r15[r5];
        if (r6 != r4) goto L11;
        double r8 = 0.0d;
    L10:
        return Pair.create(Long.valueOf(r12), Long.valueOf(((long) ((r7 - r10) * r8)) + r10));
    L11:
        double r9 = r12 - r4;
        long r11 = r6 - r4;
        if (A03[5].length() != 29) goto L14;
        A03[7] = "Bw4Fm";
        r8 = r9 / r11;
        goto L10
    L14:
        throw new RuntimeException();
    L5:
        return Pair.create(Long.valueOf(r4), Long.valueOf(r10));
    }

    static {
        A03 = new String[]{"3R8Z89pOHpkKC4uBoFccHBzFCGUd", "W4iL9", "gMed8v3WklgjQD9Zxzws3gsG2D8FYxDO", "csW5cmIKdPi9B0IxUhS6fL2EnMlkm", "i5QZdv7fqP4abMje0lXiWhg2DUMK9Lw5", "VrwIDpXyT68ecuwtTRPGToazuEFe6", "Hb0A2x6b2mITaHHt11IFrq", "9SSa2"};
    }

    public C8F(long[] r4, long[] r5, long r6) {
        this.A01 = r4;
        this.A02 = r5;
        if (r6 == (-9223372036854775807L)) goto L6;
    L4:
        this.A00 = r6;
        return;
    L6:
        r6 = N1.A0O(r5[r5.length - 1]);
        goto L4
    }

    public static C8F A01(long r10, MlltFrame r12, long r13) {
        int r5 = r12.A03.length;
        int referenceCount = r5 + 1;
        long[] r4 = new long[referenceCount];
        int referenceCount2 = r5 + 1;
        long[] r3 = new long[referenceCount2];
        r4[0] = r10;
        r3[0] = 0;
        long r8 = 0;
        int r6 = 1;
    L3:
        if (r6 > r5) goto L10;
        int i3 = r12.A00;
        int referenceCount3 = r6 - 1;
        int i4 = i3 + r12.A03[referenceCount3];
        if (A03[7].length() != 5) goto L7;
        A03[4] = "siqjnf6Q5qRVXEjHuFTxicOAkrZKrJhL";
        r10 = r10 + ((long) i4);
        int referenceCount4 = r6 - 1;
        r8 = r8 + ((long) (r12.A01 + r12.A04[referenceCount4]));
        r4[r6] = r10;
        r3[r6] = r8;
        r6 = r6 + 1;
        goto L3
    L7:
        throw new RuntimeException();
    L10:
        return new C8F(r4, r3, r13);
    }

    @Override // com.facebook.ads.redexgen.X.PA
    public final long A8K() {
        return -1;
    }

    @Override // com.facebook.ads.redexgen.X.ZK
    public final long A8U() {
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.X.ZK
    public final ZJ A9e(long r7) {
        Pair<Long, Long> r3 = A00(N1.A0P(N1.A0T(r7, 0, this.A00)), this.A02, this.A01);
        return new ZJ(new ZL(N1.A0O(((Long) r3.first).longValue()), ((Long) r3.second).longValue()));
    }

    @Override // com.facebook.ads.redexgen.X.PA
    public final long A9u(long r3) {
        Pair<Long, Long> positionAndTimeMs = A00(r3, this.A01, this.A02);
        return N1.A0O(((Long) positionAndTimeMs.second).longValue());
    }

    @Override // com.facebook.ads.redexgen.X.ZK
    public final boolean ABR() {
        return true;
    }
}
