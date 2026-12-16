package com.bytedance.sdk.openadsdk.api.init;

/* JADX INFO: loaded from: classes3.dex */
public class PAGBidError {
    private String nf;
    private int qam;

    public PAGBidError(int r3, String r4) {
        this.qam = r3;
        this.nf = r4;
    }

    public int getCode() {
        return this.qam;
    }

    public String getMessage() {
        return this.nf;
    }
}
