package com.vungle.ads.internal.presenter;

import com.vungle.ads.VungleError;

/* JADX INFO: loaded from: classes6.dex */
public interface b {
    void onAdClick(String r3);

    void onAdEnd(String r3);

    void onAdImpression(String r3);

    void onAdLeftApplication(String r3);

    void onAdRewarded(String r3);

    void onAdStart(String r3);

    void onFailure(VungleError r3);
}
