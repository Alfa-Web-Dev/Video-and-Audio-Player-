package com.mbridge.msdk.out;

import androidx.media3.common.PlaybackException;

/* JADX INFO: loaded from: classes5.dex */
public abstract class NativeAdvancedAdWithCodeListener implements NativeAdvancedAdListener {
    public NativeAdvancedAdWithCodeListener() {
    }

    @Override // com.mbridge.msdk.out.NativeAdvancedAdListener
    public void onLoadFailed(MBridgeIds r3, String r4) {
        onLoadFailedWithCode(r3, com.mbridge.msdk.util.a.a(PlaybackException.ERROR_CODE_DRM_UNSPECIFIED, r4), r4);
    }

    public abstract void onLoadFailedWithCode(MBridgeIds r3, int r4, String r5);
}
