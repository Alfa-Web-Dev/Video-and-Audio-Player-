package com.bytedance.sdk.openadsdk.core.mug.lej;

/* JADX INFO: loaded from: classes3.dex */
public final enum nf extends Enum<nf> {
    public static final nf jdl = null;
    public static final nf lej = null;
    public static final nf nf = null;
    private static final /* synthetic */ nf[] nih = null;
    public static final nf no = null;
    public static final nf qam = null;
    public static final nf qgq = null;
    public static final nf sh = null;
    public static final nf wc = null;
    public static final nf xi = null;

    static {
        nf r3 = new nf("ERRORCODE", 0);
        qam = r3;
        nf r4 = new nf("CONTENTPLAYHEAD", 1);
        nf = r4;
        nf r5 = new nf("CACHEBUSTING", 2);
        lej = r5;
        nf r6 = new nf("ASSETURI", 3);
        sh = r6;
        nf r7 = new nf("TIMESTAMP", 4);
        jdl = r7;
        nf r8 = new nf("APPBUNDLE", 5);
        wc = r8;
        nf r9 = new nf("PLAYERSTATE", 6);
        no = r9;
        nf r10 = new nf("SERVERSIDE", 7);
        qgq = r10;
        nf r11 = new nf("__MRC_IMPRESSION_ID__", 8);
        xi = r11;
        nih = new nf[]{r3, r4, r5, r6, r7, r8, r9, r10, r11};
    }

    private nf(String r3, int r4) {
        super(r3, r4);
    }

    public static nf valueOf(String r3) {
        return (nf) Enum.valueOf(nf.class, r3);
    }

    public static nf[] values() {
        return (nf[]) nih.clone();
    }
}
