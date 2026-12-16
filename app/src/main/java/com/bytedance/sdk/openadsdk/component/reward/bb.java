package com.bytedance.sdk.openadsdk.component.reward;

import android.content.Context;
import com.bytedance.sdk.openadsdk.TTClientBidding;

/* JADX INFO: loaded from: classes3.dex */
class bb implements TTClientBidding {
    private final qgq qam;

    bb(Context r3, com.bytedance.sdk.openadsdk.core.model.qam r4) {
        this.qam = new qgq(r3, r4);
    }

    @Override // com.bytedance.sdk.openadsdk.TTClientBidding
    public void loss(Double r3, String r4, String r5) {
        this.qam.loss(r3, r4, r5);
    }

    public void nf() {
        this.qam.qam();
    }

    public qgq qam() {
        return this.qam;
    }

    @Override // com.bytedance.sdk.openadsdk.TTClientBidding
    public void win(Double r3) {
        this.qam.win(r3);
    }
}
