package androidx.media3.effect;

import androidx.media3.common.OverlaySettings;
import androidx.media3.common.VideoFrameProcessingException;
import androidx.media3.common.util.GlUtil;
import androidx.media3.common.util.Size;
import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public abstract class TextureOverlay {
    private static final float[] IDENTITY_MATRIX = null;

    static {
        IDENTITY_MATRIX = GlUtil.create4x4IdentityMatrix();
    }

    public TextureOverlay() {
    }

    public void configure(Size r3) {
    }

    public OverlaySettings getOverlaySettings(long r3) {
        return new AnonymousClass1(this);
    }

    public abstract int getTextureId(long r3) throws VideoFrameProcessingException;

    public abstract Size getTextureSize(long r3);

    public float[] getVertexTransformation(long r3) {
        return IDENTITY_MATRIX;
    }

    public void release() throws VideoFrameProcessingException {
    }
}
