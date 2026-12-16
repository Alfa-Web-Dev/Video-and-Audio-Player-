package com.bytedance.adsdk.ugeno.yoga;

/* JADX INFO: loaded from: classes2.dex */
public final enum qam extends Enum<qam> {
    private static final /* synthetic */ qam[] dvi = null;
    public static final qam jdl = null;
    public static final qam lej = null;
    public static final qam nf = null;
    public static final qam no = null;
    public static final qam qam = null;
    public static final qam qgq = null;
    public static final qam sh = null;
    public static final qam wc = null;
    public static final qam xi = null;
    private final int nih;

    static {
        qam = new qam("AUTO", 0, 0);
        nf = new qam("FLEX_START", 1, 1);
        lej = new qam("CENTER", 2, 2);
        sh = new qam("FLEX_END", 3, 3);
        jdl = new qam("STRETCH", 4, 4);
        wc = new qam("BASELINE", 5, 5);
        no = new qam("SPACE_BETWEEN", 6, 6);
        qgq = new qam("SPACE_AROUND", 7, 7);
        xi = new qam("SPACE_EVENLY", 8, 8);
        dvi = nf();
    }

    private qam(String r3, int r4, int r5) {
        super(r3, r4);
        this.nih = r5;
    }

    private static /* synthetic */ qam[] nf() {
        return new qam[]{qam, nf, lej, sh, jdl, wc, no, qgq, xi};
    }

    public static qam valueOf(String r3) {
        return (qam) Enum.valueOf(qam.class, r3);
    }

    public static qam[] values() {
        return (qam[]) dvi.clone();
    }

    public int qam() {
        return this.nih;
    }

    public static qam qam(int r3) {
        switch(r3) {
            case 0: goto L22;
            case 1: goto L20;
            case 2: goto L18;
            case 3: goto L16;
            case 4: goto L14;
            case 5: goto L12;
            case 6: goto L10;
            case 7: goto L8;
            case 8: goto L6;
            default: goto L4;
        };
    L4:
        throw new IllegalArgumentException("Unknown enum value: ".concat(String.valueOf(r3)));
    L6:
        return xi;
    L8:
        return qgq;
    L10:
        return no;
    L12:
        return wc;
    L14:
        return jdl;
    L16:
        return sh;
    L18:
        return lej;
    L20:
        return nf;
    L22:
        return qam;
    }

    public static qam qam(String r3) {
        r3.getClass();
        byte r4 = -1;
        switch(r3.hashCode()) {
            case -1881872635: goto L34;
            case -1720785339: goto L30;
            case -1364013995: goto L26;
            case -932331738: goto L22;
            case 3005871: goto L18;
            case 1384876188: goto L14;
            case 1682480591: goto L10;
            case 1744442261: goto L6;
            default: goto L37;
        };
    L37:
        switch(r4) {
            case 0: goto L55;
            case 1: goto L53;
            case 2: goto L51;
            case 3: goto L49;
            case 4: goto L47;
            case 5: goto L45;
            case 6: goto L43;
            case 7: goto L41;
            default: goto L39;
        };
    L39:
        throw new IllegalArgumentException("Unknown enum value: ".concat(r3));
    L41:
        return sh;
    L43:
        return no;
    L45:
        return nf;
    L47:
        return qam;
    L49:
        return qgq;
    L51:
        return lej;
    L53:
        return wc;
    L55:
        return jdl;
    L6:
        if (r3.equals("flex_end") == false) goto L37;
        r4 = 7;
        goto L37
    L10:
        if (r3.equals("space_between") == false) goto L37;
        r4 = 6;
        goto L37
    L14:
        if (r3.equals("flex_start") == false) goto L37;
        r4 = 5;
        goto L37
    L18:
        if (r3.equals("auto") == false) goto L37;
        r4 = 4;
        goto L37
    L22:
        if (r3.equals("space_around") == false) goto L37;
        r4 = 3;
        goto L37
    L26:
        if (r3.equals("center") == false) goto L37;
        r4 = 2;
        goto L37
    L30:
        if (r3.equals("baseline") == false) goto L37;
        r4 = 1;
        goto L37
    L34:
        if (r3.equals("stretch") == false) goto L37;
        r4 = 0;
        goto L37
    }
}
