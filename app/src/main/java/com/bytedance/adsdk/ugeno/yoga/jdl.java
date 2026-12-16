package com.bytedance.adsdk.ugeno.yoga;

/* JADX INFO: loaded from: classes2.dex */
public final enum jdl extends Enum<jdl> {
    public static final jdl lej = null;
    public static final jdl nf = null;
    public static final jdl qam = null;
    public static final jdl sh = null;
    private static final /* synthetic */ jdl[] wc = null;
    private final int jdl;

    static {
        qam = new jdl("COLUMN", 0, 0);
        nf = new jdl("COLUMN_REVERSE", 1, 1);
        lej = new jdl("ROW", 2, 2);
        sh = new jdl("ROW_REVERSE", 3, 3);
        wc = nf();
    }

    private jdl(String r3, int r4, int r5) {
        super(r3, r4);
        this.jdl = r5;
    }

    private static /* synthetic */ jdl[] nf() {
        return new jdl[]{qam, nf, lej, sh};
    }

    public static jdl valueOf(String r3) {
        return (jdl) Enum.valueOf(jdl.class, r3);
    }

    public static jdl[] values() {
        return (jdl[]) wc.clone();
    }

    public int qam() {
        return this.jdl;
    }

    public static jdl qam(int r3) {
        if (r3 == 0) goto L18;
        if (r3 == 1) goto L16;
        if (r3 == 2) goto L14;
        if (r3 != 3) goto L12;
        return sh;
    L12:
        throw new IllegalArgumentException("Unknown enum value: ".concat(String.valueOf(r3)));
    L14:
        return lej;
    L16:
        return nf;
    L18:
        return qam;
    }

    public static jdl qam(String r3) {
        r3.getClass();
        byte r4 = -1;
        switch(r3.hashCode()) {
            case -1781065991: goto L18;
            case -1354837162: goto L14;
            case -207799939: goto L10;
            case 113114: goto L6;
            default: goto L21;
        };
    L21:
        switch(r4) {
            case 0: goto L31;
            case 1: goto L29;
            case 2: goto L27;
            case 3: goto L25;
            default: goto L23;
        };
    L23:
        throw new IllegalArgumentException("Unknown enum value: ".concat(r3));
    L25:
        return lej;
    L27:
        return sh;
    L29:
        return qam;
    L31:
        return nf;
    L6:
        if (r3.equals("row") == false) goto L21;
        r4 = 3;
        goto L21
    L10:
        if (r3.equals("row_reverse") == false) goto L21;
        r4 = 2;
        goto L21
    L14:
        if (r3.equals("column") == false) goto L21;
        r4 = 1;
        goto L21
    L18:
        if (r3.equals("column_reverse") == false) goto L21;
        r4 = 0;
        goto L21
    }
}
