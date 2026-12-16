package androidx.media3.effect;

import androidx.media3.common.GlTextureInfo;
import androidx.media3.common.VideoFrameProcessingException;
import androidx.media3.common.util.GlUtil;
import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public interface GlTextureProducer {

    public interface Listener {
        default void flush() throws VideoFrameProcessingException {
        }

        void onTextureRendered(GlTextureProducer r3, GlTextureInfo r4, long r5, long r6) throws VideoFrameProcessingException, GlUtil.GlException;
    }

    void releaseOutputTexture(long r3);
}
