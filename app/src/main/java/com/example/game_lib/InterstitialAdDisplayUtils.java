package com.example.game_lib;

import android.content.Context;
import android.util.Log;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.example.game_lib.RemoteConfigUtilsGame.GameRemoteConfig;
import com.google.android.libraries.ads.mobile.sdk.common.AdValue;
import com.google.android.libraries.ads.mobile.sdk.interstitial.InterstitialAd;
import com.google.android.libraries.ads.mobile.sdk.interstitial.InterstitialAdEventCallback;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ+\u0010\u0011\u001a\u00020\u00102\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0010¢\u0006\u0004\b\u0017\u0010\u0003J\r\u0010\u0018\u001a\u00020\u0010¢\u0006\u0004\b\u0018\u0010\u0003J\r\u0010\u0019\u001a\u00020\u0010¢\u0006\u0004\b\u0019\u0010\u0003R$\u0010!\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010)\u001a\u00020\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u0010/\u001a\u00020*8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010+\u001a\u0004\b\u001b\u0010,\"\u0004\b-\u0010.R\"\u00101\u001a\u00020*8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010+\u001a\u0004\b#\u0010,\"\u0004\b0\u0010.¨\u00062"}, d2 = {"Lcom/example/game_lib/InterstitialAdDisplayUtils;", "", "<init>", "()V", "Lcom/google/android/libraries/ads/mobile/sdk/interstitial/InterstitialAdEventCallback;", "callback", "", "e", "(Lcom/google/android/libraries/ads/mobile/sdk/interstitial/InterstitialAdEventCallback;)Z", "a", "()Z", "Landroidx/fragment/app/FragmentActivity;", "activity", "Lcom/google/android/libraries/ads/mobile/sdk/interstitial/InterstitialAd;", "interstitialAd", "fullScreenContentCallback", "", CmcdData.STREAM_TYPE_LIVE, "(Landroidx/fragment/app/FragmentActivity;Lcom/google/android/libraries/ads/mobile/sdk/interstitial/InterstitialAd;Lcom/google/android/libraries/ads/mobile/sdk/interstitial/InterstitialAdEventCallback;)V", "showCallback", "previousCallback", CmcdData.OBJECT_TYPE_MANIFEST, "(Lcom/google/android/libraries/ads/mobile/sdk/interstitial/InterstitialAdEventCallback;Lcom/google/android/libraries/ads/mobile/sdk/interstitial/InterstitialAdEventCallback;)Lcom/google/android/libraries/ads/mobile/sdk/interstitial/InterstitialAdEventCallback;", "j", "f", CampaignEx.JSON_KEY_AD_K, "Lcom/example/game_lib/AdsPerSessionData;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/example/game_lib/AdsPerSessionData;", "getAdPerSessionData", "()Lcom/example/game_lib/AdsPerSessionData;", "setAdPerSessionData", "(Lcom/example/game_lib/AdsPerSessionData;)V", "adPerSessionData", "", "c", "I", "d", "()I", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(I)V", "sessionInterstitialShownCount", "", "J", "()J", "g", "(J)V", "lastAdTime", CmcdData.STREAMING_FORMAT_HLS, "screenCount", "Game_lib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InterstitialAdDisplayUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final InterstitialAdDisplayUtils f31143a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static AdsPerSessionData f31144b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static int f31145c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static long f31146d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static long f31147e;

    static {
        f31143a = new InterstitialAdDisplayUtils();
    }

    private InterstitialAdDisplayUtils() {
    }

    private final boolean e(InterstitialAdEventCallback r4) {
        return !r4.getClass().getMethod("onAdPaid", new Class[]{AdValue.class}).getDeclaringClass().isInterface();
    L6:
        return true;
    }

    public final boolean a() {
        Log.d("limit_tag", "canShowInterstitial: lastAdTime " + f31146d + " ");
        if (f31146d != 0) goto L5;
        return true;
    L5:
        int r3 = GameThemeUtils.f31097h;
        if (f31144b != null) goto L8;
        f31144b = GameRemoteConfig.p();
    L8:
        Integer r4 = null;
        if (r3 != 0) goto L13;
        AdsPerSessionData r5 = f31144b;
        if (r5 == null) goto L16;
        r4 = r5.getFirstSession();
    L16:
        Log.d("limit_tag", "canShowInterstitial: " + f31144b + " " + r3 + " " + r4 + " " + f31145c);
        if (r4 != null) goto L19;
    L25:
        return true;
    L19:
        if (r4.intValue() == 0) goto L25;
        if (f31145c < r4.intValue()) goto L25;
        return false;
    L13:
        AdsPerSessionData r6 = f31144b;
        if (r6 == null) goto L16;
        r4 = r6.getOtherSessions();
        goto L16
    }

    public final long b() {
        return f31146d;
    }

    public final long c() {
        return f31147e;
    }

    public final int d() {
        return f31145c;
    }

    public final void f() {
        f31146d = 0;
        GameThemeUtils.f31097h = -1;
    }

    public final void g(long r3) {
        f31146d = r3;
    }

    public final void h(long r3) {
        f31147e = r3;
    }

    public final void i(int r3) {
        f31145c = r3;
    }

    public final void j() {
        GameContextImpl.Companion r3 = GameContextImpl.f30840a;
        Context r4 = r3.a();
        Intrinsics.e(r4);
        int r5 = GameAppThemePrefrences.c(r4, "SESSION_TIME", 0);
        GameThemeUtils.f31097h = r5;
        if (r5 >= 3) goto L5;
        Context r6 = r3.a();
        Intrinsics.e(r6);
        GameAppThemePrefrences.g(r6, "SESSION_TIME", r5 + 1);
    L5:
        Log.d("session_tag", "setSessionTime: " + GameThemeUtils.f31097h);
        int r7 = GameThemeUtils.f31097h;
        if (r7 != 0) goto L9;
        FirebaseAnalyticsUtils r8 = FirebaseAnalyticsUtils.f30594a;
        Context r9 = r3.a();
        Intrinsics.e(r9);
        r8.d(r9, "first_session");
        return;
    L9:
        if (r7 != 1) goto L12;
        FirebaseAnalyticsUtils r10 = FirebaseAnalyticsUtils.f30594a;
        Context r11 = r3.a();
        Intrinsics.e(r11);
        r10.d(r11, "second_session");
        return;
    }

    public final void k() {
        if (GameThemeUtils.f31097h >= 0) goto L6;
        j();
        return;
    }

    public final void l(FragmentActivity r7, InterstitialAd r8, InterstitialAdEventCallback r9) {
        if (r7 == null) goto L7;
        LifecycleCoroutineScope r3 = LifecycleOwnerKt.getLifecycleScope(r7);
        if (r3 == null) goto L8;
        BuildersKt.d(r3, Dispatchers.b(), null, new InterstitialAdDisplayUtils$showInterstitial$1(r8, r9, r7, null), 2, null);
        return;
    L8:
        return;
    }

    public final InterstitialAdEventCallback m(final InterstitialAdEventCallback r5, final InterstitialAdEventCallback r6) {
        Intrinsics.h(r5, "showCallback");
        boolean r3 = e(r5);
        if (r6 == null) goto L9;
        if (r6 == r5) goto L9;
        if (r3 == true) goto L9;
        Log.d("TAICHI", "withPaidTracking: show callback has no onAdPaid; keeping load-time paid callback");
        return new InterstitialAdDisplayUtils$withPaidTracking$1(r5, r6);
    L9:
        if (r6 == null) goto L11;
        boolean r7 = true;
    L12:
        Log.d("TAICHI", "withPaidTracking: show callback used as is (previous=" + r7 + ", showHasOnAdPaid=" + r3 + ")");
        return r5;
    L11:
        r7 = false;
        goto L12
    }
}
