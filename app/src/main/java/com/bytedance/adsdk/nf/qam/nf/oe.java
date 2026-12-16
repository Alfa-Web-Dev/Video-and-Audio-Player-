package com.bytedance.adsdk.nf.qam.nf;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class oe extends no<com.bytedance.adsdk.nf.no.lej> {
    private final com.bytedance.adsdk.nf.no.lej sh;

    public oe(List<com.bytedance.adsdk.nf.no.qam<com.bytedance.adsdk.nf.no.lej>> r3) {
        super(r3);
        this.sh = new com.bytedance.adsdk.nf.no.lej();
    }

    public com.bytedance.adsdk.nf.no.lej nf(com.bytedance.adsdk.nf.no.qam<com.bytedance.adsdk.nf.no.lej> r5, float r6) {
        com.bytedance.adsdk.nf.no.lej r3 = r5.qam;
        if (r3 == null) goto L13;
        com.bytedance.adsdk.nf.no.lej r4 = r5.nf;
        if (r4 == null) goto L13;
        com.bytedance.adsdk.nf.no.lej r7 = r3;
        com.bytedance.adsdk.nf.no.lej r8 = r4;
        if (this.lej != null) goto L10;
        this.sh.qam(com.bytedance.adsdk.nf.wc.jdl.qam(r7.qam(), r8.qam(), r6), com.bytedance.adsdk.nf.wc.jdl.qam(r7.nf(), r8.nf(), r6));
        return this.sh;
    L10:
        r5.no.getClass();
        sh();
        qgq();
        throw null;
    L13:
        throw new IllegalStateException("Missing values for keyframe.");
    }

    @Override // com.bytedance.adsdk.nf.qam.nf.qam
    public /* synthetic */ Object qam(com.bytedance.adsdk.nf.no.qam r3, float r4) {
        return nf(r3, r4);
    }
}
