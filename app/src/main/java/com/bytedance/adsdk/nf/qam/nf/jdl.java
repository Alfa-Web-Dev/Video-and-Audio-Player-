package com.bytedance.adsdk.nf.qam.nf;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class jdl extends no<com.bytedance.adsdk.nf.lej.nf.sh> {
    private final com.bytedance.adsdk.nf.lej.nf.sh sh;

    public jdl(List<com.bytedance.adsdk.nf.no.qam<com.bytedance.adsdk.nf.lej.nf.sh>> r3) {
        super(r3);
        int r4 = 0;
        com.bytedance.adsdk.nf.lej.nf.sh r5 = r3.get(0).qam;
        if (r5 == null) goto L6;
        r4 = r5.lej();
    L6:
        this.sh = new com.bytedance.adsdk.nf.lej.nf.sh(new float[r4], new int[r4]);
    }

    com.bytedance.adsdk.nf.lej.nf.sh nf(com.bytedance.adsdk.nf.no.qam<com.bytedance.adsdk.nf.lej.nf.sh> r3, float r4) {
        this.sh.qam(r3.qam, r3.nf, r4);
        return this.sh;
    }

    @Override // com.bytedance.adsdk.nf.qam.nf.qam
    /* synthetic */ Object qam(com.bytedance.adsdk.nf.no.qam r3, float r4) {
        return nf(r3, r4);
    }
}
