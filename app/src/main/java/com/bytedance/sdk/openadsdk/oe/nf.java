package com.bytedance.sdk.openadsdk.oe;

import com.bytedance.sdk.component.adexpress.jdl.jdl;
import com.bytedance.sdk.component.qam.vpf;
import com.bytedance.sdk.openadsdk.component.reward.lej.qgq;

/* JADX INFO: loaded from: classes3.dex */
public class nf extends vpf {
    public nf() {
    }

    @Override // com.bytedance.sdk.component.qam.vpf
    protected void lej() {
        if (this.xi != null) goto L5;
        return;
    L5:
        if (qgq.lej() == false) goto L8;
        jdl.qam().nf(this.xi, this, this.qgq);
        return;
    L8:
        jdl.qam().qam(this.xi, this, this.qgq);
    }

    @Override // com.bytedance.sdk.component.qam.vpf
    protected void sh() {
        if (qgq.lej() == false) goto L6;
        jdl.qam().nf(this.xi, this.qgq);
        return;
    L6:
        jdl.qam().qam(this.xi, this.qgq);
    }
}
