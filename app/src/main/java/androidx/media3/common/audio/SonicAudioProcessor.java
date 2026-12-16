package androidx.media3.common.audio;

import androidx.annotation.FloatRange;
import androidx.annotation.Nullable;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import com.google.common.base.Preconditions;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class SonicAudioProcessor implements AudioProcessor {
    private static final float CLOSE_THRESHOLD = 1.0E-4f;
    private static final int MIN_BYTES_FOR_DURATION_SCALING_CALCULATION = 1024;
    public static final int SAMPLE_RATE_NO_CHANGE = -1;
    private ByteBuffer buffer;
    private AudioProcessor.AudioFormat inputAudioFormat;
    private long inputBytes;
    private boolean inputEnded;
    private AudioProcessor.AudioFormat outputAudioFormat;
    private ByteBuffer outputBuffer;
    private long outputBytes;
    private AudioProcessor.AudioFormat pendingInputAudioFormat;
    private AudioProcessor.AudioFormat pendingOutputAudioFormat;
    private int pendingOutputSampleRate;
    private boolean pendingSonicRecreation;
    private float pitch;
    private final boolean shouldBeActiveWithDefaultParameters;

    @Nullable
    private Sonic sonic;
    private float speed;

    public SonicAudioProcessor() {
        this(false);
    }

    private boolean areParametersSetToDefaultValues() {
        if (Math.abs(this.speed - 1.0f) < 1.0E-4f) goto L5;
        return false;
    L5:
        if (Math.abs(this.pitch - 1.0f) < 1.0E-4f) goto L7;
        return false;
    L7:
        if (this.pendingOutputAudioFormat.sampleRate != this.pendingInputAudioFormat.sampleRate) goto L13;
        return true;
    L13:
        return false;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public AudioProcessor.AudioFormat configure(AudioProcessor.AudioFormat r4) throws AudioProcessor.UnhandledAudioFormatException {
        int r3 = r4.encoding;
        if (r3 != 2) goto L5;
    L9:
        int r5 = this.pendingOutputSampleRate;
        if (r5 != (-1)) goto L12;
        r5 = r4.sampleRate;
    L12:
        this.pendingInputAudioFormat = r4;
        AudioProcessor.AudioFormat r6 = new AudioProcessor.AudioFormat(r5, r4.channelCount, r4.encoding);
        this.pendingOutputAudioFormat = r6;
        this.pendingSonicRecreation = true;
        return r6;
    L5:
        if (r3 == 4) goto L9;
        throw new AudioProcessor.UnhandledAudioFormatException(r4);
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public void flush(AudioProcessor.StreamMetadata r11) {
        if (isActive() == false) goto L14;
        AudioProcessor.AudioFormat r12 = this.pendingInputAudioFormat;
        this.inputAudioFormat = r12;
        AudioProcessor.AudioFormat r3 = this.pendingOutputAudioFormat;
        this.outputAudioFormat = r3;
        if (this.pendingSonicRecreation == false) goto L11;
        int r4 = r12.sampleRate;
        int r5 = r12.channelCount;
        float r6 = this.speed;
        float r7 = this.pitch;
        int r8 = r3.sampleRate;
        if (r12.encoding != 4) goto L9;
        boolean r9 = true;
    L10:
        this.sonic = new Sonic(r4, r5, r6, r7, r8, r9);
        goto L14
    L9:
        r9 = false;
        goto L10
    L11:
        Sonic r13 = this.sonic;
        if (r13 == null) goto L14;
        r13.flush();
    L14:
        this.outputBuffer = AudioProcessor.EMPTY_BUFFER;
        this.inputBytes = 0;
        this.outputBytes = 0;
        this.inputEnded = false;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public long getDurationAfterProcessorApplied(long r3) {
        return getPlayoutDuration(r3);
    }

    public long getMediaDuration(long r11) {
        if (this.outputBytes < 1024) goto L11;
        long r6 = this.inputBytes - ((long) ((Sonic) Preconditions.t(this.sonic)).getPendingInputBytes());
        int r3 = this.outputAudioFormat.sampleRate;
        int r4 = this.inputAudioFormat.sampleRate;
        if (r3 != r4) goto L9;
        return Util.scaleLargeTimestamp(r11, r6, this.outputBytes);
    L9:
        return Util.scaleLargeTimestamp(r11, r6 * ((long) r3), this.outputBytes * ((long) r4));
    L11:
        return (long) (((double) this.speed) * r11);
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public ByteBuffer getOutput() {
        Sonic r3 = this.sonic;
        if (r3 == null) goto L11;
        int r4 = r3.getOutputSize();
        if (r4 <= 0) goto L11;
        if (this.buffer.capacity() >= r4) goto L9;
        this.buffer = ByteBuffer.allocateDirect(r4).order(ByteOrder.nativeOrder());
    L10:
        r3.getOutput(this.buffer);
        this.buffer.flip();
        this.outputBytes += (long) r4;
        this.outputBuffer = this.buffer;
        goto L11
    L9:
        this.buffer.clear();
    L11:
        ByteBuffer r5 = this.outputBuffer;
        this.outputBuffer = AudioProcessor.EMPTY_BUFFER;
        return r5;
    }

    public long getPlayoutDuration(long r11) {
        if (this.outputBytes < 1024) goto L11;
        long r8 = this.inputBytes - ((long) ((Sonic) Preconditions.t(this.sonic)).getPendingInputBytes());
        int r3 = this.outputAudioFormat.sampleRate;
        int r4 = this.inputAudioFormat.sampleRate;
        if (r3 != r4) goto L9;
        return Util.scaleLargeTimestamp(r11, this.outputBytes, r8);
    L9:
        return Util.scaleLargeTimestamp(r11, this.outputBytes * ((long) r4), r8 * ((long) r3));
    L11:
        return (long) (r11 / ((double) this.speed));
    }

    public long getProcessedInputBytes() {
        return this.inputBytes - ((long) ((Sonic) Preconditions.t(this.sonic)).getPendingInputBytes());
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public boolean isActive() {
        if (this.pendingOutputAudioFormat.sampleRate != (-1)) goto L5;
        return false;
    L5:
        if (this.shouldBeActiveWithDefaultParameters == false) goto L7;
        return true;
    L7:
        if (areParametersSetToDefaultValues() == true) goto L13;
        return true;
    L13:
        return false;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public boolean isEnded() {
        if (this.inputEnded == false) goto L10;
        Sonic r3 = this.sonic;
        if (r3 != null) goto L7;
        return true;
    L7:
        if (r3.getOutputSize() != 0) goto L13;
        return true;
    L13:
        return false;
    L10:
        return false;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public void queueEndOfStream() {
        Sonic r3 = this.sonic;
        if (r3 == null) goto L5;
        r3.queueEndOfStream();
    L5:
        this.inputEnded = true;
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public void queueInput(ByteBuffer r7) {
        if (r7.hasRemaining() == true) goto L5;
        return;
    L5:
        Sonic r3 = (Sonic) Preconditions.t(this.sonic);
        this.inputBytes += (long) r7.remaining();
        r3.queueInput(r7);
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public void reset() {
        this.speed = 1.0f;
        this.pitch = 1.0f;
        AudioProcessor.AudioFormat r3 = AudioProcessor.AudioFormat.NOT_SET;
        this.pendingInputAudioFormat = r3;
        this.pendingOutputAudioFormat = r3;
        this.inputAudioFormat = r3;
        this.outputAudioFormat = r3;
        ByteBuffer r4 = AudioProcessor.EMPTY_BUFFER;
        this.buffer = r4;
        this.outputBuffer = r4;
        this.pendingOutputSampleRate = -1;
        this.pendingSonicRecreation = false;
        this.sonic = null;
        this.inputBytes = 0;
        this.outputBytes = 0;
        this.inputEnded = false;
    }

    public void setOutputSampleRateHz(int r3) {
        if (r3 == (-1)) goto L7;
        if (r3 > 0) goto L7;
        boolean r4 = false;
    L8:
        Preconditions.d(r4);
        this.pendingOutputSampleRate = r3;
        return;
    L7:
        r4 = true;
        goto L8
    }

    public void setPitch(@FloatRange(from = 0.0d, fromInclusive = false) float r3) {
        if (r3 <= 0.0f) goto L5;
        boolean r4 = true;
    L6:
        Preconditions.d(r4);
        if (this.pitch == r3) goto L10;
        this.pitch = r3;
        this.pendingSonicRecreation = true;
        return;
    L10:
        return;
    L5:
        r4 = false;
        goto L6
    }

    public void setSpeed(@FloatRange(from = 0.0d, fromInclusive = false) float r3) {
        if (r3 <= 0.0f) goto L5;
        boolean r4 = true;
    L6:
        Preconditions.d(r4);
        if (this.speed == r3) goto L10;
        this.speed = r3;
        this.pendingSonicRecreation = true;
        return;
    L10:
        return;
    L5:
        r4 = false;
        goto L6
    }

    SonicAudioProcessor(boolean r3) {
        this.speed = 1.0f;
        this.pitch = 1.0f;
        AudioProcessor.AudioFormat r4 = AudioProcessor.AudioFormat.NOT_SET;
        this.pendingInputAudioFormat = r4;
        this.pendingOutputAudioFormat = r4;
        this.inputAudioFormat = r4;
        this.outputAudioFormat = r4;
        ByteBuffer r5 = AudioProcessor.EMPTY_BUFFER;
        this.buffer = r5;
        this.outputBuffer = r5;
        this.pendingOutputSampleRate = -1;
        this.shouldBeActiveWithDefaultParameters = r3;
    }
}
