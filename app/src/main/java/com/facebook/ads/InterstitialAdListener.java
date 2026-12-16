package com.facebook.ads;

import androidx.annotation.Keep;
import com.facebook.infer.annotation.Nullsafe;

/* JADX INFO: loaded from: classes3.dex */
@Keep
@Nullsafe(Nullsafe.Mode.LOCAL)
public interface InterstitialAdListener extends AdListener {
    void onInterstitialDismissed(Ad r3);

    void onInterstitialDisplayed(Ad r3);
}
