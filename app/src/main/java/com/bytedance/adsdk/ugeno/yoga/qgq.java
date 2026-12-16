package com.bytedance.adsdk.ugeno.yoga;

/* JADX INFO: loaded from: classes2.dex */
public final enum qgq extends Enum<qgq> {
    private static final /* synthetic */ qgq[] jdl = null;
    public static final qgq lej = null;
    public static final qgq nf = null;
    public static final qgq qam = null;
    private final int sh;

    static {
        qam = new qgq("UNDEFINED", 0, 0);
        nf = new qgq("EXACTLY", 1, 1);
        lej = new qgq("AT_MOST", 2, 2);
        jdl = qam();
    }

    private qgq(String r3, int r4, int r5) {
        super(r3, r4);
        this.sh = r5;
    }

    private static /* synthetic */ qgq[] qam() {
        return new qgq[]{qam, nf, lej};
    }

    public static qgq valueOf(String r3) {
        return (qgq) Enum.valueOf(qgq.class, r3);
    }

    public static qgq[] values() {
        return (qgq[]) jdl.clone();
    }

    public static qgq qam(int r3) {
        if (r3 == 0) goto L14;
        if (r3 == 1) goto L12;
        if (r3 != 2) goto L10;
        return lej;
    L10:
        throw new IllegalArgumentException("Unknown enum value: ".concat(String.valueOf(r3)));
    L12:
        return nf;
    L14:
        return qam;
    }
}
