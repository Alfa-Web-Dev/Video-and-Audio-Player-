package com.bytedance.adsdk.nf.qam.nf;

import android.graphics.Path;
import android.graphics.PointF;

/* JADX INFO: loaded from: classes2.dex */
public class xi extends com.bytedance.adsdk.nf.no.qam<PointF> {
    private final com.bytedance.adsdk.nf.no.qam<PointF> dvi;
    private Path nih;

    public xi(com.bytedance.adsdk.nf.no r10, com.bytedance.adsdk.nf.no.qam<PointF> r11) {
        super(r10, r11.qam, r11.nf, r11.lej, r11.sh, r11.jdl, r11.wc, r11.no);
        this.dvi = r11;
        qam();
    }

    Path nf() {
        return this.nih;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void qam() {
        T r3 = this.nf;
        if (r3 == 0) goto L9;
        T r4 = this.qam;
        if (r4 == 0) goto L9;
        if (((PointF) r4).equals(((PointF) r3).x, ((PointF) r3).y) == false) goto L9;
        boolean r5 = true;
    L10:
        T r6 = this.qam;
        if (r6 == 0) goto L17;
        T r7 = this.nf;
        if (r7 == 0) goto L18;
        if (r5 == true) goto L19;
        com.bytedance.adsdk.nf.no.qam<PointF> r8 = this.dvi;
        this.nih = com.bytedance.adsdk.nf.wc.wc.qam((PointF) r6, (PointF) r7, r8.qgq, r8.xi);
        return;
    L19:
        return;
    L18:
        return;
    L17:
        return;
    L9:
        r5 = false;
        goto L10
    }
}
