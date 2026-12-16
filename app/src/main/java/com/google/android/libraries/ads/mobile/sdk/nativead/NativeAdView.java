package com.google.android.libraries.ads.mobile.sdk.nativead;

import ads_mobile_sdk.a72;
import ads_mobile_sdk.j21;
import ads_mobile_sdk.x62;
import ads_mobile_sdk.y42;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.google.android.libraries.ads.mobile.sdk.common.BaseAdAssetViewContainer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u000e\u0010\u000fR(\u0010\u0016\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00108F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R(\u0010\u0019\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00108F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0017\u0010\u0013\"\u0004\b\u0018\u0010\u0015R.\u0010\u001e\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00108F@FX\u0087\u000e¢\u0006\u0012\u0012\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001a\u0010\u0013\"\u0004\b\u001b\u0010\u0015R(\u0010!\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00108F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001f\u0010\u0013\"\u0004\b \u0010\u0015R(\u0010$\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00108F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\"\u0010\u0013\"\u0004\b#\u0010\u0015R\u0013\u0010\f\u001a\u0004\u0018\u00010\u000b8F¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u0006'"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/nativead/NativeAdView;", "Lcom/google/android/libraries/ads/mobile/sdk/common/BaseAdAssetViewContainer;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lcom/google/android/libraries/ads/mobile/sdk/nativead/NativeAd;", "ad", "Lcom/google/android/libraries/ads/mobile/sdk/nativead/MediaView;", "mediaView", "", "d", "(Lcom/google/android/libraries/ads/mobile/sdk/nativead/NativeAd;Lcom/google/android/libraries/ads/mobile/sdk/nativead/MediaView;)V", "Landroid/view/View;", "value", "getBodyView", "()Landroid/view/View;", "setBodyView", "(Landroid/view/View;)V", "bodyView", "getAdvertiserView", "setAdvertiserView", "advertiserView", "getCreativeSummaryView", "setCreativeSummaryView", "getCreativeSummaryView$annotations", "()V", "creativeSummaryView", "getStoreView", "setStoreView", "storeView", "getPriceView", "setPriceView", "priceView", "getMediaView", "()Lcom/google/android/libraries/ads/mobile/sdk/nativead/MediaView;", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class NativeAdView extends BaseAdAssetViewContainer {
    public NativeAdView(Context r3) {
        Intrinsics.h(r3, "context");
        super(r3);
    }

    public static final /* synthetic */ a72 c(NativeAdView r3) {
        return r3.getNativeAdViewContainer();
    }

    public final void d(NativeAd r3, MediaView r4) {
        Intrinsics.h(r3, "ad");
        getNativeAdViewContainer().a(r4, "3010");
        if (r4 == null) goto L7;
        r4.a(new x62(this));
    L7:
        if ((r3 instanceof y42) == true) goto L10;
        j21.c("Internal Error: Cannot display Native Ad", null);
        return;
    L10:
        getNativeAdViewContainer().a(((y42) r3).f18783b);
    }

    @Nullable
    public final View getAdvertiserView() {
        return getNativeAdViewContainer().b("3005");
    }

    @Nullable
    public final View getBodyView() {
        return getNativeAdViewContainer().b("3004");
    }

    @Nullable
    public final View getCreativeSummaryView() {
        return getNativeAdViewContainer().b(NativeAdAssetNames.ASSET_CREATIVE_SUMMARY);
    }

    @Nullable
    public final MediaView getMediaView() {
        View r3 = getNativeAdViewContainer().b("3010");
        if ((r3 instanceof MediaView) == true) goto L5;
        return null;
    L5:
        return (MediaView) r3;
    }

    @Nullable
    public final View getPriceView() {
        return getNativeAdViewContainer().b("3007");
    }

    @Nullable
    public final View getStoreView() {
        return getNativeAdViewContainer().b("3006");
    }

    public final void setAdvertiserView(@Nullable View r3) {
        getNativeAdViewContainer().a(r3, "3005");
    }

    public final void setBodyView(@Nullable View r3) {
        getNativeAdViewContainer().a(r3, "3004");
    }

    public final void setCreativeSummaryView(@Nullable View r3) {
        getNativeAdViewContainer().a(r3, NativeAdAssetNames.ASSET_CREATIVE_SUMMARY);
    }

    public final void setPriceView(@Nullable View r3) {
        getNativeAdViewContainer().a(r3, "3007");
    }

    public final void setStoreView(@Nullable View r3) {
        getNativeAdViewContainer().a(r3, "3006");
    }

    public NativeAdView(@NotNull Context r3, @NotNull AttributeSet r4) {
        Intrinsics.h(r3, "context");
        Intrinsics.h(r4, "attrs");
        super(r3, r4);
    }
}
