package com.bytedance.sdk.openadsdk.as;

import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class rmk {
    public rmk() {
    }

    public nf qam(String r5, int r6, int r7, Map<wc, ?> r8) throws vpf {
        if (r5.isEmpty() == true) goto L19;
        if (r6 < 0) goto L17;
        if (r7 < 0) goto L17;
        qgq r3 = qgq.qam;
        int r4 = 4;
        if (r8 == null) goto L15;
        wc r9 = wc.qam;
        if (r8.containsKey(r9) == false) goto L11;
        r3 = qgq.valueOf(r8.get(r9).toString());
    L11:
        wc r10 = wc.lej;
        if (r8.containsKey(r10) == false) goto L15;
        r4 = Integer.parseInt(r8.get(r10).toString());
    L15:
        return qam(no.qam(r5, r3, r8), r6, r7, r4);
    L17:
        throw new IllegalArgumentException("Requested dimensions are too small: " + r6 + 'x' + r7);
    L19:
        throw new IllegalArgumentException("Found empty contents");
    }

    private static nf qam(qi r9, int r10, int r11, int r12) {
        lej r13 = r9.qam();
        if (r13 == null) goto L15;
        int r3 = r13.nf();
        int r4 = r13.qam();
        int r14 = r12 * 2;
        int r5 = r3 + r14;
        int r15 = r14 + r4;
        int r16 = Math.max(r10, r5);
        int r17 = Math.max(r11, r15);
        int r18 = Math.min(r16 / r5, r17 / r15);
        int r6 = (r16 - (r3 * r18)) / 2;
        int r7 = (r17 - (r4 * r18)) / 2;
        nf r8 = new nf(r16, r17);
        int r19 = 0;
    L5:
        if (r19 >= r4) goto L13;
        int r20 = 0;
        int r21 = r6;
    L7:
        if (r20 >= r3) goto L12;
        if (r13.qam(r20, r19) != 1) goto L11;
        r8.qam(r21, r7, r18, r18);
    L11:
        r20 = r20 + 1;
        r21 = r21 + r18;
        goto L7
    L12:
        r19 = r19 + 1;
        r7 = r7 + r18;
        goto L5
    L13:
        return r8;
    L15:
        throw new IllegalStateException();
    }
}
