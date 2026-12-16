package com.bytedance.adsdk.nf.qam.nf;

import android.graphics.Path;
import com.bytedance.adsdk.nf.qam.qam.bb;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class mug extends qam<com.bytedance.adsdk.nf.lej.nf.cd, Path> {
    private final Path jdl;
    private final com.bytedance.adsdk.nf.lej.nf.cd sh;
    private List<bb> wc;

    public mug(List<com.bytedance.adsdk.nf.no.qam<com.bytedance.adsdk.nf.lej.nf.cd>> r3) {
        super(r3);
        this.sh = new com.bytedance.adsdk.nf.lej.nf.cd();
        this.jdl = new Path();
    }

    public Path nf(com.bytedance.adsdk.nf.no.qam<com.bytedance.adsdk.nf.lej.nf.cd> r3, float r4) {
        this.sh.qam(r3.qam, r3.nf, r4);
        com.bytedance.adsdk.nf.lej.nf.cd r5 = this.sh;
        List<bb> r6 = this.wc;
        if (r6 == null) goto L7;
        int r7 = r6.size() - 1;
    L5:
        if (r7 < 0) goto L7;
        r5 = this.wc.get(r7).qam(r5);
        r7 = r7 - 1;
    L7:
        com.bytedance.adsdk.nf.wc.jdl.qam(r5, this.jdl);
        return this.jdl;
    }

    @Override // com.bytedance.adsdk.nf.qam.nf.qam
    public /* synthetic */ Path qam(com.bytedance.adsdk.nf.no.qam<com.bytedance.adsdk.nf.lej.nf.cd> r3, float r4) {
        return nf(r3, r4);
    }

    public void qam(List<bb> r3) {
        this.wc = r3;
    }
}
