package com.vungle.ads;

import com.google.android.gms.ads.AdSize;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Deprecated;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
@Metadata(bv = {}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\r\b\u0087\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\r\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0010\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\n\u001a\u0004\b\u000f\u0010\fj\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0015"}, d2 = {"Lcom/vungle/ads/BannerAdSize;", "", "", "a", "Ljava/lang/String;", "getSizeName", "()Ljava/lang/String;", "sizeName", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "getWidth", "()I", "width", "c", "getHeight", "height", "VUNGLE_MREC", "BANNER", "BANNER_SHORT", "BANNER_LEADERBOARD", "vungle-ads_release"}, k = 1, mv = {1, 7, 1})
public final enum BannerAdSize extends Enum<BannerAdSize> {
    public static final BannerAdSize BANNER = null;
    public static final BannerAdSize BANNER_LEADERBOARD = null;
    public static final BannerAdSize BANNER_SHORT = null;
    public static final BannerAdSize VUNGLE_MREC = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ BannerAdSize[] f80224d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f80225a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f80226b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f80227c;

    static {
        BannerAdSize r3 = new BannerAdSize("VUNGLE_MREC", 0, "mrec", 300, 250);
        VUNGLE_MREC = r3;
        BannerAdSize r4 = new BannerAdSize("BANNER", 1, "banner", 320, 50);
        BANNER = r4;
        BannerAdSize r5 = new BannerAdSize("BANNER_SHORT", 2, "banner_short", 300, 50);
        BANNER_SHORT = r5;
        BannerAdSize r6 = new BannerAdSize("BANNER_LEADERBOARD", 3, "banner_leaderboard", AdSize.LEADERBOARD_WIDTH, 90);
        BANNER_LEADERBOARD = r6;
        f80224d = new BannerAdSize[]{r3, r4, r5, r6};
    }

    public BannerAdSize(String r3, int r4, String r5, int r6, int r7) {
        super(r3, r4);
        this.f80225a = r5;
        this.f80226b = r6;
        this.f80227c = r7;
    }

    public static BannerAdSize valueOf(String r3) {
        return (BannerAdSize) Enum.valueOf(BannerAdSize.class, r3);
    }

    public static BannerAdSize[] values() {
        return (BannerAdSize[]) f80224d.clone();
    }

    public final int getHeight() {
        return this.f80227c;
    }

    @NotNull
    public final String getSizeName() {
        return this.f80225a;
    }

    public final int getWidth() {
        return this.f80226b;
    }
}
