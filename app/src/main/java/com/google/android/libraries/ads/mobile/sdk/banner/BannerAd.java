package com.google.android.libraries.ads.mobile.sdk.banner;

import android.app.Activity;
import android.view.View;
import com.google.android.libraries.ads.mobile.sdk.common.Ad;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001:\u0001\u0019J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\u000b\u0010\fR\u001e\u0010\u0012\u001a\u0004\u0018\u00010\r8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0018\u001a\u0004\u0018\u00010\u00138&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u001aÀ\u0006\u0001"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/banner/BannerAd;", "Lcom/google/android/libraries/ads/mobile/sdk/common/Ad;", "Landroid/app/Activity;", "activity", "Landroid/view/View;", "getView", "(Landroid/app/Activity;)Landroid/view/View;", "Lcom/google/android/libraries/ads/mobile/sdk/banner/AdSize;", "getAdSize", "()Lcom/google/android/libraries/ads/mobile/sdk/banner/AdSize;", "", "isCollapsible", "()Z", "Lcom/google/android/libraries/ads/mobile/sdk/banner/BannerAdEventCallback;", "getAdEventCallback", "()Lcom/google/android/libraries/ads/mobile/sdk/banner/BannerAdEventCallback;", "setAdEventCallback", "(Lcom/google/android/libraries/ads/mobile/sdk/banner/BannerAdEventCallback;)V", "adEventCallback", "Lcom/google/android/libraries/ads/mobile/sdk/banner/BannerAdRefreshCallback;", "getBannerAdRefreshCallback", "()Lcom/google/android/libraries/ads/mobile/sdk/banner/BannerAdRefreshCallback;", "setBannerAdRefreshCallback", "(Lcom/google/android/libraries/ads/mobile/sdk/banner/BannerAdRefreshCallback;)V", "bannerAdRefreshCallback", "Companion", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
public interface BannerAd extends Ad {

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/banner/BannerAd$Companion;", "", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f33598a = null;

        static {
            f33598a = new Companion();
        }

        private Companion() {
        }
    }

    AdSize getAdSize();

    View getView();

    View getView(Activity r3);

    boolean isCollapsible();

    void setAdEventCallback(BannerAdEventCallback r3);

    void setBannerAdRefreshCallback(BannerAdRefreshCallback r3);
}
