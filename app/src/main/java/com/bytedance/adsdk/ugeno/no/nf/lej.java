package com.bytedance.adsdk.ugeno.no.nf;

import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public class lej implements com.bytedance.adsdk.ugeno.xi.lej.jdl {
    final float nf;
    final float qam;

    public lej() {
        this.qam = 0.8f;
        this.nf = 0.5f;
    }

    @Override // com.bytedance.adsdk.ugeno.xi.lej.jdl
    public void qam(View r6, float r7) {
        if (r7 >= 0.0f) goto L6;
        float r3 = 0.19999999f;
    L5:
        float r4 = (r3 * r7) + 1.0f;
        if (r7 >= 0.0f) goto L10;
        float r5 = 0.5f;
    L9:
        float r8 = (r7 * r5) + 1.0f;
        if (r7 >= 0.0f) goto L13;
        r6.setPivotX(r6.getWidth());
        r6.setPivotY(r6.getHeight() / 2);
    L14:
        r6.setScaleX(r4);
        r6.setScaleY(r4);
        r6.setAlpha(Math.abs(r8));
        return;
    L13:
        r6.setPivotX(0.0f);
        r6.setPivotY(r6.getHeight() / 2);
        goto L14
    L10:
        r5 = -0.5f;
        goto L9
    L6:
        r3 = -0.19999999f;
        goto L5
    }
}
