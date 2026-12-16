package com.rocks.themelibrary;

import com.google.android.libraries.ads.mobile.sdk.rewarded.RewardedAd;

/* JADX INFO: loaded from: classes6.dex */
public class RewardedAdSingletone {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static RewardedAdSingletone f75071b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public RewardedAd f75072a;

    static {
        f75071b = new RewardedAdSingletone();
    }

    private RewardedAdSingletone() {
        this.f75072a = null;
    }

    public static RewardedAdSingletone a() {
        return f75071b;
    }

    public void b(RewardedAd r3) {
        this.f75072a = r3;
    }
}
