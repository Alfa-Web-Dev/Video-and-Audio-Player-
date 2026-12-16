package com.bytedance.adsdk.nf.sh;

/* JADX INFO: loaded from: classes2.dex */
public final enum lej extends Enum<lej> {
    public static final lej nf = null;
    public static final lej qam = null;
    private static final /* synthetic */ lej[] sh = null;
    public final String lej;

    static {
        lej r3 = new lej("JSON", 0, ".json");
        qam = r3;
        lej r4 = new lej("ZIP", 1, ".zip");
        nf = r4;
        sh = new lej[]{r3, r4};
    }

    private lej(String r3, int r4, String r5) {
        super(r3, r4);
        this.lej = r5;
    }

    public static lej valueOf(String r3) {
        return (lej) Enum.valueOf(lej.class, r3);
    }

    public static lej[] values() {
        return (lej[]) sh.clone();
    }

    public String qam() {
        return ".temp" + this.lej;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.lej;
    }
}
