package com.bytedance.adsdk.ugeno.yoga;

/* JADX INFO: loaded from: classes2.dex */
public final enum cd extends Enum<cd> {
    private static final /* synthetic */ cd[] jdl = null;
    public static final cd lej = null;
    public static final cd nf = null;
    public static final cd qam = null;
    private final int sh;

    static {
        qam = new cd("NO_WRAP", 0, 0);
        nf = new cd("WRAP", 1, 1);
        lej = new cd("WRAP_REVERSE", 2, 2);
        jdl = nf();
    }

    private cd(String r3, int r4, int r5) {
        super(r3, r4);
        this.sh = r5;
    }

    private static /* synthetic */ cd[] nf() {
        return new cd[]{qam, nf, lej};
    }

    public static cd valueOf(String r3) {
        return (cd) Enum.valueOf(cd.class, r3);
    }

    public static cd[] values() {
        return (cd[]) jdl.clone();
    }

    public int qam() {
        return this.sh;
    }

    public static cd qam(int r3) {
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

    public static cd qam(String r3) {
        String r4 = r3.toLowerCase();
        r4.getClass();
        byte r5 = -1;
        switch(r4.hashCode()) {
            case -1039592053: goto L14;
            case 3657802: goto L10;
            case 491642861: goto L6;
            default: goto L17;
        };
    L17:
        switch(r5) {
            case 0: goto L25;
            case 1: goto L23;
            case 2: goto L21;
            default: goto L19;
        };
    L19:
        throw new IllegalArgumentException("Unknown enum value: ".concat(r4));
    L21:
        return lej;
    L23:
        return nf;
    L25:
        return qam;
    L6:
        if (r4.equals("wrap_reverse") == false) goto L17;
        r5 = 2;
        goto L17
    L10:
        if (r4.equals("wrap") == false) goto L17;
        r5 = 1;
        goto L17
    L14:
        if (r4.equals("nowrap") == false) goto L17;
        r5 = 0;
        goto L17
    }
}
