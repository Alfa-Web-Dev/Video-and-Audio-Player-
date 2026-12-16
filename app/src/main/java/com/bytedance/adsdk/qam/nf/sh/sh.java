package com.bytedance.adsdk.qam.nf.sh;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final enum sh extends Enum<sh> implements jdl {
    public static final sh jdl = null;
    public static final sh lej = null;
    public static final sh nf = null;
    public static final sh qam = null;
    private static final /* synthetic */ sh[] qgq = null;
    public static final sh sh = null;
    private static final Map<String, sh> wc = null;
    private final String no;

    static {
        qam = new sh("LEFT_PAREN", 0, "(");
        nf = new sh("RIGHT_PAREN", 1, ")");
        lej = new sh("LEFT_BRACKET", 2, "[");
        sh = new sh("RIGHT_BRACKET", 3, "]");
        jdl = new sh("COMMA", 4, ",");
        qgq = nf();
        HashMap r3 = new HashMap(128);
        wc = r3;
        Iterator r4 = r3.values().iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        sh r5 = (sh) r4.next();
        wc.put(r5.qam(), r5);
        goto L4
    }

    private sh(String r3, int r4, String r5) {
        super(r3, r4);
        this.no = r5;
    }

    private static /* synthetic */ sh[] nf() {
        return new sh[]{qam, nf, lej, sh, jdl};
    }

    public static boolean qam(jdl r3) {
        return r3 instanceof sh;
    }

    public static sh valueOf(String r3) {
        return (sh) Enum.valueOf(sh.class, r3);
    }

    public static sh[] values() {
        return (sh[]) qgq.clone();
    }

    public String qam() {
        return this.no;
    }
}
