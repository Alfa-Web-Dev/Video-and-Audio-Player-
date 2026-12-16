package com.bytedance.sdk.component.qgq.lej;

/* JADX INFO: loaded from: classes2.dex */
public class jdl {
    public long lej;
    public int nf;
    public boolean qam;

    public jdl() {
        this.qam = false;
        this.nf = 10;
        this.lej = 1800000;
    }

    public String toString() {
        return "NetDomainConfig{enable=" + this.qam + ", failCount=" + this.nf + ", intervalMs=" + this.lej + '}';
    }
}
