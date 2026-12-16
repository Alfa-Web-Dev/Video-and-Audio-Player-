package com.bytedance.adsdk.qam.nf.lej.qam;

import com.bytedance.adsdk.qam.nf.nf.qam.rmk;
import java.util.Deque;

/* JADX INFO: loaded from: classes2.dex */
public class qgq extends wc {
    public qgq() {
    }

    @Override // com.bytedance.adsdk.qam.nf.lej.qam.wc
    public int qam(String r7, int r8, Deque<com.bytedance.adsdk.qam.nf.nf.qam> r9, com.bytedance.adsdk.qam.nf.lej.qam r10) {
        if (com.bytedance.adsdk.qam.nf.jdl.qam.sh(qam(r8, r7)) == false) goto L5;
        int r3 = r8 + 1;
        String r11 = new String(new char[]{qam(r8, r7), qam(r3, r7)});
        if (com.bytedance.adsdk.qam.nf.sh.lej.qam(r11) == null) goto L10;
        r9.push(new rmk(com.bytedance.adsdk.qam.nf.sh.lej.qam(r11)));
        return r8 + 2;
    L10:
        String r12 = String.valueOf(qam(r8, r7));
        if (com.bytedance.adsdk.qam.nf.sh.lej.qam(r12) == null) goto L15;
        r9.push(new rmk(com.bytedance.adsdk.qam.nf.sh.lej.qam(r12)));
        return r3;
    L15:
        throw new IllegalArgumentException("Unrecognized:" + r12 + "examine:" + r7.substring(0, r8));
    L5:
        return r10.qam(r7, r8, r9);
    }
}
