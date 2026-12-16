package com.bytedance.sdk.openadsdk.as;

/* JADX INFO: loaded from: classes3.dex */
public final enum cd extends Enum<cd> {
    public static final cd jdl = null;
    public static final cd lej = null;
    public static final cd nf = null;
    public static final cd qam = null;
    public static final cd sh = null;
    public static final cd wc = null;
    private static final /* synthetic */ cd[] xi = null;
    private final int[] no;
    private final int qgq;

    static {
        cd r3 = new cd("NUMERIC", 0, new int[]{10, 12, 14}, 1);
        qam = r3;
        cd r4 = new cd("ALPHANUMERIC", 1, new int[]{9, 11, 13}, 2);
        nf = r4;
        cd r5 = new cd("BYTE", 2, new int[]{8, 16, 16}, 4);
        lej = r5;
        cd r6 = new cd("ECI", 3, new int[]{0, 0, 0}, 7);
        sh = r6;
        cd r7 = new cd("KANJI", 4, new int[]{8, 10, 12}, 8);
        jdl = r7;
        cd r8 = new cd("FNC1_FIRST_POSITION", 5, new int[]{0, 0, 0}, 5);
        wc = r8;
        xi = new cd[]{r3, r4, r5, r6, r7, r8};
    }

    private cd(String r3, int r4, int[] r5, int r6) {
        super(r3, r4);
        this.no = r5;
        this.qgq = r6;
    }

    public static cd valueOf(String r3) {
        return (cd) Enum.valueOf(cd.class, r3);
    }

    public static cd[] values() {
        return (cd[]) xi.clone();
    }

    public int qam(bb r3) {
        int r4 = r3.qam();
        if (r4 > 9) goto L6;
        char r5 = 0;
    L10:
        return this.no[r5];
    L6:
        if (r4 > 26) goto L8;
        r5 = 1;
        goto L10
    L8:
        r5 = 2;
        goto L10
    }

    public int qam() {
        return this.qgq;
    }
}
