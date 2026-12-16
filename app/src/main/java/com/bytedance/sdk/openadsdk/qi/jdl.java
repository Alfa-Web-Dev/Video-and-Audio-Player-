package com.bytedance.sdk.openadsdk.qi;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.bytedance.sdk.component.utils.ev;
import com.bytedance.sdk.openadsdk.core.jdl.no;
import com.bytedance.sdk.openadsdk.core.jdl.qgq;
import com.bytedance.sdk.openadsdk.utils.xp;
import com.bytedance.sdk.openadsdk.utils.yfq;

/* JADX INFO: loaded from: classes3.dex */
public class jdl extends no {
    public jdl(Context r3) {
        this(r3, null);
    }

    private void qam(Context r6) {
        setId(xp.qlh);
        setBackgroundColor(Color.parseColor("#00000000"));
        setGravity(16);
        setVisibility(8);
        qgq r3 = new qgq(r6);
        int r4 = xp.nh;
        r3.setId(r4);
        RelativeLayout.LayoutParams r5 = new RelativeLayout.LayoutParams(-2, -2);
        r5.addRule(14);
        r3.setLayoutParams(r5);
        r3.setIncludeFontPadding(false);
        r3.setText(ev.qam(r6, "tt_video_without_wifi_tips"));
        r3.setTextColor(Color.parseColor("#cacaca"));
        r3.setTextSize(2, 14.0f);
        addView(r3);
        no r7 = new no(r6);
        r7.setId(xp.jz);
        RelativeLayout.LayoutParams r8 = new RelativeLayout.LayoutParams(-2, -2);
        r8.addRule(3, r4);
        r8.addRule(13);
        r7.setLayoutParams(r8);
        addView(r7);
        com.bytedance.sdk.openadsdk.core.jdl.sh r9 = new com.bytedance.sdk.openadsdk.core.jdl.sh(r6);
        r9.setId(xp.ate);
        int r10 = yfq.nf(r6, 44.0f);
        RelativeLayout.LayoutParams r11 = new RelativeLayout.LayoutParams(r10, r10);
        r11.addRule(15);
        r9.setLayoutParams(r11);
        r9.setImageDrawable(ev.lej(r6, "tt_new_play_video"));
        r9.setScaleType(ImageView.ScaleType.FIT_XY);
        r7.addView(r9);
    }

    public jdl(Context r3, AttributeSet r4) {
        this(r3, r4, 0);
    }

    public jdl(Context r3, AttributeSet r4, int r5) {
        super(r3, r4, r5);
        qam(r3);
    }
}
