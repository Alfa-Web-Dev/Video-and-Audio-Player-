package com.bytedance.sdk.openadsdk.core.xi.qam;

import android.view.View;
import com.bytedance.sdk.openadsdk.core.xp;
import com.bytedance.sdk.openadsdk.utils.yfq;

/* JADX INFO: loaded from: classes3.dex */
public class lej implements com.bytedance.sdk.openadsdk.mug.qam {
    private final View qam;

    public lej(View r3) {
        this.qam = r3;
    }

    @Override // com.bytedance.sdk.openadsdk.mug.qam
    public int nf() {
        View r3 = this.qam;
        if (r3 == null) goto L5;
        int r4 = r3.getMeasuredWidth();
    L6:
        if (r4 <= 0) goto L8;
        return r4;
    L8:
        return yfq.sh(xp.qam());
    L5:
        r4 = -1;
        goto L6
    }

    @Override // com.bytedance.sdk.openadsdk.mug.qam
    public int qam() {
        View r3 = this.qam;
        if (r3 == null) goto L5;
        int r4 = r3.getMeasuredHeight();
    L6:
        if (r4 <= 0) goto L8;
        return r4;
    L8:
        return yfq.wc(xp.qam());
    L5:
        r4 = -1;
        goto L6
    }
}
