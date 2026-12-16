package com.mbridge.msdk.mbbid.out;

/* JADX INFO: loaded from: classes5.dex */
public class AdvancedNativeBidRequestParams extends CommonBidRequestParams {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f54653d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f54654e;

    public AdvancedNativeBidRequestParams(String r3, String r4, int r5, int r6) {
        super(r3, r4);
        this.f54653d = r6;
        this.f54654e = r5;
    }

    public int getHeight() {
        return this.f54653d;
    }

    public int getWidth() {
        return this.f54654e;
    }

    public void setHeight(int r3) {
        this.f54653d = r3;
    }

    public void setWidth(int r3) {
        this.f54654e = r3;
    }

    public AdvancedNativeBidRequestParams(String r3, String r4, String r5, int r6, int r7) {
        super(r3, r4, r5);
        this.f54653d = r7;
        this.f54654e = r6;
    }
}
