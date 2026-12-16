package com.facebook.ads.redexgen.X;

import com.facebook.ads.AdError;
import com.facebook.ads.InterstitialAdListener;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.g8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1792g8 implements InterstitialAdListener {
    public final /* synthetic */ AbstractC1043Ks A00;
    public final /* synthetic */ C1020Jv A01;

    public C1792g8(C1020Jv r3, AbstractC1043Ks r4) {
        this.A01 = r3;
        this.A00 = r4;
    }

    @Override // com.facebook.ads.AdListener
    public final void onAdClicked(com.facebook.ads.Ad r3) {
    }

    @Override // com.facebook.ads.AdListener
    public final void onAdLoaded(com.facebook.ads.Ad r3) {
        C1009Jk.A03(this.A01.A00).onAdLoaded(C1009Jk.A08(this.A01.A00).A01());
    }

    @Override // com.facebook.ads.AdListener
    public final void onError(com.facebook.ads.Ad r3, AdError r4) {
        C1009Jk.A02(this.A01.A00, null);
        this.A00.A3C(false);
        C1009Jk.A03(this.A01.A00).onAdLoaded(C1009Jk.A08(this.A01.A00).A01());
    }

    @Override // com.facebook.ads.InterstitialAdListener
    public final void onInterstitialDismissed(com.facebook.ads.Ad r3) {
        C1009Jk.A0C(this.A01.A00, false);
        if (C1009Jk.A06(this.A01.A00) == null) goto L5;
        C1009Jk.A06(this.A01.A00).A0R(new C1022Jx(this));
        C1009Jk.A06(this.A01.A00).A0M();
        C1009Jk.A06(this.A01.A00).A0J();
        C1009Jk.A07(this.A01.A00, null);
    L5:
        C1009Jk.A03(this.A01.A00).onInterstitialDismissed(C1009Jk.A08(this.A01.A00).A01());
    }

    @Override // com.facebook.ads.InterstitialAdListener
    public final void onInterstitialDisplayed(com.facebook.ads.Ad r3) {
    }

    @Override // com.facebook.ads.AdListener
    public final void onLoggingImpression(com.facebook.ads.Ad r3) {
    }
}
