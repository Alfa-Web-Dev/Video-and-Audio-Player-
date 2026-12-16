package com.bytedance.sdk.openadsdk.core.oe.nf.lej;

import android.content.Context;
import com.bytedance.adsdk.nf.wc;
import com.bytedance.adsdk.ugeno.jdl;

/* JADX INFO: loaded from: classes3.dex */
public class nf extends wc {
    private jdl qam;

    public nf(Context r3) {
        super(r3);
    }

    @Override // com.bytedance.adsdk.nf.wc, android.widget.ImageView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        jdl r3 = this.qam;
        if (r3 == null) goto L6;
        r3.no();
        return;
    }

    @Override // com.bytedance.adsdk.nf.wc, android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        jdl r3 = this.qam;
        if (r3 == null) goto L6;
        r3.qgq();
        return;
    }

    public void qam(jdl r3) {
        this.qam = r3;
    }
}
