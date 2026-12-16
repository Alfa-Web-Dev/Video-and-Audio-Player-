package com.bytedance.adsdk.nf.qam.nf;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class sh extends no<Float> {
    public sh(List<com.bytedance.adsdk.nf.no.qam<Float>> r3) {
        super(r3);
    }

    float lej(com.bytedance.adsdk.nf.no.qam<Float> r3, float r4) {
        if (r3.qam == null) goto L13;
        if (r3.nf == null) goto L13;
        if (this.lej == null) goto L9;
        r3.no.getClass();
        sh();
        qgq();
        throw null;
    L9:
        return com.bytedance.adsdk.nf.wc.jdl.qam(r3.wc(), r3.no(), r4);
    L13:
        throw new IllegalStateException("Missing values for keyframe.");
    }

    Float nf(com.bytedance.adsdk.nf.no.qam<Float> r3, float r4) {
        return Float.valueOf(lej(r3, r4));
    }

    @Override // com.bytedance.adsdk.nf.qam.nf.qam
    /* synthetic */ Object qam(com.bytedance.adsdk.nf.no.qam r3, float r4) {
        return nf(r3, r4);
    }

    public float xi() {
        return lej(lej(), jdl());
    }
}
