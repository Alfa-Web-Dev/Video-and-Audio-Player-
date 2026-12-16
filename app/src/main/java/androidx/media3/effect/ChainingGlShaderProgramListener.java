package androidx.media3.effect;

import androidx.media3.common.GlObjectsProvider;
import androidx.media3.common.GlTextureInfo;
import com.google.common.base.Preconditions;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class ChainingGlShaderProgramListener implements GlShaderProgram.InputListener, GlShaderProgram.OutputListener {
    private final FrameConsumptionManager frameConsumptionManager;
    private final GlShaderProgram producingGlShaderProgram;
    private final VideoFrameProcessingTaskExecutor videoFrameProcessingTaskExecutor;

    public ChainingGlShaderProgramListener(GlObjectsProvider r3, GlShaderProgram r4, GlShaderProgram r5, VideoFrameProcessingTaskExecutor r6) {
        if (r4 == r5) goto L5;
        boolean r7 = true;
    L6:
        Preconditions.l(r7, "Creating a self loop in the chain: %s", r4);
        this.producingGlShaderProgram = r4;
        this.frameConsumptionManager = new FrameConsumptionManager(r3, r5, r6);
        this.videoFrameProcessingTaskExecutor = r6;
        return;
    L5:
        r7 = false;
        goto L6
    }

    public static /* synthetic */ void a(ChainingGlShaderProgramListener r3, GlTextureInfo r4) {
        r3.producingGlShaderProgram.releaseOutputFrame(r4);
    }

    @Override // androidx.media3.effect.GlShaderProgram.OutputListener
    public synchronized void onCurrentOutputStreamEnded() {
        monitor-enter(this);
        this.frameConsumptionManager.signalEndOfCurrentStream();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // androidx.media3.effect.GlShaderProgram.InputListener
    public synchronized void onFlush() {
        monitor-enter(this);
        this.frameConsumptionManager.onFlush();     // Catch: Throwable -> L6
        VideoFrameProcessingTaskExecutor r3 = this.videoFrameProcessingTaskExecutor;     // Catch: Throwable -> L6
        final GlShaderProgram r4 = this.producingGlShaderProgram;     // Catch: Throwable -> L6
        Objects.requireNonNull(r4);     // Catch: Throwable -> L6
        r3.submit(new t(r4));     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // androidx.media3.effect.GlShaderProgram.InputListener
    public void onInputFrameProcessed(final GlTextureInfo r3) {
        this.videoFrameProcessingTaskExecutor.submit(new s(this, r3));
    }

    @Override // androidx.media3.effect.GlShaderProgram.OutputListener
    public synchronized void onOutputFrameAvailable(GlTextureInfo r3, long r4) {
        monitor-enter(this);
        this.frameConsumptionManager.queueInputFrame(r3, r4);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // androidx.media3.effect.GlShaderProgram.InputListener
    public synchronized void onReadyToAcceptInputFrame() {
        monitor-enter(this);
        this.frameConsumptionManager.onReadyToAcceptInputFrame();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
