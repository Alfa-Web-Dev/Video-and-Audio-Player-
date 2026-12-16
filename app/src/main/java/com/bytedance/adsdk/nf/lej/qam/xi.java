package com.bytedance.adsdk.nf.lej.qam;

import android.graphics.PointF;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class xi implements mug<PointF, PointF> {
    private final nf nf;
    private final nf qam;

    public xi(nf r3, nf r4) {
        this.qam = r3;
        this.nf = r4;
    }

    @Override // com.bytedance.adsdk.nf.lej.qam.mug
    public List<com.bytedance.adsdk.nf.no.qam<PointF>> lej() {
        throw new UnsupportedOperationException("Cannot call getKeyframes on AnimatableSplitDimensionPathValue.");
    }

    @Override // com.bytedance.adsdk.nf.lej.qam.mug
    public boolean nf() {
        if (this.qam.nf() == true) goto L5;
        return false;
    L5:
        if (this.nf.nf() == false) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // com.bytedance.adsdk.nf.lej.qam.mug
    public com.bytedance.adsdk.nf.qam.nf.qam<PointF, PointF> qam() {
        return new com.bytedance.adsdk.nf.qam.nf.cd(this.qam.qam(), this.nf.qam());
    }
}
