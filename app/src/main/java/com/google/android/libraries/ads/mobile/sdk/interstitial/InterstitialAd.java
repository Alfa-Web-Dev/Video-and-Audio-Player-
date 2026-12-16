package com.google.android.libraries.ads.mobile.sdk.interstitial;

import ads_mobile_sdk.d21;
import ads_mobile_sdk.dp1;
import ads_mobile_sdk.dr;
import ads_mobile_sdk.e21;
import ads_mobile_sdk.ek0;
import ads_mobile_sdk.hr;
import ads_mobile_sdk.hr1;
import ads_mobile_sdk.jr1;
import ads_mobile_sdk.ma3;
import ads_mobile_sdk.or1;
import ads_mobile_sdk.u33;
import ads_mobile_sdk.vh0;
import android.app.Activity;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.libraries.ads.mobile.sdk.common.Ad;
import com.google.android.libraries.ads.mobile.sdk.common.AdLoadCallback;
import com.google.android.libraries.ads.mobile.sdk.common.AdRequest;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u0000 \r2\u00020\u0001:\u0001\u000eJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006R\u001e\u0010\f\u001a\u0004\u0018\u00010\u00078&@&X¦\u000e¢\u0006\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000fÀ\u0006\u0001"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/interstitial/InterstitialAd;", "Lcom/google/android/libraries/ads/mobile/sdk/common/Ad;", "Landroid/app/Activity;", "activity", "", "show", "(Landroid/app/Activity;)V", "Lcom/google/android/libraries/ads/mobile/sdk/interstitial/InterstitialAdEventCallback;", "getAdEventCallback", "()Lcom/google/android/libraries/ads/mobile/sdk/interstitial/InterstitialAdEventCallback;", "setAdEventCallback", "(Lcom/google/android/libraries/ads/mobile/sdk/interstitial/InterstitialAdEventCallback;)V", "adEventCallback", CmcdData.STREAMING_FORMAT_SS, "Companion", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface InterstitialAd extends Ad {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final Companion f33878s = null;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J!\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\bH\u0007¢\u0006\u0004\b\u000b\u0010\f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\r"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/interstitial/InterstitialAd$Companion;", "", "Lcom/google/android/libraries/ads/mobile/sdk/common/AdRequest;", "adRequest", "Lcom/google/android/libraries/ads/mobile/sdk/common/AdLoadResult;", "Lcom/google/android/libraries/ads/mobile/sdk/interstitial/InterstitialAd;", "a", "(Lcom/google/android/libraries/ads/mobile/sdk/common/AdRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/google/android/libraries/ads/mobile/sdk/common/AdLoadCallback;", "adLoadCallback", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/google/android/libraries/ads/mobile/sdk/common/AdRequest;Lcom/google/android/libraries/ads/mobile/sdk/common/AdLoadCallback;)V", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f33879a = null;

        static {
            f33879a = new Companion();
        }

        private Companion() {
        }

        public final Object a(AdRequest r9, Continuation r10) {
            or1.f11830d.getClass();
            e21.f3361a.getClass();
            vh0 r3 = ((vh0) d21.a()).f16696c;
            r9.getClass();
            ma3 r5 = ma3.f10166h;
            Boolean r6 = Boolean.FALSE;
            u33 r11 = (u33) new ek0(r3, r9, r9, r5, r6, r6).f3873j.get();
            return hr.f6435a.b(r11, new dr(new hr1(null), null), r10);
        }

        public final void b(AdRequest r10, AdLoadCallback r11) {
            Intrinsics.h(r10, "adRequest");
            Intrinsics.h(r11, "adLoadCallback");
            or1.f11830d.getClass();
            Intrinsics.h(r10, "adRequest");
            Intrinsics.h(r11, "loadCallback");
            e21.f3361a.getClass();
            dp1 r3 = (dp1) ((vh0) d21.a()).D3.get();
            vh0 r4 = ((vh0) d21.a()).f16696c;
            r10.getClass();
            ma3 r6 = ma3.f10166h;
            Boolean r7 = Boolean.FALSE;
            r3.a(new jr1((u33) new ek0(r4, r10, r10, r6, r7, r7).f3873j.get(), r11, null));
        }
    }

    static {
        f33878s = Companion.f33879a;
    }

    static void a(AdRequest r3, AdLoadCallback r4) {
        f33878s.b(r3, r4);
    }

    InterstitialAdEventCallback getAdEventCallback();

    void setAdEventCallback(InterstitialAdEventCallback r3);

    void show(Activity r3);
}
