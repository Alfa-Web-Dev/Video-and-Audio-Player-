package com.bytedance.sdk.component.nf.qam.nf;

/* JADX INFO: loaded from: classes2.dex */
final class jdl {
    boolean jdl;
    int lej;
    int nf;
    jdl no;
    final byte[] qam;
    boolean sh;
    jdl wc;

    jdl() {
        this.qam = new byte[8192];
        this.jdl = true;
        this.sh = false;
    }

    public final jdl nf() {
        jdl r3 = this.wc;
        if (r3 == this) goto L5;
        jdl r4 = r3;
    L6:
        jdl r5 = this.no;
        if (r5 == null) goto L9;
        r5.wc = r3;
    L9:
        jdl r6 = this.wc;
        if (r6 == null) goto L12;
        r6.no = r5;
    L12:
        this.wc = null;
        this.no = null;
        return r4;
    L5:
        r4 = null;
        goto L6
    }

    final jdl qam() {
        this.sh = true;
        return new jdl(this.qam, this.nf, this.lej, true, false);
    }

    public final jdl qam(jdl r3) {
        r3.no = this;
        r3.wc = this.wc;
        this.wc.no = r3;
        this.wc = r3;
        return r3;
    }

    jdl(byte[] r3, int r4, int r5, boolean r6, boolean r7) {
        this.qam = r3;
        this.nf = r4;
        this.lej = r5;
        this.sh = r6;
        this.jdl = r7;
    }
}
