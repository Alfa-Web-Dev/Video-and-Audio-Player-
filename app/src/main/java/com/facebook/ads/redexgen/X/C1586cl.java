package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1586cl {
    public static String[] A08;
    public int A00;
    public int A01;
    public long A02;
    public long A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public final ZP A07;

    static {
        A08 = new String[]{"T34PjHqEzj1ctaGuLMlaLvf6D0KsR8a2", "WQjUFITf3", "l9UjtgDKnZ7sjoaKQhjopS5Obo", "DdtXO2QpGAK3d7grPxf6ESMPb1xlPLyq", "JP08pl", "zRIe8uD7prrSbDm9PBymph8MZXsLH", "Y43ym5tEohkn1qgNEEtErjdhf", "U6AeamgotpLOyTVpJJk3DDe"};
    }

    public C1586cl(ZP r3) {
        this.A07 = r3;
    }

    public final void A00() {
        this.A05 = false;
        this.A04 = false;
        this.A06 = false;
        this.A00 = -1;
    }

    public final void A01(int r7, long r8) {
        this.A00 = r7;
        this.A06 = false;
        boolean r4 = true;
        if (r7 != 182) goto L5;
    L6:
        boolean r3 = true;
    L7:
        this.A05 = r3;
        if (A08[6].length() == 9) goto L16;
        A08[3] = "fo4XDTjRM6hqmIu9QsjgFOFyAGWhhWyT";
        if (r7 != 182) goto L13;
    L11:
        this.A04 = r4;
        this.A01 = 0;
        this.A03 = r8;
        return;
    L13:
        r4 = false;
        goto L11
    L16:
        throw new RuntimeException();
    L5:
        if (r7 == 179) goto L6;
        r3 = false;
        goto L7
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
    public final void A02(long r8, int r10, boolean r11) {
        if (this.A00 != 182) goto L13;
        if (r11 == false) goto L13;
        if (this.A05 == false) goto L13;
        long r4 = this.A03;
        String[] r3 = A08;
        String r5 = r3[1];
        String r6 = r3[7];
        if (r5.length() == r6.length()) goto L17;
        A08[0] = "M66inROcz26ZuKnRt8kTGrBut9qF88s2";
        if (r4 == (-9223372036854775807L)) goto L13;
        int r7 = (int) (r8 - this.A02);
        boolean r9 = this.A06;
        this.A07.AKD(this.A03, r9 ? 1 : 0, r7, r10, null);
        goto L13
    L17:
        throw new RuntimeException();
    L13:
        if (this.A00 == 179) goto L18;
        this.A02 = r8;
        return;
    }

    public final void A03(byte[] r5, int r6, int r7) {
        if (this.A04 == false) goto L17;
        int r3 = (r6 + 1) - this.A01;
        if (r3 >= r7) goto L14;
        int headerOffset = r5[r3];
        if (((headerOffset & 192) >> 6) != 0) goto L13;
        boolean r4 = true;
    L9:
        this.A06 = r4;
        String[] r8 = A08;
        String r9 = r8[5];
        String r10 = r8[4];
        int r11 = r9.length();
        int headerOffset2 = r10.length();
        if (r11 == headerOffset2) goto L16;
        A08[2] = "nMD11EbpAEAyrDpemBVmV7Uqp1";
        this.A04 = false;
        return;
    L16:
        throw new RuntimeException();
    L13:
        r4 = false;
        goto L9
    L14:
        this.A01 += r7 - r6;
        return;
    }
}
