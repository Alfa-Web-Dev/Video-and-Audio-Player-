package com.bytedance.sdk.openadsdk.xp;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class nf {
    public static int jdl = 3;
    public static int lej = 1;
    public static int nf = 0;
    public static int qam = -1;
    public static int sh = 2;
    private long nih;
    private long no;
    private long qgq;
    private int wc;
    private final List<lej> xi;

    static {
    }

    public nf() {
        this.wc = qam;
        this.no = 0;
        this.qgq = 0;
        this.xi = new ArrayList();
        this.nih = 0;
    }

    public void lej(long r4) {
        int r3 = this.wc;
        if (r3 == qam) goto L11;
        int r5 = sh;
        if (r3 != r5) goto L7;
        return;
    L7:
        if (r3 == jdl) goto L13;
        this.wc = r5;
        this.nih = r4;
        return;
    L13:
        return;
    }

    public void nf(long r3) {
        int r4 = this.wc;
        if (r4 == qam) goto L9;
        int r5 = jdl;
        if (r4 == r5) goto L10;
        this.wc = r5;
        this.qgq = r3;
        return;
    L10:
        return;
    }

    public void qam(long r3) {
        this.wc = nf;
        this.no = r3;
    }

    public void sh(long r5) {
        int r3 = this.wc;
        if (r3 != qam) goto L5;
        return;
    L5:
        if (r3 != sh) goto L10;
        this.wc = lej;
        this.xi.add(new lej(this.nih, r5));
        this.nih = 0;
        return;
    }

    public long qam(long r12, long r14) {
        long r3 = this.qgq;
        if (r3 != 0) goto L5;
    L7:
        Iterator<lej> r4 = this.xi.iterator();
        int r5 = 0;
    L9:
        if (r4.hasNext() == false) goto L17;
        lej r6 = r4.next();
        if (r6.nf() <= r12) goto L9;
        if (r12 >= r6.qam()) goto L16;
        long r7 = r5;
        long r8 = r6.nf() - r6.qam();
    L15:
        r5 = (int) (r7 + r8);
        goto L9
    L16:
        r7 = r5;
        r8 = r6.nf() - r12;
        goto L15
    L17:
        long r9 = this.no;
        if (r9 >= r12) goto L32;
        long r10 = this.nih;
        if (r10 != 0) goto L22;
        r10 = this.qgq;
        if (r10 != 0) goto L24;
        long r15 = r14 - r12;
    L31:
        return r15 - ((long) r5);
    L24:
        return (r10 - r12) - ((long) r5);
    L22:
        if (r10 > r12) goto L24;
        return 0;
    L32:
        long r13 = this.nih;
        if (r13 != 0) goto L35;
        r13 = this.qgq;
        if (r13 != 0) goto L37;
        r15 = r14 - r9;
    L37:
        return (r13 - r9) - ((long) r5);
    L35:
        if (r13 > r9) goto L37;
        return 0;
    L5:
        if (r12 <= r3) goto L7;
        return 0;
    }

    public int qam() {
        return this.wc;
    }
}
