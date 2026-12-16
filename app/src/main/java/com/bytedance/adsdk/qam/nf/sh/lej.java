package com.bytedance.adsdk.qam.nf.sh;

import androidx.webkit.ProxyConfig;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final enum lej extends Enum<lej> implements jdl {
    public static final lej cd = null;
    public static final lej dvi = null;
    public static final lej jdl = null;
    public static final lej lej = null;
    public static final lej mug = null;
    public static final lej nf = null;
    public static final lej nih = null;
    public static final lej no = null;
    public static final lej oe = null;
    public static final lej qam = null;
    public static final lej qgq = null;
    public static final lej qi = null;
    private static final Map<String, lej> rmk = null;
    public static final lej sh = null;
    private static final /* synthetic */ lej[] vpf = null;
    public static final lej wc = null;
    public static final lej xi = null;
    private static final Set<lej> xp = null;
    private final int bb;
    private final String qz;

    static {
        int r3 = 0;
        qam = new lej("QUESTION", 0, "?", 0);
        nf = new lej("COLON", 1, ":", 0);
        lej = new lej("DOUBLE_AMP", 2, "&&", 1);
        sh = new lej("DOUBLE_BAR", 3, "||", 1);
        jdl = new lej("EQ", 4, "==", 2);
        wc = new lej("GT", 5, ">", 2);
        no = new lej("LT", 6, "<", 2);
        qgq = new lej("LT_EQ", 7, "<=", 2);
        xi = new lej("GT_EQ", 8, ">=", 2);
        nih = new lej("NOT_EQ", 9, "!=", 2);
        dvi = new lej("PLUS", 10, "+", 3);
        oe = new lej("MINUS", 11, "-", 3);
        mug = new lej("MULTI", 12, ProxyConfig.MATCH_ALL_SCHEMES, 4);
        cd = new lej("DIVISION", 13, "/", 4);
        qi = new lej("MOD", 14, "%", 4);
        vpf = lej();
        rmk = new HashMap(128);
        xp = new HashSet();
        lej[] r4 = values();
        int r5 = r4.length;
    L3:
        if (r3 >= r5) goto L5;
        lej r6 = r4[r3];
        rmk.put(r6.qam(), r6);
        xp.add(r6);
        r3 = r3 + 1;
        goto L3
    }

    private lej(String r3, int r4, String r5, int r6) {
        super(r3, r4);
        this.qz = r5;
        this.bb = r6;
    }

    private static /* synthetic */ lej[] lej() {
        return new lej[]{qam, nf, lej, sh, jdl, wc, no, qgq, xi, nih, dvi, oe, mug, cd, qi};
    }

    public static lej qam(String r3) {
        return rmk.get(r3);
    }

    public static lej valueOf(String r3) {
        return (lej) Enum.valueOf(lej.class, r3);
    }

    public static lej[] values() {
        return (lej[]) vpf.clone();
    }

    public int nf() {
        return this.bb;
    }

    public static boolean qam(jdl r3) {
        return r3 instanceof lej;
    }

    public String qam() {
        return this.qz;
    }
}
