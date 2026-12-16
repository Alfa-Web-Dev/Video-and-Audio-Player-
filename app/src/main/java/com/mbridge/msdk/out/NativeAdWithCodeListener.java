package com.mbridge.msdk.out;

/* JADX INFO: loaded from: classes5.dex */
public abstract class NativeAdWithCodeListener implements NativeListener.NativeAdListener {
    public NativeAdWithCodeListener() {
    }

    @Override // com.mbridge.msdk.out.NativeListener.NativeAdListener
    public void onAdLoadError(String r3) {
        onAdLoadErrorWithCode(com.mbridge.msdk.util.a.a(1000, r3), r3);
    }

    public abstract void onAdLoadErrorWithCode(int r3, String r4);
}
