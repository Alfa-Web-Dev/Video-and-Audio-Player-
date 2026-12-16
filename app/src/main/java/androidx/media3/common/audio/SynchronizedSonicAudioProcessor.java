package androidx.media3.common.audio;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
class SynchronizedSonicAudioProcessor implements AudioProcessor {
    private final Object lock;
    private final SonicAudioProcessor sonicAudioProcessor;

    public SynchronizedSonicAudioProcessor(Object r3, boolean r4) {
        this.lock = r3;
        this.sonicAudioProcessor = new SonicAudioProcessor(r4);
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final AudioProcessor.AudioFormat configure(AudioProcessor.AudioFormat r3) throws AudioProcessor.UnhandledAudioFormatException {
        Object r4 = this.lock;
        monitor-enter(r4);
        AudioProcessor.AudioFormat r5 = this.sonicAudioProcessor.configure(r3);     // Catch: Throwable -> L7
        monitor-exit(r4);     // Catch: Throwable -> L7
        return r5;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final void flush(AudioProcessor.StreamMetadata r3) {
        Object r4 = this.lock;
        monitor-enter(r4);
        this.sonicAudioProcessor.flush(r3);     // Catch: Throwable -> L7
        monitor-exit(r4);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public long getDurationAfterProcessorApplied(long r3) {
        return getPlayoutDuration(r3);
    }

    public final long getMediaDuration(long r3) {
        Object r4 = this.lock;
        monitor-enter(r4);
        long r5 = this.sonicAudioProcessor.getMediaDuration(r3);     // Catch: Throwable -> L7
        monitor-exit(r4);     // Catch: Throwable -> L7
        return r5;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final ByteBuffer getOutput() {
        Object r3 = this.lock;
        monitor-enter(r3);
        ByteBuffer r4 = this.sonicAudioProcessor.getOutput();     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        return r4;
    L7:
        th = move-exception;
        throw th;
    }

    public final long getPlayoutDuration(long r3) {
        Object r4 = this.lock;
        monitor-enter(r4);
        long r5 = this.sonicAudioProcessor.getPlayoutDuration(r3);     // Catch: Throwable -> L7
        monitor-exit(r4);     // Catch: Throwable -> L7
        return r5;
    L7:
        th = move-exception;
        throw th;
    }

    public final long getProcessedInputBytes() {
        Object r3 = this.lock;
        monitor-enter(r3);
        long r4 = this.sonicAudioProcessor.getProcessedInputBytes();     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        return r4;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final boolean isActive() {
        Object r3 = this.lock;
        monitor-enter(r3);
        boolean r4 = this.sonicAudioProcessor.isActive();     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        return r4;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final boolean isEnded() {
        Object r3 = this.lock;
        monitor-enter(r3);
        boolean r4 = this.sonicAudioProcessor.isEnded();     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        return r4;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final void queueEndOfStream() {
        Object r3 = this.lock;
        monitor-enter(r3);
        this.sonicAudioProcessor.queueEndOfStream();     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final void queueInput(ByteBuffer r3) {
        Object r4 = this.lock;
        monitor-enter(r4);
        this.sonicAudioProcessor.queueInput(r3);     // Catch: Throwable -> L7
        monitor-exit(r4);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public final void reset() {
        Object r3 = this.lock;
        monitor-enter(r3);
        this.sonicAudioProcessor.reset();     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final void setOutputSampleRateHz(int r3) {
        Object r4 = this.lock;
        monitor-enter(r4);
        this.sonicAudioProcessor.setOutputSampleRateHz(r3);     // Catch: Throwable -> L7
        monitor-exit(r4);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final void setPitch(float r3) {
        Object r4 = this.lock;
        monitor-enter(r4);
        this.sonicAudioProcessor.setPitch(r3);     // Catch: Throwable -> L7
        monitor-exit(r4);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final void setSpeed(float r3) {
        Object r4 = this.lock;
        monitor-enter(r4);
        this.sonicAudioProcessor.setSpeed(r3);     // Catch: Throwable -> L7
        monitor-exit(r4);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
