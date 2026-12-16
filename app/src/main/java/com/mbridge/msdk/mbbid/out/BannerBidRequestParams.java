package com.mbridge.msdk.mbbid.out;

/* JADX INFO: loaded from: classes5.dex */
public class BannerBidRequestParams extends CommonBidRequestParams {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f54655d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f54656e;

    public BannerBidRequestParams(String r3, String r4, int r5, int r6) {
        super(r3, r4);
        this.f54655d = r6;
        this.f54656e = r5;
    }

    public int getHeight() {
        return this.f54655d;
    }

    public int getWidth() {
        return this.f54656e;
    }

    public void setHeight(int r3) {
        this.f54655d = r3;
    }

    public void setWidth(int r3) {
        this.f54656e = r3;
    }

    public BannerBidRequestParams(String r3, String r4, String r5, int r6, int r7) {
        super(r3, r4, r5);
        this.f54655d = r7;
        this.f54656e = r6;
    }
}
