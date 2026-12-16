package com.bytedance.sdk.openadsdk.core.model;

/* JADX INFO: loaded from: classes3.dex */
public class no {
    private long lej;
    private int nf;
    private int qam;
    private int sh;

    public no() {
        this.qam = 2;
        this.nf = 1;
        this.sh = -1;
    }

    public void lej(int r3) {
        this.nf = r3;
    }

    public int nf() {
        return this.qam;
    }

    public int qam() {
        return this.sh;
    }

    public long lej() {
        return this.lej;
    }

    public void nf(int r3) {
        this.qam = r3;
    }

    public void qam(int r3) {
        this.sh = r3;
    }

    public void qam(long r3) {
        this.lej = r3;
    }
}
