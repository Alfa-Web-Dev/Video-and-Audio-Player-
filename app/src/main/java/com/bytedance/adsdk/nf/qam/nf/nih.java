package com.bytedance.adsdk.nf.qam.nf;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class nih extends no<PointF> {
    private final float[] jdl;
    private xi no;
    private final PointF sh;
    private final PathMeasure wc;

    public nih(List<? extends com.bytedance.adsdk.nf.no.qam<PointF>> r3) {
        super(r3);
        this.sh = new PointF();
        this.jdl = new float[2];
        this.wc = new PathMeasure();
    }

    public PointF nf(com.bytedance.adsdk.nf.no.qam<PointF> r5, float r6) {
        xi r3 = (xi) r5;
        Path r4 = r3.nf();
        if (r4 != null) goto L7;
        return r5.qam;
    L7:
        if (this.lej == null) goto L9;
        r3.no.getClass();
        sh();
        qgq();
        throw null;
    L9:
        if (this.no == r3) goto L11;
        this.wc.setPath(r4, false);
        this.no = r3;
    L11:
        PathMeasure r7 = this.wc;
        r7.getPosTan(r6 * r7.getLength(), this.jdl, null);
        PointF r8 = this.sh;
        float[] r9 = this.jdl;
        r8.set(r9[0], r9[1]);
        return this.sh;
    }

    @Override // com.bytedance.adsdk.nf.qam.nf.qam
    public /* synthetic */ Object qam(com.bytedance.adsdk.nf.no.qam r3, float r4) {
        return nf(r3, r4);
    }
}
