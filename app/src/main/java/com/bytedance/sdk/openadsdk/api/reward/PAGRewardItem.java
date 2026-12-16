package com.bytedance.sdk.openadsdk.api.reward;

/* JADX INFO: loaded from: classes3.dex */
public class PAGRewardItem {
    private final String nf;
    private final int qam;

    public PAGRewardItem(int r3, String r4) {
        this.qam = r3;
        this.nf = r4;
    }

    public int getRewardAmount() {
        return this.qam;
    }

    public String getRewardName() {
        return this.nf;
    }
}
