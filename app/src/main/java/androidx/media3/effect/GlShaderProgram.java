package androidx.media3.effect;

import androidx.media3.common.GlObjectsProvider;
import androidx.media3.common.GlTextureInfo;
import androidx.media3.common.VideoFrameProcessingException;
import androidx.media3.common.util.UnstableApi;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public interface GlShaderProgram {

    public interface ErrorListener {
        void onError(VideoFrameProcessingException r3);
    }

    public interface InputListener {
        default void onFlush() {
        }

        default void onInputFrameProcessed(GlTextureInfo r3) {
        }

        default void onReadyToAcceptInputFrame() {
        }
    }

    public interface OutputListener {
        default void onCurrentOutputStreamEnded() {
        }

        default void onOutputFrameAvailable(GlTextureInfo r3, long r4) {
        }
    }

    void flush();

    void queueInputFrame(GlObjectsProvider r3, GlTextureInfo r4, long r5);

    void release() throws VideoFrameProcessingException;

    void releaseOutputFrame(GlTextureInfo r3);

    void setErrorListener(Executor r3, ErrorListener r4);

    void setInputListener(InputListener r3);

    void setOutputListener(OutputListener r3);

    void signalEndOfCurrentInputStream();
}
