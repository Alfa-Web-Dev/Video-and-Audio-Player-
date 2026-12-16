package com.bytedance.adsdk.nf.qam.nf;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class qi extends no<com.bytedance.adsdk.nf.lej.nf> {
    public qi(List<com.bytedance.adsdk.nf.no.qam<com.bytedance.adsdk.nf.lej.nf>> r3) {
        super(r3);
    }

    com.bytedance.adsdk.nf.lej.nf nf(com.bytedance.adsdk.nf.no.qam<com.bytedance.adsdk.nf.lej.nf> r3, float r4) {
        if (this.lej == null) goto L10;
        Float r5 = r3.no;
        if (r5 == null) goto L7;
        r5.getClass();
    L7:
        jdl();
        qgq();
        throw null;
    L10:
        if (r4 != 1.0f) goto L17;
        com.bytedance.adsdk.nf.lej.nf r6 = r3.nf;
        if (r6 == null) goto L17;
        return r6;
    L17:
        return r3.qam;
    }

    @Override // com.bytedance.adsdk.nf.qam.nf.qam
    /* synthetic */ Object qam(com.bytedance.adsdk.nf.no.qam r3, float r4) {
        return nf(r3, r4);
    }
}
