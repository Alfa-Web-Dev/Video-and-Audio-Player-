package com.bytedance.sdk.openadsdk.core.widget;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import com.bytedance.sdk.openadsdk.utils.yfq;

/* JADX INFO: loaded from: classes3.dex */
public class sh {
    public static Drawable nf() {
        GradientDrawable r3 = new GradientDrawable();
        r3.setShape(0);
        r3.setCornerRadius(yfq.nf(com.bytedance.sdk.openadsdk.core.xp.qam(), 44.0f));
        r3.setStroke(yfq.nf(com.bytedance.sdk.openadsdk.core.xp.qam(), 1.0f), Color.parseColor("#33FFFFFF"));
        r3.setColor(Color.parseColor("#99333333"));
        return r3;
    }

    public static Drawable qam() {
        GradientDrawable r3 = new GradientDrawable();
        r3.setShape(1);
        r3.setStroke(yfq.nf(com.bytedance.sdk.openadsdk.core.xp.qam(), 1.0f), Color.parseColor("#33FFFFFF"));
        r3.setColor(Color.parseColor("#99333333"));
        return r3;
    }
}
