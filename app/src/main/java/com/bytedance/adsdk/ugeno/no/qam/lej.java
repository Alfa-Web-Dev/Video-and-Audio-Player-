package com.bytedance.adsdk.ugeno.no.qam;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;

/* JADX INFO: loaded from: classes2.dex */
public class lej extends qam {
    public lej(Context r3) {
        super(r3);
    }

    @Override // com.bytedance.adsdk.ugeno.no.qam.qam
    public Drawable nf(int r3) {
        GradientDrawable r4 = new GradientDrawable();
        r4.setShape(0);
        r4.setColor(r3);
        return r4;
    }
}
