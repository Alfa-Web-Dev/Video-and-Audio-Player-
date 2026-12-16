package com.bytedance.adsdk.ugeno.yoga;

/* JADX INFO: loaded from: classes2.dex */
public final enum lej extends Enum<lej> {
    private static final /* synthetic */ lej[] jdl = null;
    public static final lej lej = null;
    public static final lej nf = null;
    public static final lej qam = null;
    private final int sh;

    static {
        qam = new lej("INHERIT", 0, 0);
        nf = new lej("LTR", 1, 1);
        lej = new lej("RTL", 2, 2);
        jdl = nf();
    }

    private lej(String r3, int r4, int r5) {
        super(r3, r4);
        this.sh = r5;
    }

    private static /* synthetic */ lej[] nf() {
        return new lej[]{qam, nf, lej};
    }

    public static lej valueOf(String r3) {
        return (lej) Enum.valueOf(lej.class, r3);
    }

    public static lej[] values() {
        return (lej[]) jdl.clone();
    }

    public int qam() {
        return this.sh;
    }
}
