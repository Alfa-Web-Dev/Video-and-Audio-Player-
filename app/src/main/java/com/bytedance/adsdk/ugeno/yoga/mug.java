package com.bytedance.adsdk.ugeno.yoga;

import com.facebook.appevents.codeless.internal.Constants;

/* JADX INFO: loaded from: classes2.dex */
public final enum mug extends Enum<mug> {
    private static final /* synthetic */ mug[] jdl = null;
    public static final mug lej = null;
    public static final mug nf = null;
    public static final mug qam = null;
    private final int sh;

    static {
        qam = new mug("STATIC", 0, 0);
        nf = new mug("RELATIVE", 1, 1);
        lej = new mug("ABSOLUTE", 2, 2);
        jdl = nf();
    }

    private mug(String r3, int r4, int r5) {
        super(r3, r4);
        this.sh = r5;
    }

    private static /* synthetic */ mug[] nf() {
        return new mug[]{qam, nf, lej};
    }

    public static mug valueOf(String r3) {
        return (mug) Enum.valueOf(mug.class, r3);
    }

    public static mug[] values() {
        return (mug[]) jdl.clone();
    }

    public int qam() {
        return this.sh;
    }

    public static mug qam(int r3) {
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

    public static mug qam(String r3) {
        r3.getClass();
        byte r4 = -1;
        switch(r3.hashCode()) {
            case -892481938: goto L14;
            case -554435892: goto L10;
            case 1728122231: goto L6;
            default: goto L17;
        };
    L17:
        switch(r4) {
            case 0: goto L25;
            case 1: goto L23;
            case 2: goto L21;
            default: goto L19;
        };
    L19:
        throw new IllegalArgumentException("Unknown enum value: ".concat(r3));
    L21:
        return lej;
    L23:
        return nf;
    L25:
        return qam;
    L6:
        if (r3.equals(Constants.PATH_TYPE_ABSOLUTE) == false) goto L17;
        r4 = 2;
        goto L17
    L10:
        if (r3.equals(Constants.PATH_TYPE_RELATIVE) == false) goto L17;
        r4 = 1;
        goto L17
    L14:
        if (r3.equals("static") == false) goto L17;
        r4 = 0;
        goto L17
    }
}
