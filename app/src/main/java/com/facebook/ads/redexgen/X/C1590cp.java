package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1590cp {
    public static String[] A0D;
    public int A00;
    public long A01;
    public long A02;
    public long A03;
    public long A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public final ZP A0C;

    static {
        A0D = new String[]{"DTulKQrrWb7WgzZwh16YoEcpy778VgMy", "8EjtzI3HlIz4Pm9zhd0onx8Z3l7fT0K4", "hZG7PFSqDvHFx4aZzCCs", "NrBUNAbcM2tXV0XazOUf6pBtZmmB7BuO", "rw6GjiBqQQJEVkZ86xi8", "BAZaFrCayruuOD7F2KUN0A6FB01Uk5HF", "HWz5uYK1hcLDuQI2yRRFXcETfaJzrjnP", "uIyZjA4SaSm7DVUQlHbIfXLJsnmilllF"};
    }

    public C1590cp(ZP r3) {
        this.A0C = r3;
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
        if (this.A04 != (-9223372036854775807L)) goto L5;
        return;
    L5:
        boolean r4 = this.A0B;
        int r5 = (int) (this.A01 - this.A03);
        this.A0C.AKD(this.A04, r4 ? 1 : 0, r5, r9, null);
    }

    public static boolean A01(int r3) {
        if (32 > r3) goto L7;
        if (r3 > 35) goto L7;
    L8:
        return true;
    L7:
        if (r3 == 39) goto L8;
        return false;
    }

    public static boolean A02(int r3) {
        if (r3 >= 32) goto L5;
    L6:
        return true;
    L5:
        if (r3 == 40) goto L6;
        return false;
    }

    public final void A03() {
        this.A07 = false;
        this.A06 = false;
        this.A05 = false;
        this.A0A = false;
        this.A09 = false;
    }

    public final void A04(long r6, int r8, int r9, long r10, boolean r12) {
        boolean r3 = false;
        this.A06 = false;
        this.A05 = false;
        this.A02 = r10;
        this.A00 = 0;
        this.A01 = r6;
        if (A02(r9) == true) goto L15;
        if (this.A0A == false) goto L12;
        if (this.A09 == true) goto L12;
        if (r12 == false) goto L10;
        A00(r8);
    L10:
        this.A0A = false;
    L12:
        if (A01(r9) == false) goto L15;
        this.A05 = !this.A09;
        this.A09 = true;
    L15:
        if (r9 < 16) goto L27;
        String[] r4 = A0D;
        if (r4[3].charAt(3) == r4[0].charAt(3)) goto L26;
        String[] r5 = A0D;
        r5[3] = "ZCFeQwj13391vHgWRN0b9uu4saTnirie";
        r5[0] = "T77fmyWcZ5yZAw0CyZibU1NLloD5WIOg";
        if (r9 > 21) goto L27;
        boolean r7 = true;
    L21:
        this.A08 = r7;
        if (this.A08 == true) goto L30;
        String[] r11 = A0D;
        if (r11[2].length() != r11[4].length()) goto L26;
        String[] r13 = A0D;
        r13[6] = "4Ocv8JF3GKDeC4mKXjD2s8n1gM1kadkJ";
        r13[1] = "fjNjuBzyWMVUxDoBQ51YAFtOMAzxYHsV";
        if (r9 <= 9) goto L30;
    L31:
        this.A07 = r3;
        return;
    L30:
        r3 = true;
    L26:
        throw new RuntimeException();
    L27:
        r7 = false;
        goto L21
    }

    public final void A05(long r5, int r7, boolean r8) {
        if (this.A09 == true) goto L5;
    L8:
        boolean r3 = this.A05;
        String[] r4 = A0D;
        String r6 = r4[3];
        String r9 = r4[0];
        if (r6.charAt(3) == r9.charAt(3)) goto L20;
        String[] r10 = A0D;
        r10[7] = "0flequyMyfE5xt94RCUdjTeoAwKrmuTb";
        r10[5] = "aoZIho4nWCQ4EPCYRAggXfcopQb3mjtK";
        if (r3 == false) goto L13;
    L14:
        if (r8 == true) goto L16;
    L18:
        this.A03 = this.A01;
        this.A04 = this.A02;
        this.A0B = this.A08;
        this.A0A = true;
        return;
    L16:
        if (this.A0A == false) goto L18;
        A00(r7 + ((int) (r5 - this.A01)));
        goto L18
    L13:
        if (this.A06 == true) goto L14;
        return;
    L20:
        throw new RuntimeException();
    L5:
        if (this.A06 == false) goto L8;
        this.A0B = this.A08;
        this.A09 = false;
    }

    public final void A06(byte[] r3, int r4, int r5) {
        if (this.A07 == false) goto L13;
        int r6 = (r4 + 2) - this.A00;
        if (r6 >= r5) goto L12;
        int headerOffset = r3[r6];
        if ((headerOffset & 128) == 0) goto L11;
        boolean r7 = true;
    L9:
        this.A06 = r7;
        this.A07 = false;
        return;
    L11:
        r7 = false;
        goto L9
    L12:
        this.A00 += r5 - r4;
        return;
    }
}
