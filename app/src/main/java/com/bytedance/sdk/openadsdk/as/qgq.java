package com.bytedance.sdk.openadsdk.as;

/* JADX INFO: loaded from: classes3.dex */
public final enum qgq extends Enum<qgq> {
    private static final qgq[] jdl = null;
    public static final qgq lej = null;
    public static final qgq nf = null;
    private static final /* synthetic */ qgq[] no = null;
    public static final qgq qam = null;
    public static final qgq sh = null;
    private final int wc;

    static {
        qgq r3 = new qgq("L", 0, 1);
        qam = r3;
        qgq r4 = new qgq("M", 1, 0);
        nf = r4;
        qgq r5 = new qgq("Q", 2, 3);
        lej = r5;
        qgq r6 = new qgq("H", 3, 2);
        sh = r6;
        no = new qgq[]{r3, r4, r5, r6};
        jdl = new qgq[]{r4, r3, r6, r5};
    }

    private qgq(String r3, int r4, int r5) {
        super(r3, r4);
        this.wc = r5;
    }

    public static qgq valueOf(String r3) {
        return (qgq) Enum.valueOf(qgq.class, r3);
    }

    public static qgq[] values() {
        return (qgq[]) no.clone();
    }

    public int qam() {
        return this.wc;
    }
}
