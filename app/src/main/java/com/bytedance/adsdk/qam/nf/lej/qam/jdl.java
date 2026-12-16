package com.bytedance.adsdk.qam.nf.lej.qam;

import java.util.Deque;

/* JADX INFO: loaded from: classes2.dex */
public class jdl extends wc {
    public jdl() {
    }

    @Override // com.bytedance.adsdk.qam.nf.lej.qam.wc
    public int qam(String r4, int r5, Deque<com.bytedance.adsdk.qam.nf.nf.qam> r6, com.bytedance.adsdk.qam.nf.lej.qam r7) {
        int r3 = r5;
    L3:
        char r8 = qam(r3, r4);
        if (com.bytedance.adsdk.qam.nf.jdl.qam.nf(r8) == true) goto L14;
        if (com.bytedance.adsdk.qam.nf.jdl.qam.lej(r8) == true) goto L14;
        if (r8 != '(') goto L11;
        r6.push(new com.bytedance.adsdk.qam.nf.nf.qam.nih(r4.substring(r5, r3)));
        return r3 + 1;
    L11:
        return r7.qam(r4, r5, r6);
    L14:
        r3 = r3 + 1;
        goto L3
    }
}
