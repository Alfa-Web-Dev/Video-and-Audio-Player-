package com.unity3d.services.banners;

import android.view.View;

/* JADX INFO: loaded from: classes6.dex */
public interface IUnityBannerListener {
    void onUnityBannerClick(String r3);

    void onUnityBannerError(String r3);

    void onUnityBannerHide(String r3);

    void onUnityBannerLoaded(String r3, View r4);

    void onUnityBannerShow(String r3);

    void onUnityBannerUnloaded(String r3);
}
