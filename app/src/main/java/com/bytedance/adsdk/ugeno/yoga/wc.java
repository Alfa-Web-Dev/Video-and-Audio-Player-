package com.bytedance.adsdk.ugeno.yoga;

/* JADX INFO: loaded from: classes2.dex */
public final enum wc extends Enum<wc> {
    public static final wc jdl = null;
    public static final wc lej = null;
    public static final wc nf = null;
    public static final wc qam = null;
    private static final /* synthetic */ wc[] qgq = null;
    public static final wc sh = null;
    public static final wc wc = null;
    private final int no;

    static {
        qam = new wc("FLEX_START", 0, 0);
        nf = new wc("CENTER", 1, 1);
        lej = new wc("FLEX_END", 2, 2);
        sh = new wc("SPACE_BETWEEN", 3, 3);
        jdl = new wc("SPACE_AROUND", 4, 4);
        wc = new wc("SPACE_EVENLY", 5, 5);
        qgq = nf();
    }

    private wc(String r3, int r4, int r5) {
        super(r3, r4);
        this.no = r5;
    }

    private static /* synthetic */ wc[] nf() {
        return new wc[]{qam, nf, lej, sh, jdl, wc};
    }

    public static wc valueOf(String r3) {
        return (wc) Enum.valueOf(wc.class, r3);
    }

    public static wc[] values() {
        return (wc[]) qgq.clone();
    }

    public int qam() {
        return this.no;
    }

    public static wc qam(int r3) {
        if (r3 == 0) goto L26;
        if (r3 == 1) goto L24;
        if (r3 == 2) goto L22;
        if (r3 == 3) goto L20;
        if (r3 == 4) goto L18;
        if (r3 != 5) goto L16;
        return wc;
    L16:
        throw new IllegalArgumentException("Unknown enum value: ".concat(String.valueOf(r3)));
    L18:
        return jdl;
    L20:
        return sh;
    L22:
        return lej;
    L24:
        return nf;
    L26:
        return qam;
    }

    public static wc qam(String r3) {
        r3.getClass();
        byte r4 = -1;
        switch(r3.hashCode()) {
            case -1364013995: goto L26;
            case -932331738: goto L22;
            case -814425728: goto L18;
            case 1384876188: goto L14;
            case 1682480591: goto L10;
            case 1744442261: goto L6;
            default: goto L29;
        };
    L29:
        switch(r4) {
            case 0: goto L43;
            case 1: goto L41;
            case 2: goto L39;
            case 3: goto L37;
            case 4: goto L35;
            case 5: goto L33;
            default: goto L31;
        };
    L31:
        throw new IllegalArgumentException("Unknown enum value: ".concat(r3));
    L33:
        return lej;
    L35:
        return sh;
    L37:
        return qam;
    L39:
        return wc;
    L41:
        return jdl;
    L43:
        return nf;
    L6:
        if (r3.equals("flex_end") == false) goto L29;
        r4 = 5;
        goto L29
    L10:
        if (r3.equals("space_between") == false) goto L29;
        r4 = 4;
        goto L29
    L14:
        if (r3.equals("flex_start") == false) goto L29;
        r4 = 3;
        goto L29
    L18:
        if (r3.equals("space_evenly") == false) goto L29;
        r4 = 2;
        goto L29
    L22:
        if (r3.equals("space_around") == false) goto L29;
        r4 = 1;
        goto L29
    L26:
        if (r3.equals("center") == false) goto L29;
        r4 = 0;
        goto L29
    }
}
