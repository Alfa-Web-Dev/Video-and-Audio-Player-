package com.bytedance.adsdk.nf.qam.nf;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class nf extends no<Integer> {
    public nf(List<com.bytedance.adsdk.nf.no.qam<Integer>> r3) {
        super(r3);
    }

    public int lej(com.bytedance.adsdk.nf.no.qam<Integer> r3, float r4) {
        if (r3.qam == null) goto L13;
        if (r3.nf == null) goto L13;
        if (this.lej == null) goto L9;
        r3.no.getClass();
        sh();
        qgq();
        throw null;
    L9:
        return com.bytedance.adsdk.nf.wc.nf.qam(com.bytedance.adsdk.nf.wc.jdl.nf(r4, 0.0f, 1.0f), r3.qam.intValue(), r3.nf.intValue());
    L13:
        throw new IllegalStateException("Missing values for keyframe.");
    }

    Integer nf(com.bytedance.adsdk.nf.no.qam<Integer> r3, float r4) {
        return Integer.valueOf(lej(r3, r4));
    }

    @Override // com.bytedance.adsdk.nf.qam.nf.qam
    /* synthetic */ Object qam(com.bytedance.adsdk.nf.no.qam r3, float r4) {
        return nf(r3, r4);
    }

    public int xi() {
        return lej(lej(), jdl());
    }
}
