package com.bytedance.adsdk.nf.qam.qam;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class jgs implements com.bytedance.adsdk.nf.qam.nf.qam.InterfaceC0035qam, lej {
    private final com.bytedance.adsdk.nf.qam.nf.qam<?, Float> jdl;
    private final List<com.bytedance.adsdk.nf.qam.nf.qam.InterfaceC0035qam> lej;
    private final boolean nf;
    private final com.bytedance.adsdk.nf.qam.nf.qam<?, Float> no;
    private final String qam;
    private final com.bytedance.adsdk.nf.lej.nf.bb.qam sh;
    private final com.bytedance.adsdk.nf.qam.nf.qam<?, Float> wc;

    public jgs(com.bytedance.adsdk.nf.lej.lej.qam r3, com.bytedance.adsdk.nf.lej.nf.bb r4) {
        this.lej = new ArrayList();
        this.qam = r4.qam();
        this.nf = r4.wc();
        this.sh = r4.nf();
        com.bytedance.adsdk.nf.qam.nf.qam<Float, Float> r5 = r4.sh().qam();
        this.jdl = r5;
        com.bytedance.adsdk.nf.qam.nf.qam<Float, Float> r6 = r4.lej().qam();
        this.wc = r6;
        com.bytedance.adsdk.nf.qam.nf.qam<Float, Float> r7 = r4.jdl().qam();
        this.no = r7;
        r3.qam(r5);
        r3.qam(r6);
        r3.qam(r7);
        r5.qam(this);
        r6.qam(this);
        r7.qam(this);
    }

    public com.bytedance.adsdk.nf.qam.nf.qam<?, Float> jdl() {
        return this.no;
    }

    public com.bytedance.adsdk.nf.qam.nf.qam<?, Float> lej() {
        return this.jdl;
    }

    com.bytedance.adsdk.nf.lej.nf.bb.qam nf() {
        return this.sh;
    }

    @Override // com.bytedance.adsdk.nf.qam.qam.lej
    public void qam(List<lej> r3, List<lej> r4) {
    }

    public com.bytedance.adsdk.nf.qam.nf.qam<?, Float> sh() {
        return this.wc;
    }

    public boolean wc() {
        return this.nf;
    }

    @Override // com.bytedance.adsdk.nf.qam.nf.qam.InterfaceC0035qam
    public void qam() {
        int r3 = 0;
    L4:
        if (r3 >= this.lej.size()) goto L6;
        this.lej.get(r3).qam();
        r3 = r3 + 1;
        goto L4
    }

    void qam(com.bytedance.adsdk.nf.qam.nf.qam.InterfaceC0035qam r3) {
        this.lej.add(r3);
    }
}
