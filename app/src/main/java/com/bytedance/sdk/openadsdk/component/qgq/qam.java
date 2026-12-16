package com.bytedance.sdk.openadsdk.component.qgq;

/* JADX INFO: loaded from: classes3.dex */
public final class qam {
    private long jdl;
    private long lej;
    private long nf;
    private float qam;
    private boolean sh;

    public qam() {
    }

    public long lej() {
        return this.nf;
    }

    public float nf() {
        return this.qam;
    }

    public void qam(boolean r3) {
        this.sh = r3;
    }

    public long sh() {
        return this.lej;
    }

    public void lej(long r3) {
        this.lej = r3;
    }

    public void nf(long r3) {
        this.nf = r3;
    }

    public long qam() {
        return this.jdl;
    }

    public void qam(long r3) {
        this.jdl = r3;
    }

    public void qam(float r3) {
        StringBuilder r4 = new StringBuilder("setTotalTime() called with: time = [");
        r4.append(r3);
        r4.append("]");
        this.qam = r3;
    }
}
