package com.bytedance.adsdk.ugeno.core;

/* JADX INFO: loaded from: classes2.dex */
public final enum cd extends Enum<cd> {
    private static final /* synthetic */ cd[] as = null;
    public static final cd bb = null;
    public static final cd cd = null;
    public static final cd dvi = null;
    public static final cd jdl = null;
    public static final cd lej = null;
    public static final cd mug = null;
    public static final cd nf = null;
    public static final cd nih = null;
    public static final cd no = null;
    public static final cd oe = null;
    public static final cd qam = null;
    public static final cd qgq = null;
    public static final cd qi = null;
    public static final cd qz = null;
    public static final cd rmk = null;
    public static final cd sh = null;
    public static final cd vpf = null;
    public static final cd wc = null;
    public static final cd xi = null;
    public static final cd xp = null;
    private int ev;
    private String jgs;

    static {
        qam = new cd("UNKNOWN_EVENT", 0, "UNKNOWN_EVENT", 0);
        nf = new cd("TAP_EVENT", 1, "onTap", 1);
        lej = new cd("LONG_TAP_EVENT", 2, "onLongTap", 2);
        sh = new cd("SHAKE_EVENT", 3, "onShake", 3);
        jdl = new cd("TWIST_EVENT", 4, "onTwist", 18);
        wc = new cd("SLIDE_EVENT", 5, "onSlide", 4);
        no = new cd("EXPOSURE_EVENT", 6, "onExposure", 5);
        qgq = new cd("SCROLL_EVENT", 7, "onScroll", 6);
        xi = new cd("PULL_TO_REFRESH_EVENT", 8, "onPullToRefresh", 7);
        nih = new cd("LOAD_MORE_EVENT", 9, "onLoadMore", 8);
        dvi = new cd("TIMER", 10, "onTimer", 9);
        oe = new cd("DELAY", 11, "onDelay", 10);
        mug = new cd("ANIMATION", 12, "onAnimation", 11);
        cd = new cd("VIDEO_PROGRESS", 13, "onVideoProgress", 12);
        qi = new cd("VIDEO_PAUSE", 14, "onVideoPause", 13);
        rmk = new cd("VIDEO_RESUME", 15, "onVideoResume", 14);
        xp = new cd("VIDEO_FINISH", 16, "onVideoFinish", 15);
        qz = new cd("VIDEO_PLAY", 17, "onVideoPlay", 16);
        bb = new cd("DOWN_EVENT", 18, "onDown", 17);
        vpf = new cd("RENDER_SUCCESS", 19, "onRenderSuccess", 22);
        as = nf();
    }

    private cd(String r3, int r4, String r5, int r6) {
        super(r3, r4);
        this.jgs = r5;
        this.ev = r6;
    }

    private static /* synthetic */ cd[] nf() {
        return new cd[]{qam, nf, lej, sh, jdl, wc, no, qgq, xi, nih, dvi, oe, mug, cd, qi, rmk, xp, qz, bb, vpf};
    }

    public static cd valueOf(String r3) {
        return (cd) Enum.valueOf(cd.class, r3);
    }

    public static cd[] values() {
        return (cd[]) as.clone();
    }

    public int qam() {
        return this.ev;
    }

    public static cd qam(String r5) {
        cd[] r3 = values();
        int r4 = r3.length;
        int r6 = 0;
    L3:
        if (r6 >= r4) goto L9;
        cd r7 = r3[r6];
        if (r7.jgs.equals(r5) == true) goto L6;
        r6 = r6 + 1;
        goto L3
    L6:
        return r7;
    L9:
        return qam;
    }
}
