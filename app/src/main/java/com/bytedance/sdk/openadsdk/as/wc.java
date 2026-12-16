package com.bytedance.sdk.openadsdk.as;

/* JADX INFO: loaded from: classes3.dex */
public final enum wc extends Enum<wc> {
    public static final wc jdl = null;
    public static final wc lej = null;
    public static final wc nf = null;
    public static final wc no = null;
    public static final wc qam = null;
    private static final /* synthetic */ wc[] qgq = null;
    public static final wc sh = null;
    public static final wc wc = null;

    static {
        wc r3 = new wc("ERROR_CORRECTION", 0);
        qam = r3;
        wc r4 = new wc("CHARACTER_SET", 1);
        nf = r4;
        wc r5 = new wc("MARGIN", 2);
        lej = r5;
        wc r6 = new wc("QR_VERSION", 3);
        sh = r6;
        wc r7 = new wc("QR_MASK_PATTERN", 4);
        jdl = r7;
        wc r8 = new wc("QR_COMPACT", 5);
        wc = r8;
        wc r9 = new wc("GS1_FORMAT", 6);
        no = r9;
        qgq = new wc[]{r3, r4, r5, r6, r7, r8, r9};
    }

    private wc(String r3, int r4) {
        super(r3, r4);
    }

    public static wc valueOf(String r3) {
        return (wc) Enum.valueOf(wc.class, r3);
    }

    public static wc[] values() {
        return (wc[]) qgq.clone();
    }
}
