package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.Button;
import com.bytedance.sdk.openadsdk.utils.yfq;

/* JADX INFO: loaded from: classes3.dex */
public class qgq extends Button {
    public qgq(Context r3) {
        super(r3);
        qam();
    }

    private void qam() {
        setId(com.bytedance.sdk.openadsdk.utils.xp.hv);
        Context r3 = getContext();
        setLayoutParams(new ViewGroup.LayoutParams(-1, yfq.nf(r3, 48.0f)));
        setBackground(com.bytedance.sdk.openadsdk.utils.dvi.qam(r3, "tt_browser_download_selector"));
        setText(com.bytedance.sdk.component.utils.ev.qam(r3, "tt_video_download_apk"));
        setTextColor(-1);
        setTextSize(2, 16.0f);
    }
}
