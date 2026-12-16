package com.mbridge.msdk.playercommon.exoplayer2.drm;

import android.annotation.TargetApi;
import android.media.MediaCrypto;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;

/* JADX INFO: loaded from: classes5.dex */
@TargetApi(16)
public final class FrameworkMediaCrypto implements ExoMediaCrypto {
    private final boolean forceAllowInsecureDecoderComponents;
    private final MediaCrypto mediaCrypto;

    public FrameworkMediaCrypto(MediaCrypto r3) {
        this(r3, false);
    }

    public MediaCrypto getWrappedMediaCrypto() {
        return this.mediaCrypto;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.drm.ExoMediaCrypto
    public boolean requiresSecureDecoderComponent(String r3) {
        if (this.forceAllowInsecureDecoderComponents == false) goto L5;
        return false;
    L5:
        if (this.mediaCrypto.requiresSecureDecoderComponent(r3) == false) goto L10;
        return true;
    L10:
        return false;
    }

    public FrameworkMediaCrypto(MediaCrypto r3, boolean r4) {
        this.mediaCrypto = (MediaCrypto) Assertions.checkNotNull(r3);
        this.forceAllowInsecureDecoderComponents = r4;
    }
}
