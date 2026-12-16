package com.bytedance.adsdk.ugeno.yoga;

import com.google.android.gms.cast.MediaError;

/* JADX INFO: loaded from: classes2.dex */
@com.bytedance.adsdk.ugeno.yoga.qam.qam
public final enum YogaLogLevel extends Enum<YogaLogLevel> {
    public static final YogaLogLevel jdl = null;
    public static final YogaLogLevel lej = null;
    public static final YogaLogLevel nf = null;
    public static final YogaLogLevel qam = null;
    private static final /* synthetic */ YogaLogLevel[] qgq = null;
    public static final YogaLogLevel sh = null;
    public static final YogaLogLevel wc = null;
    private final int no;

    static {
        qam = new YogaLogLevel(MediaError.ERROR_TYPE_ERROR, 0, 0);
        nf = new YogaLogLevel("WARN", 1, 1);
        lej = new YogaLogLevel("INFO", 2, 2);
        sh = new YogaLogLevel("DEBUG", 3, 3);
        jdl = new YogaLogLevel("VERBOSE", 4, 4);
        wc = new YogaLogLevel("FATAL", 5, 5);
        qgq = qam();
    }

    private YogaLogLevel(String r3, int r4, int r5) {
        super(r3, r4);
        this.no = r5;
    }

    @com.bytedance.adsdk.ugeno.yoga.qam.qam
    public static YogaLogLevel fromInt(int r3) {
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

    private static /* synthetic */ YogaLogLevel[] qam() {
        return new YogaLogLevel[]{qam, nf, lej, sh, jdl, wc};
    }

    public static YogaLogLevel valueOf(String r3) {
        return (YogaLogLevel) Enum.valueOf(YogaLogLevel.class, r3);
    }

    public static YogaLogLevel[] values() {
        return (YogaLogLevel[]) qgq.clone();
    }
}
