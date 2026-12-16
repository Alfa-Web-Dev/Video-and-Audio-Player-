package com.bytedance.adsdk.ugeno.no.nf;

import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public class nf implements com.bytedance.adsdk.ugeno.xi.lej.jdl {
    public nf() {
    }

    @Override // com.bytedance.adsdk.ugeno.xi.lej.jdl
    public void qam(View r5, float r6) {
        int r3 = r5.getWidth();
        if (r6 >= (-1.0f)) goto L5;
    L12:
        r5.setAlpha(0.0f);
        return;
    L5:
        if (r6 > 1.0f) goto L12;
        if (r6 >= 0.0f) goto L9;
        r5.setTranslationX((-r3) * r6);
    L10:
        r5.setAlpha(Math.max(0.0f, 1.0f - Math.abs(r6)));
        return;
    L9:
        r5.setTranslationX(r3);
        r5.setTranslationX((-r3) * r6);
        goto L10
    }
}
