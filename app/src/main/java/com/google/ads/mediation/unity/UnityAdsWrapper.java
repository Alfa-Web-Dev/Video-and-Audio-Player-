package com.google.ads.mediation.unity;

import android.content.Context;
import com.unity3d.ads.IUnityAdsInitializationListener;
import com.unity3d.ads.IUnityAdsTokenListener;
import com.unity3d.ads.TokenConfiguration;
import com.unity3d.ads.UnityAds;
import com.unity3d.ads.metadata.MediationMetaData;
import com.unity3d.ads.metadata.MetaData;

/* JADX INFO: loaded from: classes3.dex */
class UnityAdsWrapper {
    UnityAdsWrapper() {
    }

    public MediationMetaData a(Context r3) {
        return new MediationMetaData(r3);
    }

    public MetaData b(Context r3) {
        return new MetaData(r3);
    }

    public void c(IUnityAdsTokenListener r3) {
        UnityAds.getToken(r3);
    }

    public void d(TokenConfiguration r3, IUnityAdsTokenListener r4) {
        UnityAds.getToken(r3, r4);
    }

    public String e() {
        return UnityAds.getVersion();
    }

    public void f(Context r3, String r4, IUnityAdsInitializationListener r5) {
        UnityAds.initialize(r3, r4, false, r5);
    }

    public boolean g() {
        return UnityAds.isInitialized();
    }
}
