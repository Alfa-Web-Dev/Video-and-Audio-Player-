package com.bytedance.adsdk.qam.nf.lej.qam;

import com.bytedance.adsdk.qam.nf.nf.qam.vpf;
import java.util.Deque;

/* JADX INFO: loaded from: classes2.dex */
public class nf extends wc {
    public nf() {
    }

    @Override // com.bytedance.adsdk.qam.nf.lej.qam.wc
    public int qam(String r5, int r6, Deque<com.bytedance.adsdk.qam.nf.nf.qam> r7, com.bytedance.adsdk.qam.nf.lej.qam r8) {
        if ('\'' != qam(r6, r5)) goto L5;
        int r9 = r6 + 1;
        int r3 = r5.length();
        int r4 = r9;
    L7:
        if (r4 >= r3) goto L12;
        if (qam(r4, r5) == '\'') goto L12;
        r4 = r4 + 1;
    L12:
        if (qam(r4, r5) != '\'') goto L16;
        r7.push(new vpf(r5.substring(r9, r4)));
        return r4 + 1;
    L16:
        throw new com.bytedance.adsdk.qam.qam.qam("String expression not surrounded by '", r5.substring(r6));
    L5:
        return r8.qam(r5, r6, r7);
    }
}
