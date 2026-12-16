package com.bytedance.sdk.openadsdk.core.model;

/* JADX INFO: loaded from: classes3.dex */
public class jgs {
    private String lej;
    private long nf;
    private long qam;

    public jgs() {
        this.qam = 10000;
        this.nf = 10000;
        this.lej = "";
    }

    public String lej() {
        return this.lej;
    }

    public long nf() {
        return this.nf;
    }

    public long qam() {
        return this.qam;
    }

    public void nf(long r3) {
        if (r3 >= 0) goto L6;
        this.nf = 20;
        return;
    L6:
        this.nf = r3;
    }

    public void qam(long r3) {
        if (r3 > 0) goto L6;
        this.qam = 10;
        return;
    L6:
        this.qam = r3;
    }

    public void qam(String r3) {
        this.lej = r3;
    }
}
