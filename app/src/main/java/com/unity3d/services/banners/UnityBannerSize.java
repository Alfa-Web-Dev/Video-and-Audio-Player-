package com.unity3d.services.banners;

import android.content.Context;
import com.google.android.gms.ads.AdSize;
import com.unity3d.services.core.misc.ViewUtilities;
import cz.msebera.android.httpclient.client.config.CookieSpecs;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\b\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/unity3d/services/banners/UnityBannerSize;", "", "width", "", "height", "<init>", "(II)V", "getWidth", "()I", "getHeight", "Companion", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UnityBannerSize {

    @NotNull
    public static final Companion Companion = null;

    @NotNull
    private static final UnityBannerSize iabStandard = null;

    @NotNull
    private static final UnityBannerSize leaderboard = null;

    @NotNull
    private static final UnityBannerSize standard = null;
    private final int height;
    private final int width;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000eH\u0007R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007¨\u0006\u000f"}, d2 = {"Lcom/unity3d/services/banners/UnityBannerSize$Companion;", "", "<init>", "()V", "leaderboard", "Lcom/unity3d/services/banners/UnityBannerSize;", "getLeaderboard", "()Lcom/unity3d/services/banners/UnityBannerSize;", "iabStandard", "getIabStandard", CookieSpecs.STANDARD, "getStandard", "getDynamicSize", "context", "Landroid/content/Context;", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        @JvmStatic
        @NotNull
        public final UnityBannerSize getDynamicSize(@NotNull Context r3) {
            Intrinsics.h(r3, "context");
            int r4 = MathKt.d(ViewUtilities.dpFromPx(r3, r3.getResources().getDisplayMetrics().widthPixels));
            if (r4 < getLeaderboard().getWidth()) goto L7;
            return getLeaderboard();
        L7:
            if (r4 < getIabStandard().getWidth()) goto L11;
            return getIabStandard();
        L11:
            return getStandard();
        }

        @NotNull
        public final UnityBannerSize getIabStandard() {
            return UnityBannerSize.access$getIabStandard$cp();
        }

        @NotNull
        public final UnityBannerSize getLeaderboard() {
            return UnityBannerSize.access$getLeaderboard$cp();
        }

        @NotNull
        public final UnityBannerSize getStandard() {
            return UnityBannerSize.access$getStandard$cp();
        }

        private Companion() {
        }
    }

    static {
        Companion = new Companion(null);
        leaderboard = new UnityBannerSize(AdSize.LEADERBOARD_WIDTH, 90);
        iabStandard = new UnityBannerSize(AdSize.FULL_BANNER_WIDTH, 60);
        standard = new UnityBannerSize(320, 50);
    }

    public UnityBannerSize(int r3, int r4) {
        this.width = r3;
        this.height = r4;
    }

    public static final /* synthetic */ UnityBannerSize access$getIabStandard$cp() {
        return iabStandard;
    }

    public static final /* synthetic */ UnityBannerSize access$getLeaderboard$cp() {
        return leaderboard;
    }

    public static final /* synthetic */ UnityBannerSize access$getStandard$cp() {
        return standard;
    }

    @JvmStatic
    @NotNull
    public static final UnityBannerSize getDynamicSize(@NotNull Context r3) {
        return Companion.getDynamicSize(r3);
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getWidth() {
        return this.width;
    }
}
