package com.bytedance.sdk.openadsdk.core.oe.nf.no;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class qam extends com.bytedance.adsdk.ugeno.nih.nf.qam {
    private final com.bytedance.adsdk.ugeno.nih.nf.qam nf;
    private final com.bytedance.adsdk.ugeno.nih.nf.qam qam;

    public qam(Context r4) {
        super(r4);
        com.bytedance.adsdk.ugeno.nih.nf.qam r3 = new com.bytedance.adsdk.ugeno.nih.nf.qam(r4);
        this.qam = r3;
        addView(r3, new FrameLayout.LayoutParams(-1, -1));
        com.bytedance.adsdk.ugeno.nih.nf.qam r5 = new com.bytedance.adsdk.ugeno.nih.nf.qam(r4);
        this.nf = r5;
        r5.setBackgroundColor(0);
        addView(r5, new FrameLayout.LayoutParams(-1, -1));
    }

    public com.bytedance.adsdk.ugeno.nih.nf.qam getMarkView() {
        return this.nf;
    }

    public com.bytedance.adsdk.ugeno.nih.nf.qam getVideoView() {
        return this.qam;
    }

    @Override // android.view.View
    public void setOnClickListener(@Nullable View.OnClickListener r3) {
        this.nf.setOnClickListener(r3);
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public void setOnTouchListener(View.OnTouchListener r3) {
        this.nf.setOnTouchListener(r3);
    }
}
