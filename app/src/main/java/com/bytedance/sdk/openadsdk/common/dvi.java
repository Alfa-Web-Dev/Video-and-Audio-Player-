package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import com.bytedance.sdk.openadsdk.utils.yfq;

/* JADX INFO: loaded from: classes3.dex */
public class dvi {
    private com.bytedance.sdk.openadsdk.core.jdl.qgq jdl;
    private com.bytedance.sdk.openadsdk.core.widget.xi lej;
    protected Context nf;
    protected View qam;
    private com.bytedance.sdk.openadsdk.core.widget.qz sh;

    public dvi(Context r3) {
        this.nf = r3;
        this.qam = jdl();
    }

    private View jdl() {
        com.bytedance.sdk.openadsdk.core.jdl.jdl r3 = new com.bytedance.sdk.openadsdk.core.jdl.jdl(this.nf);
        r3.setGravity(1);
        r3.setOrientation(1);
        com.bytedance.sdk.openadsdk.core.widget.qz r4 = new com.bytedance.sdk.openadsdk.core.widget.qz(this.nf);
        this.sh = r4;
        r4.setId(520093745);
        int r5 = yfq.nf(this.nf, 64.0f);
        r3.addView(this.sh, new LinearLayout.LayoutParams(r5, r5));
        com.bytedance.sdk.openadsdk.core.jdl.qgq r6 = new com.bytedance.sdk.openadsdk.core.jdl.qgq(this.nf);
        this.jdl = r6;
        r6.setId(520093746);
        LinearLayout.LayoutParams r7 = new LinearLayout.LayoutParams(yfq.nf(this.nf, 219.0f), -2);
        r7.topMargin = yfq.nf(this.nf, 16.0f);
        this.jdl.setLayoutParams(r7);
        this.jdl.setEllipsize(TextUtils.TruncateAt.END);
        this.jdl.setGravity(17);
        this.jdl.setMaxWidth(yfq.nf(this.nf, 150.0f));
        this.jdl.setMaxLines(2);
        this.jdl.setTextColor(-1);
        this.jdl.setTextSize(1, 16.0f);
        r3.addView(this.jdl);
        this.lej = new com.bytedance.sdk.openadsdk.core.widget.xi(this.nf);
        LinearLayout.LayoutParams r8 = new LinearLayout.LayoutParams(yfq.nf(this.nf, 219.0f), yfq.nf(this.nf, 6.0f));
        r8.topMargin = yfq.nf(this.nf, 32.0f);
        r3.addView(this.lej, r8);
        return r3;
    }

    public com.bytedance.sdk.openadsdk.core.jdl.qgq lej() {
        return this.jdl;
    }

    public com.bytedance.sdk.openadsdk.core.widget.qz nf() {
        return this.sh;
    }

    public View qam() {
        return this.qam;
    }

    public void sh() {
        this.qam = null;
        this.nf = null;
    }

    public void qam(int r3) {
        this.lej.setProgress(r3);
    }
}
