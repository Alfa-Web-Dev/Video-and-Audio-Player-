package com.bytedance.sdk.openadsdk.api.model;

/* JADX INFO: loaded from: classes3.dex */
public class PAGErrorModel {
    private final String nf;
    private final int qam;

    public PAGErrorModel(int r3, String r4) {
        this.qam = r3;
        this.nf = r4;
    }

    public int getErrorCode() {
        return this.qam;
    }

    public String getErrorMessage() {
        return this.nf;
    }
}
