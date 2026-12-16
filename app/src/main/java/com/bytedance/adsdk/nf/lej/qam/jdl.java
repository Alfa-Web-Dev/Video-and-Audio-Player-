package com.bytedance.adsdk.nf.lej.qam;

import android.graphics.PointF;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class jdl implements mug<PointF, PointF> {
    private final List<com.bytedance.adsdk.nf.no.qam<PointF>> qam;

    public jdl(List<com.bytedance.adsdk.nf.no.qam<PointF>> r3) {
        this.qam = r3;
    }

    @Override // com.bytedance.adsdk.nf.lej.qam.mug
    public List<com.bytedance.adsdk.nf.no.qam<PointF>> lej() {
        return this.qam;
    }

    @Override // com.bytedance.adsdk.nf.lej.qam.mug
    public boolean nf() {
        if (this.qam.size() == 1) goto L5;
    L7:
        return false;
    L5:
        if (this.qam.get(0).jdl() == false) goto L7;
        return true;
    }

    @Override // com.bytedance.adsdk.nf.lej.qam.mug
    public com.bytedance.adsdk.nf.qam.nf.qam<PointF, PointF> qam() {
        if (this.qam.get(0).jdl() == false) goto L7;
        return new com.bytedance.adsdk.nf.qam.nf.dvi(this.qam);
    L7:
        return new com.bytedance.adsdk.nf.qam.nf.nih(this.qam);
    }
}
