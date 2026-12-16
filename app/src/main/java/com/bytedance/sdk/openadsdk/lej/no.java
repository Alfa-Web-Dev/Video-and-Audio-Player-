package com.bytedance.sdk.openadsdk.lej;

import android.content.Context;
import android.graphics.Color;
import android.widget.LinearLayout;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.utils.yfq;

/* JADX INFO: loaded from: classes3.dex */
public class no extends LinearLayout {
    private final nih lej;
    private qgq nf;
    private final FilterWord qam;

    public no(Context r3, FilterWord r4, nih r5) {
        super(r3);
        setOrientation(1);
        this.qam = r4;
        this.lej = r5;
        qam();
    }

    private void lej() {
        String r3 = this.qam.getName();
        com.bytedance.sdk.openadsdk.core.jdl.qgq r4 = new com.bytedance.sdk.openadsdk.core.jdl.qgq(getContext());
        LinearLayout.LayoutParams r5 = new LinearLayout.LayoutParams(-2, -2);
        r5.bottomMargin = yfq.nf(getContext(), 12.0f);
        r5.gravity = 17;
        r4.setGravity(17);
        r4.setText(r3);
        r4.setTextColor(Color.argb(85, 22, 24, 35));
        if (this.lej.xi() == false) goto L5;
        int r6 = 14;
    L6:
        r4.setTextSize(r6);
        addView(r4, r5);
        return;
    L5:
        r6 = 10;
        goto L6
    }

    private void nf() {
        this.nf = new qgq(getContext(), this.lej);
        new LinearLayout.LayoutParams(-1, -2);
        this.nf.qam(this.qam.getOptions());
        addView(this.nf);
    }

    private void qam() {
        lej();
        nf();
    }
}
