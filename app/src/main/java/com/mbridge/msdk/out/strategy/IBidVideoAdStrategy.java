package com.mbridge.msdk.out.strategy;

import android.app.Activity;
import com.mbridge.msdk.newinterstitial.out.NewInterstitialListener;
import com.mbridge.msdk.video.bt.module.orglistener.g;

/* JADX INFO: loaded from: classes5.dex */
public interface IBidVideoAdStrategy extends IBaseVideoAdStrategy {
    void clearBitmapCache();

    boolean isBidReady();

    void loadFromBid(String r3);

    void setIVRewardEnable(int r3, double r4);

    void setIVRewardEnable(int r3, int r4);

    void setInterstitialVideoListener(NewInterstitialListener r3);

    @Override // com.mbridge.msdk.out.strategy.IBaseVideoAdStrategy
    void setRewardPlus(boolean r3);

    void setRewardVideoListener(g r3);

    void showFromBid();

    void showFromBid(Activity r3);

    void showFromBid(Activity r3, String r4);

    void showFromBid(Activity r3, String r4, String r5);

    void showFromBid(String r3);

    void showFromBid(String r3, String r4);
}
