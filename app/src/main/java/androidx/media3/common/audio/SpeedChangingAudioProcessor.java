package androidx.media3.common.audio;

import androidx.annotation.GuardedBy;
import androidx.annotation.IntRange;
import androidx.annotation.VisibleForTesting;
import androidx.media3.common.util.LongArrayQueue;
import androidx.media3.common.util.SpeedProviderUtil;
import androidx.media3.common.util.TimestampConsumer;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import com.google.common.base.Preconditions;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.Queue;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class SpeedChangingAudioProcessor implements AudioProcessor {
    private float currentSpeed;
    private boolean endOfStreamQueuedToSonic;
    private long framesRead;

    @GuardedBy("lock")
    private AudioProcessor.AudioFormat inputAudioFormat;
    private boolean inputEnded;
    private final Object lock;

    @GuardedBy("lock")
    private final LongArrayQueue pendingCallbackInputTimesUs;

    @GuardedBy("lock")
    private final Queue<TimestampConsumer> pendingCallbacks;
    private AudioProcessor.AudioFormat pendingInputAudioFormat;
    private AudioProcessor.AudioFormat pendingOutputAudioFormat;
    private final SynchronizedSonicAudioProcessor sonicAudioProcessor;
    private final SpeedProvider speedProvider;

    public SpeedChangingAudioProcessor(SpeedProvider r3) {
        AudioProcessor.AudioFormat r4 = AudioProcessor.AudioFormat.NOT_SET;
        this.pendingInputAudioFormat = r4;
        this.pendingOutputAudioFormat = r4;
        this.inputAudioFormat = r4;
        this.speedProvider = r3;
        Object r5 = new Object();
        this.lock = r5;
        this.sonicAudioProcessor = new SynchronizedSonicAudioProcessor(r5, true);
        this.pendingCallbackInputTimesUs = new LongArrayQueue();
        this.pendingCallbacks = new ArrayDeque();
        this.currentSpeed = 1.0f;
    }

    private static long getDurationUsAfterProcessorApplied(SpeedProvider r7, int r8, long r9) {
        return Util.sampleCountToDurationUs(getSampleCountAfterProcessorApplied(r7, r8, Util.scaleLargeValue(r9, r8, 1000000, RoundingMode.HALF_EVEN)), r8);
    }

    @VisibleForTesting
    static long getInputFrameCountForOutput(SpeedProvider r14, @IntRange(from = 1) int r15, @IntRange(from = 0) long r16) {
        int r3 = r15;
        boolean r4 = false;
        if (r3 <= 0) goto L5;
        boolean r5 = true;
    L6:
        Preconditions.d(r5);
        if (r16 < 0) goto L9;
        r4 = true;
    L9:
        Preconditions.d(r4);
        long r8 = r16;
        long r10 = 0;
    L11:
        if (r8 <= 0) goto L20;
        long r12 = SpeedProviderUtil.getNextSpeedChangeSamplePosition(r14, r10, r15);
        float r6 = SpeedProviderUtil.getSampleAlignedSpeed(r14, r10, r15);
        long r7 = Sonic.getExpectedFrameCountAfterProcessorApplied(r3, r15, r6, r6, r12 - r10);
        if (r12 != (-1)) goto L15;
    L18:
        r10 = r10 + Sonic.getExpectedInputFrameCountForOutputFrameCount(r15, r15, r6, r6, r8);
        r8 = 0;
    L19:
        r3 = r15;
        goto L11
    L15:
        if (r7 > r8) goto L18;
        r8 = r8 - r7;
        r10 = r12;
        goto L19
    L20:
        return r10;
    L5:
        r5 = false;
        goto L6
    }

    public static long getSampleCountAfterProcessorApplied(SpeedProvider r12, @IntRange(from = 1) int r13, @IntRange(from = 0) long r14) {
        boolean r3 = false;
        if (r12 == null) goto L5;
        boolean r4 = true;
    L6:
        Preconditions.d(r4);
        if (r13 <= 0) goto L9;
        boolean r5 = true;
    L10:
        Preconditions.d(r5);
        long r6 = 0;
        if (r14 < 0) goto L13;
        r3 = true;
    L13:
        Preconditions.d(r3);
        long r7 = 0;
    L15:
        if (r6 >= r14) goto L22;
        long r8 = SpeedProviderUtil.getNextSpeedChangeSamplePosition(r12, r6, r13);
        if (r8 != (-1)) goto L19;
    L20:
        r8 = r14;
    L21:
        float r9 = SpeedProviderUtil.getSampleAlignedSpeed(r12, r6, r13);
        r7 = r7 + Sonic.getExpectedFrameCountAfterProcessorApplied(r13, r13, r9, r9, r8 - r6);
        r6 = r8;
        goto L15
    L19:
        if (r8 <= r14) goto L21;
    L22:
        return r7;
    L9:
        r5 = false;
        goto L10
    L5:
        r4 = false;
        goto L6
    }

    private void processPendingCallbacks() {
        Object r3 = this.lock;
        monitor-enter(r3);
    L8:
        th = move-exception;
        throw th;
    L5:
        if (this.inputAudioFormat.sampleRate != (-1)) goto L11;
        monitor-exit(r3);     // Catch: Throwable -> L8
        return;
    L11:
        if (this.pendingCallbacks.isEmpty() == true) goto L13;
        long r4 = this.pendingCallbackInputTimesUs.remove();     // Catch: Throwable -> L8
        this.pendingCallbacks.remove().onTimestamp(getDurationUsAfterProcessorApplied(this.speedProvider, this.inputAudioFormat.sampleRate, r4));     // Catch: Throwable -> L8
        goto L11
    L13:
        monitor-exit(r3);     // Catch: Throwable -> L8
    }

    private void resetInternalState(boolean r3) {
        if (r3 == false) goto L4;
        this.currentSpeed = 1.0f;
    L4:
        this.framesRead = 0;
        this.endOfStreamQueuedToSonic = false;
    }

    private void updateSpeed(float r3) {
        if (r3 == this.currentSpeed) goto L6;
        this.currentSpeed = r3;
        this.sonicAudioProcessor.setSpeed(r3);
        this.sonicAudioProcessor.setPitch(r3);
        this.sonicAudioProcessor.flush(AudioProcessor.StreamMetadata.DEFAULT);
        this.endOfStreamQueuedToSonic = false;
        return;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public AudioProcessor.AudioFormat configure(AudioProcessor.AudioFormat r3) throws AudioProcessor.UnhandledAudioFormatException {
        this.pendingInputAudioFormat = r3;
        AudioProcessor.AudioFormat r4 = this.sonicAudioProcessor.configure(r3);
        this.pendingOutputAudioFormat = r4;
        return r4;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public void flush(AudioProcessor.StreamMetadata r4) {
        this.inputEnded = false;
        resetInternalState(false);
        Object r3 = this.lock;
        monitor-enter(r3);
        this.inputAudioFormat = this.pendingInputAudioFormat;     // Catch: Throwable -> L7
        this.sonicAudioProcessor.flush(r4);     // Catch: Throwable -> L7
        processPendingCallbacks();     // Catch: Throwable -> L7
        this.framesRead = Util.durationUsToSampleCount(r4.positionOffsetUs, this.inputAudioFormat.sampleRate);     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public long getDurationAfterProcessorApplied(long r3) {
        return SpeedProviderUtil.getDurationAfterSpeedProviderApplied(this.speedProvider, r3);
    }

    public long getMediaDurationUs(long r10) {
        Object r3 = this.lock;
        monitor-enter(r3);
        int r4 = this.inputAudioFormat.sampleRate;     // Catch: Throwable -> L11
        monitor-exit(r3);     // Catch: Throwable -> L11
        if (r4 != (-1)) goto L10;
        return r10;
    L10:
        return Util.sampleCountToDurationUs(getInputFrameCountForOutput(this.speedProvider, r4, Util.scaleLargeValue(r10, r4, 1000000, RoundingMode.HALF_EVEN)), r4);
    L11:
        th = move-exception;
        throw th;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public ByteBuffer getOutput() {
        return this.sonicAudioProcessor.getOutput();
    }

    public void getSpeedAdjustedTimeAsync(long r4, TimestampConsumer r6) {
        Object r3 = this.lock;
        monitor-enter(r3);
        int r5 = this.inputAudioFormat.sampleRate;     // Catch: Throwable -> L9
        if (r5 != (-1)) goto L11;
        this.pendingCallbackInputTimesUs.add(r4);     // Catch: Throwable -> L9
        this.pendingCallbacks.add(r6);     // Catch: Throwable -> L9
        monitor-exit(r3);     // Catch: Throwable -> L9
        return;
    L11:
        monitor-exit(r3);     // Catch: Throwable -> L9
        r6.onTimestamp(getDurationUsAfterProcessorApplied(this.speedProvider, r5, r4));
        return;
    L9:
        th = move-exception;
        throw th;
    }

    public SpeedProvider getSpeedProvider() {
        return this.speedProvider;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public boolean isActive() {
        return !this.pendingOutputAudioFormat.equals(AudioProcessor.AudioFormat.NOT_SET);
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public boolean isEnded() {
        if (this.inputEnded == true) goto L5;
        return false;
    L5:
        if (this.sonicAudioProcessor.isEnded() == false) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public void queueEndOfStream() {
        this.inputEnded = true;
        if (this.endOfStreamQueuedToSonic == true) goto L6;
        this.sonicAudioProcessor.queueEndOfStream();
        this.endOfStreamQueuedToSonic = true;
        return;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public void queueInput(ByteBuffer r12) {
        Object r3 = this.lock;
        monitor-enter(r3);
        AudioProcessor.AudioFormat r4 = this.inputAudioFormat;     // Catch: Throwable -> L21
        monitor-exit(r3);     // Catch: Throwable -> L21
        float r5 = SpeedProviderUtil.getSampleAlignedSpeed(this.speedProvider, this.framesRead, r4.sampleRate);
        long r6 = SpeedProviderUtil.getNextSpeedChangeSamplePosition(this.speedProvider, this.framesRead, r4.sampleRate);
        updateSpeed(r5);
        int r7 = r12.limit();
        if (r6 == (-1)) goto L9;
        int r8 = (int) ((r6 - this.framesRead) * ((long) r4.bytesPerFrame));
        r12.limit(Math.min(r7, r12.position() + r8));
    L10:
        long r9 = r12.position();
        this.sonicAudioProcessor.queueInput(r12);
        boolean r10 = true;
        if (r8 != (-1)) goto L13;
    L15:
        long r11 = ((long) r12.position()) - r9;
        if ((r11 % ((long) r4.bytesPerFrame)) == 0) goto L19;
        r10 = false;
    L19:
        Preconditions.A(r10, "A frame was not queued completely.");
        this.framesRead += r11 / ((long) r4.bytesPerFrame);
        r12.limit(r7);
        return;
    L13:
        if ((((long) r12.position()) - r9) != r8) goto L15;
        this.sonicAudioProcessor.queueEndOfStream();
        this.endOfStreamQueuedToSonic = true;
        goto L15
    L9:
        r8 = -1;
    L21:
        th = move-exception;
        throw th;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public void reset() {
        flush(AudioProcessor.StreamMetadata.DEFAULT);
        AudioProcessor.AudioFormat r3 = AudioProcessor.AudioFormat.NOT_SET;
        this.pendingInputAudioFormat = r3;
        this.pendingOutputAudioFormat = r3;
        Object r4 = this.lock;
        monitor-enter(r4);
        this.inputAudioFormat = r3;     // Catch: Throwable -> L8
        this.pendingCallbackInputTimesUs.clear();     // Catch: Throwable -> L8
        this.pendingCallbacks.clear();     // Catch: Throwable -> L8
        monitor-exit(r4);     // Catch: Throwable -> L8
        resetInternalState(true);
        this.sonicAudioProcessor.reset();
        return;
    L8:
        th = move-exception;
        throw th;
    }
}
