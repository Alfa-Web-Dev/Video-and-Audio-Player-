package com.bytedance.adsdk.qam.nf.lej.qam;

import java.util.Deque;

/* JADX INFO: loaded from: classes2.dex */
public abstract class wc {
    public wc() {
    }

    protected int nf(int r3, String r4) {
    L3:
        if (com.bytedance.adsdk.qam.nf.jdl.qam.qam(qam(r3, r4)) == false) goto L5;
        r3 = r3 + 1;
        goto L3
    L5:
        return r3;
    }

    protected char qam(int r3, String r4) {
        if (r3 < r4.length()) goto L7;
        return 26;
    L7:
        return r4.charAt(r3);
    }

    public abstract int qam(String r3, int r4, Deque<com.bytedance.adsdk.qam.nf.nf.qam> r5, com.bytedance.adsdk.qam.nf.lej.qam r6);
}
