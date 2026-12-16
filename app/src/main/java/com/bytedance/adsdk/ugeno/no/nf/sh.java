package com.bytedance.adsdk.ugeno.no.nf;

import android.text.TextUtils;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public class sh implements com.bytedance.adsdk.ugeno.xi.lej.jdl {
    private String qam;

    public sh() {
    }

    public void qam(String r3) {
        this.qam = r3;
    }

    @Override // com.bytedance.adsdk.ugeno.xi.lej.jdl
    public void qam(View r4, float r5) {
        float r3 = 0.0f;
        if (r5 >= (-1.0f)) goto L5;
    L7:
        r4.setAlpha(0.0f);
    L9:
        if (TextUtils.equals(this.qam, "cube") == true) goto L11;
        return;
    L11:
        if (r5 >= 0.0f) goto L13;
        r3 = r4.getHeight();
    L13:
        r4.setPivotX(r4.getWidth() * 0.5f);
        r4.setPivotY(r3);
        r4.setRotationX(r5 * (-90.0f));
        return;
    L5:
        if (r5 > 1.0f) goto L7;
        r4.setAlpha(1.0f);
        r4.setTranslationX(r4.getWidth() * (-r5));
        r4.setTranslationY(r4.getHeight() * r5);
        goto L9
    }
}
