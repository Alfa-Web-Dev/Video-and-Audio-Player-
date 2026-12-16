package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.bytedance.sdk.component.utils.ev;
import com.bytedance.sdk.openadsdk.utils.yfq;

/* JADX INFO: loaded from: classes3.dex */
public class no extends com.bytedance.sdk.openadsdk.core.jdl.sh {
    private int nf;
    private float qam;

    public no(Context r3) {
        super(r3);
        this.qam = 2.25f;
        this.nf = 12;
        qam();
    }

    public static com.bytedance.sdk.openadsdk.core.jdl.sh nf(Context r3) {
        return new no(r3, 28, 5.0f);
    }

    private void qam() {
        setBackground(sh.qam());
        setImageResource(ev.sh(getContext(), "tt_close_btn"));
        int r3 = yfq.nf(getContext(), this.qam);
        setPadding(r3, r3, r3, r3);
        setScaleType(ImageView.ScaleType.FIT_XY);
    }

    @Override // com.bytedance.sdk.openadsdk.core.jdl.sh, android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams r3) {
        if (r3 == null) goto L4;
        int r4 = yfq.nf(getContext(), this.nf);
        r3.width = r4;
        r3.height = r4;
    L4:
        super.setLayoutParams(r3);
    }

    public no(Context r3, int r4, float r5) {
        super(r3);
        this.qam = r5;
        this.nf = r4;
        qam();
    }

    public static com.bytedance.sdk.openadsdk.core.jdl.sh qam(Context r3) {
        return new no(r3);
    }

    public static com.bytedance.sdk.openadsdk.core.jdl.sh qam(Context r3, ViewGroup r4) {
        if (r3 == null) goto L7;
        if (r4 == null) goto L9;
        no r5 = new no(r3, 28, 0.0f);
        r5.setImageResource(ev.sh(r3, "tt_ad_close_backup"));
        r5.setVisibility(8);
        r4.addView(r5);
        return r5;
    L9:
        return null;
    L7:
        return null;
    }
}
