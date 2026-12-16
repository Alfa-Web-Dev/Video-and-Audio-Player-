package androidx.media3.effect;

import android.graphics.Bitmap;
import android.view.Surface;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import androidx.media3.common.FrameInfo;
import androidx.media3.common.OnInputFrameProcessedListener;
import androidx.media3.common.VideoFrameProcessingException;
import androidx.media3.common.util.TimestampIterator;

/* JADX INFO: loaded from: classes2.dex */
abstract class TextureManager implements GlShaderProgram.InputListener {
    private final Object lock;

    @Nullable
    @GuardedBy("lock")
    private VideoFrameProcessingTaskExecutor.Task onFlushCompleteTask;
    protected final VideoFrameProcessingTaskExecutor videoFrameProcessingTaskExecutor;

    public TextureManager(VideoFrameProcessingTaskExecutor r3) {
        this.videoFrameProcessingTaskExecutor = r3;
        this.lock = new Object();
    }

    public void dropIncomingRegisteredFrames() {
    }

    protected void flush() throws VideoFrameProcessingException {
        Object r3 = this.lock;
        monitor-enter(r3);
        VideoFrameProcessingTaskExecutor.Task r4 = this.onFlushCompleteTask;     // Catch: Throwable -> L7
        if (r4 == null) goto L9;
        this.videoFrameProcessingTaskExecutor.submitWithHighPriority(r4);     // Catch: Throwable -> L7
    L9:
        monitor-exit(r3);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public Surface getInputSurface() {
        throw new UnsupportedOperationException();
    }

    public abstract int getPendingFrameCount();

    @Override // androidx.media3.effect.GlShaderProgram.InputListener
    public final void onFlush() {
        this.videoFrameProcessingTaskExecutor.submit(new e4(this));
    }

    public void queueInputBitmap(Bitmap r3, FrameInfo r4, TimestampIterator r5) {
        throw new UnsupportedOperationException();
    }

    public void queueInputTexture(int r3, long r4) {
        throw new UnsupportedOperationException();
    }

    public void registerInputFrame(FrameInfo r3) {
        throw new UnsupportedOperationException();
    }

    public abstract void release() throws VideoFrameProcessingException;

    public void releaseAllRegisteredFrames() {
    }

    public void setDefaultBufferSize(int r3, int r4) {
        throw new UnsupportedOperationException();
    }

    public void setInputFrameInfo(FrameInfo r3, boolean r4) {
    }

    public final void setOnFlushCompleteListener(@Nullable VideoFrameProcessingTaskExecutor.Task r3) {
        Object r4 = this.lock;
        monitor-enter(r4);
        this.onFlushCompleteTask = r3;     // Catch: Throwable -> L7
        monitor-exit(r4);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public void setOnInputFrameProcessedListener(OnInputFrameProcessedListener r3) {
        throw new UnsupportedOperationException();
    }

    public abstract void setSamplingGlShaderProgram(GlShaderProgram r3);

    public abstract void signalEndOfCurrentInputStream();
}
