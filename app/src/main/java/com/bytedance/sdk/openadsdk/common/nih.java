package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.core.view.ViewCompat;
import com.bytedance.sdk.openadsdk.utils.yfq;

/* JADX INFO: loaded from: classes3.dex */
public class nih extends RelativeLayout {
    public nih(Context r3) {
        super(r3);
        qam();
    }

    private void qam() {
        Context r3 = getContext();
        int r4 = yfq.nf(r3, 12.0f);
        setLayoutParams(new ViewGroup.LayoutParams(-1, yfq.nf(r3, 44.0f)));
        setBackgroundColor(-1);
        com.bytedance.sdk.openadsdk.core.jdl.sh r5 = new com.bytedance.sdk.openadsdk.core.jdl.sh(r3);
        r5.setId(520093720);
        r5.setClickable(true);
        r5.setFocusable(true);
        r5.setImageDrawable(com.bytedance.sdk.openadsdk.utils.dvi.qam(r3, "tt_leftbackicon_selector"));
        int r6 = yfq.nf(r3, 24.0f);
        RelativeLayout.LayoutParams r7 = new RelativeLayout.LayoutParams(r6, r6);
        r7.leftMargin = r4;
        r7.addRule(15);
        addView(r5, r7);
        com.bytedance.sdk.openadsdk.core.jdl.sh r8 = new com.bytedance.sdk.openadsdk.core.jdl.sh(r3);
        r8.setId(520093716);
        r8.setClickable(true);
        r8.setFocusable(true);
        r8.setImageDrawable(com.bytedance.sdk.openadsdk.utils.dvi.qam(r3, "tt_titlebar_close_seletor"));
        RelativeLayout.LayoutParams r9 = new RelativeLayout.LayoutParams(r6, r6);
        r9.leftMargin = r4;
        r9.addRule(15);
        r9.addRule(1, 520093720);
        addView(r8, r9);
        com.bytedance.sdk.openadsdk.core.jdl.sh r10 = new com.bytedance.sdk.openadsdk.core.jdl.sh(r3);
        int r11 = com.bytedance.sdk.openadsdk.utils.xp.mve;
        r10.setId(r11);
        r10.setImageDrawable(com.bytedance.sdk.component.utils.ev.lej(r3, "tt_ad_feedback_new"));
        RelativeLayout.LayoutParams r12 = new RelativeLayout.LayoutParams(r6, r6);
        r12.addRule(11);
        r12.addRule(15);
        r12.rightMargin = r4;
        addView(r10, r12);
        com.bytedance.sdk.openadsdk.core.jdl.qgq r13 = new com.bytedance.sdk.openadsdk.core.jdl.qgq(r3);
        r13.setId(com.bytedance.sdk.openadsdk.utils.xp.mk);
        r13.setSingleLine(true);
        r13.setEllipsize(TextUtils.TruncateAt.END);
        r13.setGravity(17);
        r13.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        r13.setTextSize(1, 16.0f);
        RelativeLayout.LayoutParams r14 = new RelativeLayout.LayoutParams(yfq.nf(r3, 240.0f), -2);
        r14.addRule(15);
        r14.addRule(1, 520093716);
        r14.addRule(0, r11);
        int r15 = yfq.nf(r3, 25.0f);
        r14.rightMargin = r15;
        r14.leftMargin = r15;
        addView(r13, r14);
    }
}
