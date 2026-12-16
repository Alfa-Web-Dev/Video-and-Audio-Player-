package com.bytedance.sdk.openadsdk.core.model;

/* JADX INFO: loaded from: classes3.dex */
public class dvi {
    public boolean jdl;
    public boolean lej;
    public boolean nf;
    public boolean qam;
    public boolean sh;
    public boolean wc;

    public dvi() {
        this.qam = true;
        this.nf = true;
        this.lej = true;
        this.sh = true;
        this.jdl = true;
        this.wc = true;
    }

    public String toString() {
        return "ClickArea{clickUpperContentArea=" + this.qam + ", clickUpperNonContentArea=" + this.nf + ", clickLowerContentArea=" + this.lej + ", clickLowerNonContentArea=" + this.sh + ", clickButtonArea=" + this.jdl + ", clickVideoArea=" + this.wc + '}';
    }
}
