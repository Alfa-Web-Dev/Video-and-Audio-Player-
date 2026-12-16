package com.bytedance.sdk.openadsdk.as;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class xp {
    private final List<nih> nf;
    private final xi qam;

    public xp(xi r4) {
        this.qam = r4;
        ArrayList r3 = new ArrayList();
        this.nf = r3;
        r3.add(new nih(r4, new int[]{1}));
    }

    private nih qam(int r8) {
        if (r8 < this.nf.size()) goto L8;
        List<nih> r3 = this.nf;
        nih r4 = r3.get(r3.size() - 1);
        int r5 = this.nf.size();
    L5:
        if (r5 > r8) goto L8;
        xi r6 = this.qam;
        r4 = r4.nf(new nih(r6, new int[]{1, r6.qam((r5 - 1) + r6.nf())}));
        this.nf.add(r4);
        r5 = r5 + 1;
    L8:
        return this.nf.get(r8);
    }

    public void qam(int[] r7, int r8) {
        if (r8 == 0) goto L13;
        int r3 = r7.length - r8;
        if (r3 <= 0) goto L11;
        nih r4 = qam(r8);
        int[] r5 = new int[r3];
        System.arraycopy(r7, 0, r5, 0, r3);
        int[] r6 = new nih(this.qam, r5).qam(r8, 1).lej(r4)[1].qam();
        int r9 = r8 - r6.length;
        int r10 = 0;
    L6:
        if (r10 >= r9) goto L8;
        r7[r3 + r10] = 0;
        r10 = r10 + 1;
        goto L6
    L8:
        System.arraycopy(r6, 0, r7, r3 + r9, r6.length);
        return;
    L11:
        throw new IllegalArgumentException("No data bytes provided");
    L13:
        throw new IllegalArgumentException("No error correction bytes");
    }
}
