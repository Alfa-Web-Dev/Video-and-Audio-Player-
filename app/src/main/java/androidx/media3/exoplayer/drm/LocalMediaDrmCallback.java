package androidx.media3.exoplayer.drm;

import androidx.media3.common.util.UnstableApi;
import com.google.common.base.Preconditions;
import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class LocalMediaDrmCallback implements MediaDrmCallback {
    private final MediaDrmCallback.Response keyResponse;

    public LocalMediaDrmCallback(byte[] r3) {
        this.keyResponse = new MediaDrmCallback.Response((byte[]) Preconditions.t(r3));
    }

    @Override // androidx.media3.exoplayer.drm.MediaDrmCallback
    public MediaDrmCallback.Response executeKeyRequest(UUID r3, ExoMediaDrm.KeyRequest r4) {
        return this.keyResponse;
    }

    @Override // androidx.media3.exoplayer.drm.MediaDrmCallback
    public MediaDrmCallback.Response executeProvisionRequest(UUID r3, ExoMediaDrm.ProvisionRequest r4) {
        throw new UnsupportedOperationException();
    }
}
