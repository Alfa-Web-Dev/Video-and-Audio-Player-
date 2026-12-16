package com.bytedance.sdk.openadsdk.api.open;

import com.bytedance.sdk.openadsdk.api.PAGRequest;

/* JADX INFO: loaded from: classes3.dex */
public class PAGAppOpenRequest extends PAGRequest {
    private int qam;

    public PAGAppOpenRequest() {
    }

    public int getTimeout() {
        return this.qam;
    }

    public void setTimeout(int r3) {
        this.qam = r3;
    }
}
