package com.bytedance.adsdk.qam.nf.sh;

/* JADX INFO: loaded from: classes2.dex */
public final enum wc extends Enum<wc> implements jdl {
    public static final wc dvi = null;
    public static final wc jdl = null;
    public static final wc lej = null;
    public static final wc nf = null;
    public static final wc nih = null;
    public static final wc no = null;
    private static final /* synthetic */ wc[] oe = null;
    public static final wc qam = null;
    public static final wc qgq = null;
    public static final wc sh = null;
    public static final wc wc = null;
    public static final wc xi = null;

    static {
        qam = new wc("OPERATOR_RESULT", 0);
        nf = new wc("BRACKET", 1);
        lej = new wc("VARIABLE", 2);
        sh = new wc("PROPERTY", 3);
        jdl = new wc("METHOD", 4);
        wc = new wc("STRING", 5);
        no = new wc("NUMBER", 6);
        qgq = new wc("TYPE", 7);
        xi = new wc("TYPE_ENUM", 8);
        nih = new wc("ENUM", 9);
        dvi = new wc("CONSTANT", 10);
        oe = qam();
    }

    private wc(String r3, int r4) {
        super(r3, r4);
    }

    private static /* synthetic */ wc[] qam() {
        return new wc[]{qam, nf, lej, sh, jdl, wc, no, qgq, xi, nih, dvi};
    }

    public static wc valueOf(String r3) {
        return (wc) Enum.valueOf(wc.class, r3);
    }

    public static wc[] values() {
        return (wc[]) oe.clone();
    }
}
