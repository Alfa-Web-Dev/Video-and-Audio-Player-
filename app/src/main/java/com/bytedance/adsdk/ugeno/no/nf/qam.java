package com.bytedance.adsdk.ugeno.no.nf;

import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public class qam implements com.bytedance.adsdk.ugeno.xi.lej.jdl {
    public qam() {
    }

    @Override // com.bytedance.adsdk.ugeno.xi.lej.jdl
    public void qam(View r4, float r5) {
        float r3 = 0.0f;
        if (r5 >= 0.0f) goto L5;
        r3 = r4.getWidth();
    L5:
        float r6 = r4.getHeight() * 0.5f;
        r4.setPivotX(r3);
        r4.setPivotY(r6);
        r4.setRotationY(r5 * 90.0f);
    }
}
