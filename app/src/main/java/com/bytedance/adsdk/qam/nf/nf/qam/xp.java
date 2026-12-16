package com.bytedance.adsdk.qam.nf.nf.qam;

/* JADX INFO: loaded from: classes2.dex */
public abstract class xp implements com.bytedance.adsdk.qam.nf.nf.qam {
    protected com.bytedance.adsdk.qam.nf.sh.lej lej;
    protected com.bytedance.adsdk.qam.nf.nf.qam nf;
    protected com.bytedance.adsdk.qam.nf.nf.qam qam;

    protected xp(com.bytedance.adsdk.qam.nf.sh.lej r3) {
        this.lej = r3;
    }

    public void nf(com.bytedance.adsdk.qam.nf.nf.qam r3) {
        this.nf = r3;
    }

    public void qam(com.bytedance.adsdk.qam.nf.nf.qam r3) {
        this.qam = r3;
    }

    public String toString() {
        return nf();
    }

    @Override // com.bytedance.adsdk.qam.nf.nf.qam
    public String nf() {
        return this.qam.nf() + this.lej.qam() + this.nf.nf();
    }

    @Override // com.bytedance.adsdk.qam.nf.nf.qam
    public com.bytedance.adsdk.qam.nf.sh.jdl qam() {
        return com.bytedance.adsdk.qam.nf.sh.wc.qam;
    }
}
