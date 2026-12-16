package androidx.media3.common;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.Surface;
import androidx.annotation.Nullable;
import androidx.media3.common.util.TimestampIterator;
import androidx.media3.common.util.UnstableApi;
import com.google.common.collect.ImmutableList;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public interface VideoFrameProcessor {
    public static final long DROP_OUTPUT_FRAME = -2;
    public static final int INPUT_TYPE_BITMAP = 2;
    public static final int INPUT_TYPE_SURFACE = 1;
    public static final int INPUT_TYPE_SURFACE_AUTOMATIC_FRAME_REGISTRATION = 4;
    public static final int INPUT_TYPE_TEXTURE_ID = 3;
    public static final ImmutableList<Effect> REDRAW = null;

    @Deprecated
    public static final long RENDER_OUTPUT_FRAME_IMMEDIATELY = -1;
    public static final long RENDER_OUTPUT_FRAME_WITH_PRESENTATION_TIME = -3;

    public interface Factory {
        VideoFrameProcessor create(Context r3, DebugViewProvider r4, ColorInfo r5, boolean r6, Executor r7, Listener r8) throws VideoFrameProcessingException;
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface InputType {
    }

    public interface Listener {
        default void onEnded() {
        }

        default void onError(VideoFrameProcessingException r3) {
        }

        default void onInputStreamRegistered(int r3, Format r4, List<Effect> r5) {
        }

        default void onOutputFrameAvailableForRendering(long r3, boolean r4) {
        }

        default void onOutputFrameRateChanged(float r3) {
        }

        default void onOutputSizeChanged(int r3, int r4) {
        }
    }

    static {
        REDRAW = ImmutableList.G(new AnonymousClass1());
    }

    void flush();

    Surface getInputSurface();

    int getPendingInputFrameCount();

    boolean queueInputBitmap(Bitmap r3, TimestampIterator r4);

    boolean queueInputTexture(int r3, long r4);

    void redraw();

    boolean registerInputFrame();

    void registerInputStream(int r3, Format r4, List<Effect> r5, long r6);

    void release();

    void renderOutputFrame(long r3);

    void setOnInputFrameProcessedListener(OnInputFrameProcessedListener r3);

    void setOnInputSurfaceReadyListener(Runnable r3);

    void setOutputSurfaceInfo(@Nullable SurfaceInfo r3);

    void signalEndOfInput();
}
