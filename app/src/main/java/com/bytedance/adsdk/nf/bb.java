package com.bytedance.adsdk.nf;

/* JADX INFO: loaded from: classes2.dex */
public final enum bb extends Enum<bb> {
    public static final bb lej = null;
    public static final bb nf = null;
    public static final bb qam = null;
    private static final /* synthetic */ bb[] sh = null;

    /* JADX INFO: renamed from: com.bytedance.adsdk.nf.bb$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] qam = null;

        static {
            int[] r3 = new int[bb.values().length];
            qam = r3;
            r3[bb.nf.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L10:
            qam[bb.lej.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L12:
            qam[bb.qam.ordinal()] = 3;     // Catch: NoSuchFieldError -> L9
            return;
        }
    }

    static {
        bb r3 = new bb("AUTOMATIC", 0);
        qam = r3;
        bb r4 = new bb("HARDWARE", 1);
        nf = r4;
        bb r5 = new bb("SOFTWARE", 2);
        lej = r5;
        sh = new bb[]{r3, r4, r5};
    }

    private bb(String r3, int r4) {
        super(r3, r4);
    }

    public static bb valueOf(String r3) {
        return (bb) Enum.valueOf(bb.class, r3);
    }

    public static bb[] values() {
        return (bb[]) sh.clone();
    }

    public boolean qam(int r5, boolean r6, int r7) {
        int r3 = AnonymousClass1.qam[ordinal()];
        if (r3 != 1) goto L5;
        return false;
    L5:
        if (r3 == 2) goto L17;
        if (r6 == false) goto L11;
        if (r5 >= 28) goto L11;
        return true;
    L11:
        if (r7 <= 4) goto L14;
        return true;
    L14:
        if (r5 > 25) goto L16;
        return true;
    L16:
        return false;
    L17:
        return true;
    }
}
