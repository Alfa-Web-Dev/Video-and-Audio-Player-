package com.bytedance.sdk.component.no.qam.sh.nf;

/* JADX INFO: loaded from: classes2.dex */
public class qam {
    private int nf;
    private int qam;

    qam(int r3, int r4, long r5) {
        if (r4 < r3) goto L7;
        this.qam = r3;
        this.nf = r4;
        return;
    L7:
        throw new IllegalStateException("atMostBatchSendCount should meet a condition (atMostBatchSendCount >= maxCacheCount)");
    }

    public static qam lej() {
        return new qam(1, 100, 172800000);
    }

    public int nf() {
        return this.nf;
    }

    public int qam() {
        return this.qam;
    }

    public static qam qam(int r3, int r4) {
        return new qam(r3, r4, 172800000);
    }
}
