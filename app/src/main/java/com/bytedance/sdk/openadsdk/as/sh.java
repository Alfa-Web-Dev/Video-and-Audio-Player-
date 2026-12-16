package com.bytedance.sdk.openadsdk.as;

import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final enum sh extends Enum<sh> {
    private static final Map<String, sh> lej = null;
    private static final Map<Integer, sh> nf = null;
    public static final sh qam = null;
    private static final /* synthetic */ sh[] wc = null;
    private final String[] jdl;
    private final int[] sh;

    static {
        sh r3 = new sh("UTF8", 0, 26, new String[]{"UTF-8"});
        qam = r3;
        wc = new sh[]{r3};
        nf = new HashMap();
        lej = new HashMap();
        sh[] r4 = values();
        int r5 = r4.length;
        int r6 = 0;
    L3:
        if (r6 >= r5) goto L13;
        sh r7 = r4[r6];
        if (Charset.isSupported(r7.name()) == false) goto L12;
        int[] r8 = r7.sh;
        int r9 = r8.length;
        int r10 = 0;
    L7:
        if (r10 >= r9) goto L9;
        nf.put(Integer.valueOf(r8[r10]), r7);
        r10 = r10 + 1;
        goto L7
    L9:
        lej.put(r7.name(), r7);
        String[] r11 = r7.jdl;
        int r12 = r11.length;
        int r13 = 0;
    L10:
        if (r13 >= r12) goto L12;
        lej.put(r11[r13], r7);
        r13 = r13 + 1;
    L12:
        r6 = r6 + 1;
        goto L3
    }

    private sh(String r3, int r4, int r5, String... r6) {
        super(r3, r4);
        this.sh = new int[]{r5};
        this.jdl = r6;
    }

    public static sh valueOf(String r3) {
        return (sh) Enum.valueOf(sh.class, r3);
    }

    public static sh[] values() {
        return (sh[]) wc.clone();
    }

    public int qam() {
        return this.sh[0];
    }

    public static sh qam(Charset r3) {
        return lej.get(r3.name());
    }
}
