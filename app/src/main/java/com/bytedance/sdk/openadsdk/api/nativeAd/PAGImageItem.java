package com.bytedance.sdk.openadsdk.api.nativeAd;

/* JADX INFO: loaded from: classes3.dex */
public class PAGImageItem {
    private final String lej;
    private final int nf;
    private final int qam;
    private float sh;

    public PAGImageItem(int r3, int r4, String r5, float r6) {
        this.qam = r3;
        this.nf = r4;
        this.lej = r5;
        this.sh = r6;
    }

    public float getDuration() {
        return this.sh;
    }

    public int getHeight() {
        return this.qam;
    }

    public String getImageUrl() {
        return this.lej;
    }

    public int getWidth() {
        return this.nf;
    }

    public PAGImageItem(int r3, int r4, String r5) {
        this(r3, r4, r5, 0.0f);
    }
}
