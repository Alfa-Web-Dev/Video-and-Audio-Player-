package com.bytedance.adsdk.ugeno.yoga;

/* JADX INFO: loaded from: classes2.dex */
public final enum sh extends Enum<sh> {
    private static final /* synthetic */ sh[] dvi = null;
    public static final sh jdl = null;
    public static final sh lej = null;
    public static final sh nf = null;
    public static final sh no = null;
    public static final sh qam = null;
    public static final sh qgq = null;
    public static final sh sh = null;
    public static final sh wc = null;
    public static final sh xi = null;
    private final int nih;

    static {
        qam = new sh("LEFT", 0, 0);
        nf = new sh("TOP", 1, 1);
        lej = new sh("RIGHT", 2, 2);
        sh = new sh("BOTTOM", 3, 3);
        jdl = new sh("START", 4, 4);
        wc = new sh("END", 5, 5);
        no = new sh("HORIZONTAL", 6, 6);
        qgq = new sh("VERTICAL", 7, 7);
        xi = new sh("ALL", 8, 8);
        dvi = nf();
    }

    private sh(String r3, int r4, int r5) {
        super(r3, r4);
        this.nih = r5;
    }

    private static /* synthetic */ sh[] nf() {
        return new sh[]{qam, nf, lej, sh, jdl, wc, no, qgq, xi};
    }

    public static sh valueOf(String r3) {
        return (sh) Enum.valueOf(sh.class, r3);
    }

    public static sh[] values() {
        return (sh[]) dvi.clone();
    }

    public int qam() {
        return this.nih;
    }
}
