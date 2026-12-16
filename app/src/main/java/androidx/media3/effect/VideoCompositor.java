package androidx.media3.effect;

import androidx.media3.common.ColorInfo;
import androidx.media3.common.GlTextureInfo;
import androidx.media3.common.VideoCompositorSettings;
import androidx.media3.common.VideoFrameProcessingException;
import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public interface VideoCompositor extends GlTextureProducer {

    public interface Listener {
        void onEnded();

        void onError(VideoFrameProcessingException r3);
    }

    void queueInputTexture(int r3, GlTextureProducer r4, GlTextureInfo r5, ColorInfo r6, long r7);

    void registerInputSource(int r3);

    void release();

    void setVideoCompositorSettings(VideoCompositorSettings r3);

    void signalEndOfInputSource(int r3);
}
