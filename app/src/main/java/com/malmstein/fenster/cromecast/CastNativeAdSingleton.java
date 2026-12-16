package com.malmstein.fenster.cromecast;

import com.google.android.libraries.ads.mobile.sdk.nativead.NativeAd;

/* JADX INFO: loaded from: classes5.dex */
public class CastNativeAdSingleton {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static NativeAd f50409a;

    static {
    }

    public static NativeAd a() {
        return f50409a;
    }

    public static void b(NativeAd r3) {
        f50409a = r3;
    }
}
