package com.mbridge.msdk.playercommon.exoplayer2.drm;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import java.io.IOException;
import java.util.UUID;

/* JADX INFO: loaded from: classes5.dex */
public final class LocalMediaDrmCallback implements MediaDrmCallback {
    private final byte[] keyResponse;

    public LocalMediaDrmCallback(byte[] r3) {
        this.keyResponse = (byte[]) Assertions.checkNotNull(r3);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.drm.MediaDrmCallback
    public byte[] executeKeyRequest(UUID r3, ExoMediaDrm.KeyRequest r4, @Nullable String r5) throws Exception {
        return this.keyResponse;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.drm.MediaDrmCallback
    public byte[] executeProvisionRequest(UUID r3, ExoMediaDrm.ProvisionRequest r4) throws IOException {
        throw new UnsupportedOperationException();
    }
}
