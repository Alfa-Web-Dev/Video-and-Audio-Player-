package com.bytedance.adsdk.qam.nf.lej.qam;

import com.bytedance.adsdk.qam.nf.nf.qam.jgs;
import java.util.Deque;

/* JADX INFO: loaded from: classes2.dex */
public class qam extends wc {
    public qam() {
    }

    @Override // com.bytedance.adsdk.qam.nf.lej.qam.wc
    public int qam(String r3, int r4, Deque<com.bytedance.adsdk.qam.nf.nf.qam> r5, com.bytedance.adsdk.qam.nf.lej.qam r6) {
        if (',' != qam(r4, r3)) goto L5;
        r5.push(new jgs(com.bytedance.adsdk.qam.nf.sh.sh.jdl));
        return r4 + 1;
    L5:
        return r6.qam(r3, r4, r5);
    }
}
