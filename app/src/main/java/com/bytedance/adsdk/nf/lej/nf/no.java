package com.bytedance.adsdk.nf.lej.nf;

/* JADX INFO: loaded from: classes2.dex */
public final enum no extends Enum<no> {
    private static final /* synthetic */ no[] lej = null;
    public static final no nf = null;
    public static final no qam = null;

    static {
        no r3 = new no("LINEAR", 0);
        qam = r3;
        no r4 = new no("RADIAL", 1);
        nf = r4;
        lej = new no[]{r3, r4};
    }

    private no(String r3, int r4) {
        super(r3, r4);
    }

    public static no valueOf(String r3) {
        return (no) Enum.valueOf(no.class, r3);
    }

    public static no[] values() {
        return (no[]) lej.clone();
    }
}
