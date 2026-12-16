package com.bytedance.adsdk.qam.nf.lej.qam;

import com.bytedance.adsdk.qam.nf.nf.qam.qi;
import java.util.Deque;

/* JADX INFO: loaded from: classes2.dex */
public class no extends wc {
    public no() {
    }

    private boolean qam(String r4, int r5, Deque<com.bytedance.adsdk.qam.nf.nf.qam> r6) {
        if ('-' != qam(r5, r4)) goto L16;
        if (r6.peek() == null) goto L10;
        if (com.bytedance.adsdk.qam.nf.sh.lej.qam(r6.peek().qam()) == true) goto L10;
        return false;
    L10:
        if (com.bytedance.adsdk.qam.nf.jdl.qam.lej(qam(r5 + 1, r4)) == false) goto L14;
        return true;
    L14:
        throw new IllegalArgumentException("Unrecognized - symbol, not a negative number or operator, problem range:" + r4.substring(0, r5));
    L16:
        return com.bytedance.adsdk.qam.nf.jdl.qam.lej(qam(r5, r4));
    }

    @Override // com.bytedance.adsdk.qam.nf.lej.qam.wc
    public int qam(String r5, int r6, Deque<com.bytedance.adsdk.qam.nf.nf.qam> r7, com.bytedance.adsdk.qam.nf.lej.qam r8) {
        if (qam(r5, r6, r7) == true) goto L7;
        return r8.qam(r5, r6, r7);
    L7:
        if (qam(r6, r5) != '-') goto L9;
        int r9 = r6 + 1;
    L10:
        boolean r3 = false;
    L11:
        char r4 = qam(r9, r5);
        if (com.bytedance.adsdk.qam.nf.jdl.qam.lej(r4) == true) goto L21;
        if (r3 == true) goto L16;
        if (r4 == '.') goto L21;
    L16:
        if (r4 == '.') goto L20;
        r7.push(new qi(r5.substring(r6, r9)));
        return r9;
    L20:
        throw new IllegalArgumentException("Illegal negative number format, problem interval:" + r5.substring(r6, r9));
    L21:
        r9 = r9 + 1;
        if (r4 != '.') goto L11;
        r3 = true;
        goto L11
    L9:
        r9 = r6;
        goto L10
    }
}
