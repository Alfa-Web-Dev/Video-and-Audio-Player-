package com.bytedance.sdk.openadsdk.core.oe.nf.sh;

import android.content.Context;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes3.dex */
public class qam extends com.bytedance.adsdk.ugeno.nih.nf.qam {
    private final com.bytedance.adsdk.ugeno.nih.nf.qam qam;

    public qam(Context r3) {
        super(r3);
        com.bytedance.adsdk.ugeno.nih.nf.qam r4 = new com.bytedance.adsdk.ugeno.nih.nf.qam(r3);
        this.qam = r4;
        addView(r4, new FrameLayout.LayoutParams(-1, -1));
    }

    public com.bytedance.adsdk.ugeno.nih.nf.qam getPlayableView() {
        return this.qam;
    }
}
