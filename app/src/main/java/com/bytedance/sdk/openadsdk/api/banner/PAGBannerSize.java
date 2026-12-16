package com.bytedance.sdk.openadsdk.api.banner;

import android.content.Context;
import com.bytedance.sdk.openadsdk.utils.lej;
import com.google.android.gms.ads.AdSize;

/* JADX INFO: loaded from: classes3.dex */
public final class PAGBannerSize {
    public static final PAGBannerSize BANNER_W_300_H_250 = null;
    public static final PAGBannerSize BANNER_W_320_H_50 = null;
    public static final PAGBannerSize BANNER_W_728_H_90 = null;
    private int lej;
    private int nf;
    private int qam;
    private int sh;

    static {
        BANNER_W_320_H_50 = new PAGBannerSize(320, 50);
        BANNER_W_300_H_250 = new PAGBannerSize(300, 250);
        BANNER_W_728_H_90 = new PAGBannerSize(AdSize.LEADERBOARD_WIDTH, 90);
    }

    public PAGBannerSize(int r3, int r4) {
        this.lej = 1;
        this.qam = r3;
        this.nf = r4;
    }

    public static PAGBannerSize getCurrentOrientationAnchoredAdaptiveBannerAdSize(Context r3, int r4) {
        int r5 = lej.qam(r3, r4, 0);
        if (r5 == lej.qam) goto L5;
        PAGBannerSize r6 = new PAGBannerSize(r4, r5);
        r6.lej = 2;
        return r6;
    L5:
        return new PAGBannerSize(-1, -1);
    }

    public static PAGBannerSize getCurrentOrientationInlineAdaptiveBannerAdSize(Context r3, int r4) {
        int r5 = lej.qam(r3, 0);
        if (r5 == lej.qam) goto L5;
        PAGBannerSize r6 = new PAGBannerSize(r4, 0);
        r6.sh = r5;
        r6.lej = 3;
        return r6;
    L5:
        return new PAGBannerSize(-1, -1);
    }

    public static PAGBannerSize getInlineAdaptiveBannerAdSize(int r3, int r4) {
        PAGBannerSize r5 = new PAGBannerSize(r3, 0);
        r5.sh = r4;
        r5.lej = 3;
        return r5;
    }

    public int getHeight() {
        return this.nf;
    }

    public int getMaxHeight() {
        return this.sh;
    }

    public int getType() {
        return this.lej;
    }

    public int getWidth() {
        return this.qam;
    }
}
