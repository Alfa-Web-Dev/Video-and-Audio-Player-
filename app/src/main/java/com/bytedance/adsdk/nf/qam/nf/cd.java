package com.bytedance.adsdk.nf.qam.nf;

import android.graphics.PointF;
import java.util.Collections;

/* JADX INFO: loaded from: classes2.dex */
public class cd extends qam<PointF, PointF> {
    protected com.bytedance.adsdk.nf.no.nf<Float> jdl;
    private final PointF no;
    private final qam<Float, Float> qgq;
    protected com.bytedance.adsdk.nf.no.nf<Float> sh;
    private final PointF wc;
    private final qam<Float, Float> xi;

    public cd(qam<Float, Float> r3, qam<Float, Float> r4) {
        super(Collections.EMPTY_LIST);
        this.wc = new PointF();
        this.no = new PointF();
        this.qgq = r3;
        this.xi = r4;
        qam(qgq());
    }

    PointF nf(com.bytedance.adsdk.nf.no.qam<PointF> r3, float r4) {
        if (this.sh == null) goto L10;
        if (this.qgq.lej() == null) goto L10;
        this.qgq.jdl();
        throw null;
    L10:
        if (this.jdl != null) goto L12;
    L16:
        this.no.set(this.wc.x, 0.0f);
        PointF r5 = this.no;
        r5.set(r5.x, this.wc.y);
        return this.no;
    L12:
        if (this.xi.lej() == null) goto L16;
        this.xi.jdl();
        throw null;
    }

    @Override // com.bytedance.adsdk.nf.qam.nf.qam
    public /* synthetic */ PointF no() {
        return xi();
    }

    @Override // com.bytedance.adsdk.nf.qam.nf.qam
    /* synthetic */ PointF qam(com.bytedance.adsdk.nf.no.qam<PointF> r3, float r4) {
        return nf(r3, r4);
    }

    public PointF xi() {
        return nf(null, 0.0f);
    }

    @Override // com.bytedance.adsdk.nf.qam.nf.qam
    public void qam(float r3) {
        this.qgq.qam(r3);
        this.xi.qam(r3);
        this.wc.set(this.qgq.no().floatValue(), this.xi.no().floatValue());
        int r4 = 0;
    L4:
        if (r4 >= this.qam.size()) goto L6;
        this.qam.get(r4).qam();
        r4 = r4 + 1;
        goto L4
    }
}
