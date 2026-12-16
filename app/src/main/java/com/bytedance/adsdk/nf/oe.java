package com.bytedance.adsdk.nf;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class oe<V> {
    private final Throwable nf;
    private final V qam;

    public oe(V r3) {
        this.qam = r3;
        this.nf = null;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof oe) == true) goto L8;
        return false;
    L8:
        oe r6 = (oe) r5;
        if (qam() == null) goto L14;
        if (qam().equals(r6.qam()) == false) goto L14;
        return true;
    L14:
        if (nf() != null) goto L16;
    L19:
        return false;
    L16:
        if (r6.nf() == null) goto L19;
        return nf().toString().equals(nf().toString());
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{qam(), nf()});
    }

    public Throwable nf() {
        return this.nf;
    }

    public V qam() {
        return this.qam;
    }

    public oe(Throwable r3) {
        this.nf = r3;
        this.qam = null;
    }
}
