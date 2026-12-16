package androidx.media3.effect;

import androidx.annotation.GuardedBy;
import androidx.media3.common.GlObjectsProvider;
import androidx.media3.common.GlTextureInfo;
import java.util.ArrayDeque;
import java.util.Objects;
import java.util.Queue;

/* JADX INFO: loaded from: classes2.dex */
final class FrameConsumptionManager implements GlShaderProgram.InputListener {

    @GuardedBy("this")
    private final Queue<TimedGlTextureInfo> availableFrames;
    private final GlShaderProgram consumingGlShaderProgram;

    @GuardedBy("this")
    private int consumingGlShaderProgramInputCapacity;
    private final GlObjectsProvider glObjectsProvider;
    private final VideoFrameProcessingTaskExecutor videoFrameProcessingTaskExecutor;

    public FrameConsumptionManager(GlObjectsProvider r3, GlShaderProgram r4, VideoFrameProcessingTaskExecutor r5) {
        this.glObjectsProvider = r3;
        this.consumingGlShaderProgram = r4;
        this.videoFrameProcessingTaskExecutor = r5;
        this.availableFrames = new ArrayDeque();
    }

    public static /* synthetic */ void a(FrameConsumptionManager r4, TimedGlTextureInfo r5) {
        r4.consumingGlShaderProgram.queueInputFrame(r4.glObjectsProvider, r5.glTextureInfo, r5.presentationTimeUs);
    }

    public static /* synthetic */ void b(FrameConsumptionManager r3, GlTextureInfo r4, long r5) {
        r3.consumingGlShaderProgram.queueInputFrame(r3.glObjectsProvider, r4, r5);
    }

    public synchronized int getPendingFrameCount() {
        monitor-enter(this);
        int r3 = this.availableFrames.size();     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // androidx.media3.effect.GlShaderProgram.InputListener
    public synchronized void onFlush() {
        monitor-enter(this);
        this.consumingGlShaderProgramInputCapacity = 0;     // Catch: Throwable -> L7
        this.availableFrames.clear();     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // androidx.media3.effect.GlShaderProgram.InputListener
    public synchronized void onReadyToAcceptInputFrame() {
        monitor-enter(this);
        final TimedGlTextureInfo r3 = this.availableFrames.poll();     // Catch: Throwable -> L8
        if (r3 != null) goto L10;
        this.consumingGlShaderProgramInputCapacity++;     // Catch: Throwable -> L8
        monitor-exit(this);
        return;
    L10:
        this.videoFrameProcessingTaskExecutor.submit(new j2(this, r3));     // Catch: Throwable -> L8
        TimedGlTextureInfo r4 = this.availableFrames.peek();     // Catch: Throwable -> L8
        if (r4 != null) goto L13;
    L15:
        monitor-exit(this);
        return;
    L13:
        if (r4.presentationTimeUs != Long.MIN_VALUE) goto L15;
        VideoFrameProcessingTaskExecutor r5 = this.videoFrameProcessingTaskExecutor;     // Catch: Throwable -> L8
        GlShaderProgram r6 = this.consumingGlShaderProgram;     // Catch: Throwable -> L8
        Objects.requireNonNull(r6);     // Catch: Throwable -> L8
        r5.submit(new h2(r6));     // Catch: Throwable -> L8
        this.availableFrames.remove();     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        throw th;
    }

    public synchronized void queueInputFrame(final GlTextureInfo r3, final long r4) {
        monitor-enter(this);
    L6:
        th = move-exception;
        throw th;
    L4:
        if (this.consumingGlShaderProgramInputCapacity <= 0) goto L8;
        this.videoFrameProcessingTaskExecutor.submit(new i2(this, r3, r4));     // Catch: Throwable -> L6
        this.consumingGlShaderProgramInputCapacity--;     // Catch: Throwable -> L6
    L9:
        monitor-exit(this);
        return;
    L8:
        this.availableFrames.add(new TimedGlTextureInfo(r3, r4));     // Catch: Throwable -> L6
        goto L9
    }

    public synchronized void signalEndOfCurrentStream() {
        monitor-enter(this);
    L6:
        th = move-exception;
        throw th;
    L4:
        if (this.availableFrames.isEmpty() == true) goto L8;
        this.availableFrames.add(new TimedGlTextureInfo(GlTextureInfo.UNSET, Long.MIN_VALUE));     // Catch: Throwable -> L6
    L9:
        monitor-exit(this);
        return;
    L8:
        VideoFrameProcessingTaskExecutor r3 = this.videoFrameProcessingTaskExecutor;     // Catch: Throwable -> L6
        GlShaderProgram r4 = this.consumingGlShaderProgram;     // Catch: Throwable -> L6
        Objects.requireNonNull(r4);     // Catch: Throwable -> L6
        r3.submit(new h2(r4));     // Catch: Throwable -> L6
        goto L9
    }
}
