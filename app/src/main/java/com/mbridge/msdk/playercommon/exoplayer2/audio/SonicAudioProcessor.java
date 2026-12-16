package com.mbridge.msdk.playercommon.exoplayer2.audio;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;

/* JADX INFO: loaded from: classes5.dex */
public final class SonicAudioProcessor implements AudioProcessor {
    private static final float CLOSE_THRESHOLD = 0.01f;
    public static final float MAXIMUM_PITCH = 8.0f;
    public static final float MAXIMUM_SPEED = 8.0f;
    public static final float MINIMUM_PITCH = 0.1f;
    public static final float MINIMUM_SPEED = 0.1f;
    private static final int MIN_BYTES_FOR_SPEEDUP_CALCULATION = 1024;
    public static final int SAMPLE_RATE_NO_CHANGE = -1;
    private ByteBuffer buffer;
    private int channelCount;
    private long inputBytes;
    private boolean inputEnded;
    private ByteBuffer outputBuffer;
    private long outputBytes;
    private int outputSampleRateHz;
    private int pendingOutputSampleRateHz;
    private float pitch;
    private int sampleRateHz;
    private ShortBuffer shortBuffer;

    @Nullable
    private Sonic sonic;
    private float speed;

    public SonicAudioProcessor() {
        this.speed = 1.0f;
        this.pitch = 1.0f;
        this.channelCount = -1;
        this.sampleRateHz = -1;
        this.outputSampleRateHz = -1;
        ByteBuffer r3 = AudioProcessor.EMPTY_BUFFER;
        this.buffer = r3;
        this.shortBuffer = r3.asShortBuffer();
        this.outputBuffer = r3;
        this.pendingOutputSampleRateHz = -1;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.audio.AudioProcessor
    public boolean configure(int r3, int r4, int r5) throws AudioProcessor.UnhandledFormatException {
        if (r5 != 2) goto L18;
        int r6 = this.pendingOutputSampleRateHz;
        if (r6 != (-1)) goto L8;
        r6 = r3;
    L8:
        if (this.sampleRateHz == r3) goto L10;
    L15:
        this.sampleRateHz = r3;
        this.channelCount = r4;
        this.outputSampleRateHz = r6;
        this.sonic = null;
        return true;
    L10:
        if (this.channelCount != r4) goto L15;
        if (this.outputSampleRateHz != r6) goto L15;
        return false;
    L18:
        throw new AudioProcessor.UnhandledFormatException(r3, r4, r5);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.audio.AudioProcessor
    public void flush() {
        if (isActive() == false) goto L8;
        Sonic r3 = this.sonic;
        if (r3 != null) goto L7;
        this.sonic = new Sonic(this.sampleRateHz, this.channelCount, this.speed, this.pitch, this.outputSampleRateHz);
        goto L8
    L7:
        r3.flush();
    L8:
        this.outputBuffer = AudioProcessor.EMPTY_BUFFER;
        this.inputBytes = 0;
        this.outputBytes = 0;
        this.inputEnded = false;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.audio.AudioProcessor
    public ByteBuffer getOutput() {
        ByteBuffer r3 = this.outputBuffer;
        this.outputBuffer = AudioProcessor.EMPTY_BUFFER;
        return r3;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.audio.AudioProcessor
    public int getOutputChannelCount() {
        return this.channelCount;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.audio.AudioProcessor
    public int getOutputEncoding() {
        return 2;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.audio.AudioProcessor
    public int getOutputSampleRateHz() {
        return this.outputSampleRateHz;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.audio.AudioProcessor
    public boolean isActive() {
        if (this.sampleRateHz != (-1)) goto L5;
        return false;
    L5:
        if (Math.abs(this.speed - 1.0f) < CLOSE_THRESHOLD) goto L7;
        return true;
    L7:
        if (Math.abs(this.pitch - 1.0f) < CLOSE_THRESHOLD) goto L9;
        return true;
    L9:
        if (this.outputSampleRateHz == this.sampleRateHz) goto L16;
        return true;
    L16:
        return false;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.audio.AudioProcessor
    public boolean isEnded() {
        if (this.inputEnded == false) goto L10;
        Sonic r3 = this.sonic;
        if (r3 != null) goto L7;
        return true;
    L7:
        if (r3.getFramesAvailable() != 0) goto L13;
        return true;
    L13:
        return false;
    L10:
        return false;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.audio.AudioProcessor
    public void queueEndOfStream() {
        if (this.sonic == null) goto L5;
        boolean r3 = true;
    L6:
        Assertions.checkState(r3);
        this.sonic.queueEndOfStream();
        this.inputEnded = true;
        return;
    L5:
        r3 = false;
        goto L6
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.audio.AudioProcessor
    public void queueInput(ByteBuffer r7) {
        if (this.sonic == null) goto L5;
        boolean r3 = true;
    L6:
        Assertions.checkState(r3);
        if (r7.hasRemaining() == false) goto L9;
        ShortBuffer r4 = r7.asShortBuffer();
        int r5 = r7.remaining();
        this.inputBytes += (long) r5;
        this.sonic.queueInput(r4);
        r7.position(r7.position() + r5);
    L9:
        int r8 = (this.sonic.getFramesAvailable() * this.channelCount) * 2;
        if (r8 > 0) goto L12;
        return;
    L12:
        if (this.buffer.capacity() >= r8) goto L14;
        ByteBuffer r6 = ByteBuffer.allocateDirect(r8).order(ByteOrder.nativeOrder());
        this.buffer = r6;
        this.shortBuffer = r6.asShortBuffer();
    L15:
        this.sonic.getOutput(this.shortBuffer);
        this.outputBytes += (long) r8;
        this.buffer.limit(r8);
        this.outputBuffer = this.buffer;
        return;
    L14:
        this.buffer.clear();
        this.shortBuffer.clear();
        goto L15
    L5:
        r3 = false;
        goto L6
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.audio.AudioProcessor
    public void reset() {
        this.speed = 1.0f;
        this.pitch = 1.0f;
        this.channelCount = -1;
        this.sampleRateHz = -1;
        this.outputSampleRateHz = -1;
        ByteBuffer r3 = AudioProcessor.EMPTY_BUFFER;
        this.buffer = r3;
        this.shortBuffer = r3.asShortBuffer();
        this.outputBuffer = r3;
        this.pendingOutputSampleRateHz = -1;
        this.sonic = null;
        this.inputBytes = 0;
        this.outputBytes = 0;
        this.inputEnded = false;
    }

    public long scaleDurationForSpeedup(long r11) {
        long r4 = this.outputBytes;
        if (r4 < 1024) goto L11;
        int r3 = this.outputSampleRateHz;
        int r5 = this.sampleRateHz;
        if (r3 != r5) goto L9;
        return Util.scaleLargeTimestamp(r11, this.inputBytes, r4);
    L9:
        return Util.scaleLargeTimestamp(r11, this.inputBytes * ((long) r3), r4 * ((long) r5));
    L11:
        return (long) (((double) this.speed) * r11);
    }

    public void setOutputSampleRateHz(int r3) {
        this.pendingOutputSampleRateHz = r3;
    }

    public float setPitch(float r3) {
        float r4 = Util.constrainValue(r3, 0.1f, 8.0f);
        if (this.pitch == r4) goto L5;
        this.pitch = r4;
        this.sonic = null;
    L5:
        flush();
        return r4;
    }

    public float setSpeed(float r3) {
        float r4 = Util.constrainValue(r3, 0.1f, 8.0f);
        if (this.speed == r4) goto L5;
        this.speed = r4;
        this.sonic = null;
    L5:
        flush();
        return r4;
    }
}
