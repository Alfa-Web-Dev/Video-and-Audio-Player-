package com.bytedance.sdk.openadsdk.ev;

/* JADX INFO: loaded from: classes3.dex */
public final enum sh extends Enum<sh> {
    public static final sh jdl = null;
    public static final sh lej = null;
    public static final sh nf = null;
    public static final sh no = null;
    public static final sh qam = null;
    public static final sh sh = null;
    public static final sh wc = null;
    private static final /* synthetic */ sh[] xi = null;
    private String qgq;

    static {
        sh r3 = new sh("TYPE_2G", 0, "2g");
        qam = r3;
        sh r4 = new sh("TYPE_3G", 1, "3g");
        nf = r4;
        sh r5 = new sh("TYPE_4G", 2, "4g");
        lej = r5;
        sh r6 = new sh("TYPE_5G", 3, "5g");
        sh = r6;
        sh r7 = new sh("TYPE_WIFI", 4, "wifi");
        jdl = r7;
        sh r8 = new sh("TYPE_MOBILE", 5, "mobile");
        wc = r8;
        sh r9 = new sh("TYPE_UNKNOWN", 6, "unknown");
        no = r9;
        xi = new sh[]{r3, r4, r5, r6, r7, r8, r9};
    }

    private sh(String r3, int r4, String r5) {
        super(r3, r4);
        this.qgq = r5;
    }

    public static sh valueOf(String r3) {
        return (sh) Enum.valueOf(sh.class, r3);
    }

    public static sh[] values() {
        return (sh[]) xi.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.qgq;
    }
}
