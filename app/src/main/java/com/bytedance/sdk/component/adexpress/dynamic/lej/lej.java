package com.bytedance.sdk.component.adexpress.dynamic.lej;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes2.dex */
public class lej implements no {
    com.bytedance.sdk.component.adexpress.wc.jdl qam;

    public lej(Context r3, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.jdl r4, com.bytedance.sdk.component.adexpress.dynamic.sh.no r5) {
        this.qam = new com.bytedance.sdk.component.adexpress.wc.jdl(r3);
        FrameLayout.LayoutParams r6 = new FrameLayout.LayoutParams(r4.getDynamicHeight(), r4.getDynamicHeight());
        r6.gravity = 17;
        this.qam.setLayoutParams(r6);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.lej.no
    public /* synthetic */ ViewGroup lej() {
        return sh();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.lej.no
    public void nf() {
        this.qam.nf();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.lej.no
    public void qam() {
        this.qam.qam();
    }

    public com.bytedance.sdk.component.adexpress.wc.jdl sh() {
        return this.qam;
    }
}
