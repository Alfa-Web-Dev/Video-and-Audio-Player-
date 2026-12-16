package com.bytedance.adsdk.qam.nf.lej.qam;

import com.bytedance.adsdk.qam.nf.nf.qam.ev;
import java.util.Deque;

/* JADX INFO: loaded from: classes2.dex */
public class lej extends wc {
    public lej() {
    }

    @Override // com.bytedance.adsdk.qam.nf.lej.qam.wc
    public int qam(String r3, int r4, Deque<com.bytedance.adsdk.qam.nf.nf.qam> r5, com.bytedance.adsdk.qam.nf.lej.qam r6) {
        char r7 = qam(r4, r3);
        if (com.bytedance.adsdk.qam.nf.jdl.qam.nf(r7) == true) goto L9;
        if (r7 == '$') goto L9;
        return r6.qam(r3, r4, r5);
    L9:
        return qam(r3, r4, r5);
    }

    private int qam(String r5, int r6, Deque<com.bytedance.adsdk.qam.nf.nf.qam> r7) {
        int r3 = 0;
    L3:
        int r4 = r3 + r6;
        char r8 = qam(r4, r5);
        if (com.bytedance.adsdk.qam.nf.jdl.qam.nf(r8) == true) goto L24;
        if (com.bytedance.adsdk.qam.nf.jdl.qam.lej(r8) == true) goto L24;
        if ('.' == r8) goto L24;
        if ('[' == r8) goto L24;
        if (']' == r8) goto L24;
        if ('_' == r8) goto L24;
        if ('$' == r8) goto L24;
        String r9 = r5.substring(r6, r4);
        if (com.bytedance.adsdk.qam.nf.sh.qam.qam(r9) == null) goto L22;
        r7.push(new com.bytedance.adsdk.qam.nf.nf.qam.no(r9));
        return r4;
    L22:
        r7.push(new ev(r9));
        return r4;
    L24:
        r3 = r3 + 1;
        goto L3
    }
}
