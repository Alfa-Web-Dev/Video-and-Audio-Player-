package com.bytedance.adsdk.qam.nf.sh;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final enum qam extends Enum<qam> implements jdl {
    private static final /* synthetic */ qam[] jdl = null;
    public static final qam lej = null;
    public static final qam nf = null;
    public static final qam qam = null;
    private static final Map<String, qam> sh = null;

    static {
        int r3 = 0;
        qam = new qam("TRUE", 0);
        nf = new qam("FALSE", 1);
        lej = new qam("NULL", 2);
        jdl = qam();
        sh = new HashMap(128);
        qam[] r4 = values();
        int r5 = r4.length;
    L3:
        if (r3 >= r5) goto L5;
        qam r6 = r4[r3];
        sh.put(r6.name().toLowerCase(), r6);
        r3 = r3 + 1;
        goto L3
    }

    private qam(String r3, int r4) {
        super(r3, r4);
    }

    private static /* synthetic */ qam[] qam() {
        return new qam[]{qam, nf, lej};
    }

    public static qam valueOf(String r3) {
        return (qam) Enum.valueOf(qam.class, r3);
    }

    public static qam[] values() {
        return (qam[]) jdl.clone();
    }

    public static qam qam(String r3) {
        return sh.get(r3.toLowerCase());
    }
}
