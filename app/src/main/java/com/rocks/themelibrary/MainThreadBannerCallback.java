package com.rocks.themelibrary;

import android.os.Handler;
import android.os.Looper;
import com.google.android.libraries.ads.mobile.sdk.banner.BannerAd;
import com.google.android.libraries.ads.mobile.sdk.common.AdLoadCallback;
import com.google.android.libraries.ads.mobile.sdk.common.LoadAdError;

/* JADX INFO: loaded from: classes6.dex */
public final class MainThreadBannerCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Handler f74759a = null;

    /* JADX INFO: renamed from: com.rocks.themelibrary.MainThreadBannerCallback$1, reason: invalid class name */
    class AnonymousClass1 implements AdLoadCallback<BannerAd> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AdLoadCallback f74760a;

        AnonymousClass1(AdLoadCallback r3) {
            this.f74760a = r3;
        }

        public static /* synthetic */ void a(AdLoadCallback r3, LoadAdError r4) {
            r3.onAdFailedToLoad(r4);
        }

        public static /* synthetic */ void b(AdLoadCallback r3, BannerAd r4) {
            r3.onAdLoaded(r4);
        }

        public void c(final BannerAd r3) {
            final AdLoadCallback r4 = this.f74760a;
            MainThreadBannerCallback.a(new p1(r4, r3));
        }

        @Override // com.google.android.libraries.ads.mobile.sdk.common.AdLoadCallback
        public void onAdFailedToLoad(final LoadAdError r3) {
            final AdLoadCallback r4 = this.f74760a;
            MainThreadBannerCallback.a(new o1(r4, r3));
        }

        @Override // com.google.android.libraries.ads.mobile.sdk.common.AdLoadCallback
        public /* bridge */ /* synthetic */ void onAdLoaded(Object r3) {
            c((BannerAd) r3);
        }
    }

    static {
        f74759a = new Handler(Looper.getMainLooper());
    }

    public static void a(Runnable r3) {
        if (Looper.myLooper() != Looper.getMainLooper()) goto L6;
        r3.run();
        return;
    L6:
        f74759a.post(r3);
    }

    public static AdLoadCallback b(AdLoadCallback r3) {
        return new AnonymousClass1(r3);
    }
}
