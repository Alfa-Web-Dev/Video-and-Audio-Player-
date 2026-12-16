package com.unity3d.ads;

import com.google.android.gms.ads.AdSize;
import cz.msebera.android.httpclient.client.config.CookieSpecs;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\b\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/unity3d/ads/BannerSize;", "", "width", "", "height", "<init>", "(II)V", "getWidth", "()I", "getHeight", "Companion", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BannerSize {

    @NotNull
    public static final Companion Companion = null;

    @NotNull
    private static final BannerSize iabStandard = null;

    @NotNull
    private static final BannerSize leaderboard = null;

    @NotNull
    private static final BannerSize standard = null;
    private final int height;
    private final int width;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/unity3d/ads/BannerSize$Companion;", "", "<init>", "()V", "leaderboard", "Lcom/unity3d/ads/BannerSize;", "getLeaderboard", "()Lcom/unity3d/ads/BannerSize;", "iabStandard", "getIabStandard", CookieSpecs.STANDARD, "getStandard", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        @NotNull
        public final BannerSize getIabStandard() {
            return BannerSize.access$getIabStandard$cp();
        }

        @NotNull
        public final BannerSize getLeaderboard() {
            return BannerSize.access$getLeaderboard$cp();
        }

        @NotNull
        public final BannerSize getStandard() {
            return BannerSize.access$getStandard$cp();
        }

        private Companion() {
        }
    }

    static {
        Companion = new Companion(null);
        leaderboard = new BannerSize(AdSize.LEADERBOARD_WIDTH, 90);
        iabStandard = new BannerSize(AdSize.FULL_BANNER_WIDTH, 60);
        standard = new BannerSize(320, 50);
    }

    public BannerSize(int r3, int r4) {
        this.width = r3;
        this.height = r4;
    }

    public static final /* synthetic */ BannerSize access$getIabStandard$cp() {
        return iabStandard;
    }

    public static final /* synthetic */ BannerSize access$getLeaderboard$cp() {
        return leaderboard;
    }

    public static final /* synthetic */ BannerSize access$getStandard$cp() {
        return standard;
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getWidth() {
        return this.width;
    }
}
