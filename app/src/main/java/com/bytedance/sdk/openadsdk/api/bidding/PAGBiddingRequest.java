package com.bytedance.sdk.openadsdk.api.bidding;

import com.bytedance.sdk.openadsdk.api.banner.PAGBannerSize;

/* JADX INFO: loaded from: classes3.dex */
public class PAGBiddingRequest {
    private String lej;
    private String nf;
    private PAGBannerSize qam;

    public PAGBiddingRequest() {
        this.qam = null;
        this.nf = null;
        this.lej = null;
    }

    public String getAdxId() {
        return this.lej;
    }

    public PAGBannerSize getBannerSize() {
        return this.qam;
    }

    public String getSlotId() {
        return this.nf;
    }

    public void setAdxId(String r3) {
        this.lej = r3;
    }

    public void setBannerSize(PAGBannerSize r3) {
        this.qam = r3;
    }

    public void setSlotId(String r3) {
        this.nf = r3;
    }
}
