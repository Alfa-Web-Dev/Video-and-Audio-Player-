package com.bytedance.sdk.openadsdk.component.reward;

import android.content.Context;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTClientBidding;

/* JADX INFO: loaded from: classes3.dex */
class vpf implements TTClientBidding {
    private final nih qam;

    vpf(Context r3, com.bytedance.sdk.openadsdk.core.model.qam r4, AdSlot r5) {
        this.qam = new nih(r3, r4, r5);
    }

    @Override // com.bytedance.sdk.openadsdk.TTClientBidding
    public void loss(Double r3, String r4, String r5) {
        this.qam.loss(r3, r4, r5);
    }

    public void nf() {
        this.qam.qam();
    }

    public nih qam() {
        return this.qam;
    }

    @Override // com.bytedance.sdk.openadsdk.TTClientBidding
    public void win(Double r3) {
        this.qam.win(r3);
    }
}
