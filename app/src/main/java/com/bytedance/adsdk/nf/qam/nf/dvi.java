package com.bytedance.adsdk.nf.qam.nf;

import android.graphics.PointF;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class dvi extends no<PointF> {
    private final PointF sh;

    public dvi(List<com.bytedance.adsdk.nf.no.qam<PointF>> r3) {
        super(r3);
        this.sh = new PointF();
    }

    public PointF nf(com.bytedance.adsdk.nf.no.qam<PointF> r3, float r4) {
        return nf(r3, r4, r4, r4);
    }

    @Override // com.bytedance.adsdk.nf.qam.nf.qam
    public /* synthetic */ Object qam(com.bytedance.adsdk.nf.no.qam r3, float r4) {
        return nf(r3, r4);
    }

    protected PointF nf(com.bytedance.adsdk.nf.no.qam<PointF> r4, float r5, float r6, float r7) {
        PointF r8 = r4.qam;
        if (r8 == null) goto L13;
        PointF r3 = r4.nf;
        if (r3 == null) goto L13;
        PointF r9 = r8;
        PointF r10 = r3;
        if (this.lej != null) goto L10;
        PointF r11 = this.sh;
        float r12 = r9.x;
        float r13 = r12 + (r6 * (r10.x - r12));
        float r14 = r9.y;
        r11.set(r13, r14 + (r7 * (r10.y - r14)));
        return this.sh;
    L10:
        r4.no.getClass();
        sh();
        qgq();
        throw null;
    L13:
        throw new IllegalStateException("Missing values for keyframe.");
    }

    @Override // com.bytedance.adsdk.nf.qam.nf.qam
    protected /* synthetic */ Object qam(com.bytedance.adsdk.nf.no.qam r3, float r4, float r5, float r6) {
        return nf(r3, r4, r5, r6);
    }
}
