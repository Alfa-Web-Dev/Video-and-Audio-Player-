package com.bytedance.sdk.component.xi.nf;

import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

/* JADX INFO: loaded from: classes2.dex */
public class nf<V> extends FutureTask<V> implements Comparable<nf<V>> {
    private int nf;
    private int qam;

    public nf(Callable<V> r3, int r4, int r5) {
        super(r3);
        if (r4 != (-1)) goto L6;
        r4 = 5;
    L6:
        this.qam = r4;
        this.nf = r5;
    }

    @Override // java.lang.Comparable
    public /* synthetic */ int compareTo(Object r3) {
        return qam((nf) r3);
    }

    public int qam(nf r3) {
        if (qam() >= r3.qam()) goto L7;
        return 1;
    L7:
        if (qam() <= r3.qam()) goto L10;
        return -1;
    L10:
        return 0;
    }

    public int qam() {
        return this.qam;
    }
}
