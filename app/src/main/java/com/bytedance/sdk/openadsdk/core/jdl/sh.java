package com.bytedance.sdk.openadsdk.core.jdl;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class sh extends ImageView {
    public sh(Context r3) {
        super(r3);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int r3, int r4) {
        super.onMeasure(r3, r4);
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams r3) {
        super.setLayoutParams(xi.qam(this, r3));
    }

    @Override // android.view.View
    public void setPadding(int r3, int r4, int r5, int r6) {
        super.setPaddingRelative(r3, r4, r5, r6);
    }

    public sh(Context r3, @Nullable AttributeSet r4) {
        super(r3, r4);
    }

    public sh(Context r3, @Nullable AttributeSet r4, int r5) {
        super(r3, r4, r5);
    }
}
