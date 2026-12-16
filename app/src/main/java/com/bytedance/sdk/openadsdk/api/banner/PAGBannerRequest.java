package com.bytedance.sdk.openadsdk.api.banner;

import com.bytedance.sdk.openadsdk.api.PAGRequest;

/* JADX INFO: loaded from: classes3.dex */
public class PAGBannerRequest extends PAGRequest {
    private PAGBannerSize qam;

    public PAGBannerRequest(PAGBannerSize r3) {
        this.qam = r3;
    }

    public PAGBannerSize getAdSize() {
        return this.qam;
    }

    public void setAdSize(PAGBannerSize r3) {
        this.qam = r3;
    }
}
