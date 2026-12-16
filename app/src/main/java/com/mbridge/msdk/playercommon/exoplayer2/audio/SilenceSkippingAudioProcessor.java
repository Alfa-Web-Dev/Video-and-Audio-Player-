package com.mbridge.msdk.playercommon.exoplayer2.audio;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes5.dex */
public final class SilenceSkippingAudioProcessor implements AudioProcessor {
    private static final long MINIMUM_SILENCE_DURATION_US = 150000;
    private static final long PADDING_SILENCE_US = 20000;
    private static final short SILENCE_THRESHOLD_LEVEL = 1024;
    private static final byte SILENCE_THRESHOLD_LEVEL_MSB = 4;
    private static final int STATE_MAYBE_SILENT = 1;
    private static final int STATE_NOISY = 0;
    private static final int STATE_SILENT = 2;
    private ByteBuffer buffer;
    private int bytesPerFrame;
    private int channelCount;
    private boolean enabled;
    private boolean hasOutputNoise;
    private boolean inputEnded;
    private byte[] maybeSilenceBuffer;
    private int maybeSilenceBufferSize;
    private ByteBuffer outputBuffer;
    private byte[] paddingBuffer;
    private int paddingSize;
    private int sampleRateHz;
    private long skippedFrames;
    private int state;

    @Retention(RetentionPolicy.SOURCE)
    private @interface State {
    }

    public SilenceSkippingAudioProcessor() {
        ByteBuffer r3 = AudioProcessor.EMPTY_BUFFER;
        this.buffer = r3;
        this.outputBuffer = r3;
        this.channelCount = -1;
        this.sampleRateHz = -1;
        this.maybeSilenceBuffer = new byte[0];
        this.paddingBuffer = new byte[0];
    }

    private int durationUsToFrames(long r3) {
        return (int) ((r3 * ((long) this.sampleRateHz)) / 1000000);
    }

    private int findNoiseLimit(ByteBuffer r4) {
        int r3 = r4.limit() - 1;
    L4:
        if (r3 < r4.position()) goto L11;
        if (Math.abs(r4.get(r3)) > 4) goto L7;
        r3 = r3 - 2;
        goto L4
    L7:
        int r5 = this.bytesPerFrame;
        return ((r3 / r5) * r5) + r5;
    L11:
        return r4.position();
    }

    private int findNoisePosition(ByteBuffer r4) {
        int r3 = r4.position() + 1;
    L4:
        if (r3 >= r4.limit()) goto L11;
        if (Math.abs(r4.get(r3)) > 4) goto L7;
        r3 = r3 + 2;
        goto L4
    L7:
        int r5 = this.bytesPerFrame;
        return r5 * (r3 / r5);
    L11:
        return r4.limit();
    }

    private void output(byte[] r3, int r4) {
        prepareForOutput(r4);
        this.buffer.put(r3, 0, r4);
        this.buffer.flip();
        this.outputBuffer = this.buffer;
    }

    private void prepareForOutput(int r3) {
        if (this.buffer.capacity() >= r3) goto L5;
        this.buffer = ByteBuffer.allocateDirect(r3).order(ByteOrder.nativeOrder());
    L6:
        if (r3 <= 0) goto L9;
        this.hasOutputNoise = true;
        return;
    L9:
        return;
    L5:
        this.buffer.clear();
        goto L6
    }

    private void processMaybeSilence(ByteBuffer r10) {
        int r3 = r10.limit();
        int r4 = findNoisePosition(r10);
        int r5 = r4 - r10.position();
        byte[] r6 = this.maybeSilenceBuffer;
        int r7 = r6.length;
        int r8 = this.maybeSilenceBufferSize;
        int r9 = r7 - r8;
        if (r4 >= r3) goto L7;
        if (r5 >= r9) goto L7;
        output(r6, r8);
        this.maybeSilenceBufferSize = 0;
        this.state = 0;
        return;
    L7:
        int r11 = Math.min(r5, r9);
        r10.limit(r10.position() + r11);
        r10.get(this.maybeSilenceBuffer, this.maybeSilenceBufferSize, r11);
        int r12 = this.maybeSilenceBufferSize + r11;
        this.maybeSilenceBufferSize = r12;
        byte[] r13 = this.maybeSilenceBuffer;
        if (r12 == r13.length) goto L10;
    L14:
        r10.limit(r3);
        return;
    L10:
        if (this.hasOutputNoise == false) goto L12;
        output(r13, this.paddingSize);
        this.skippedFrames += (long) ((this.maybeSilenceBufferSize - (this.paddingSize * 2)) / this.bytesPerFrame);
    L13:
        updatePaddingBuffer(r10, this.maybeSilenceBuffer, this.maybeSilenceBufferSize);
        this.maybeSilenceBufferSize = 0;
        this.state = 2;
        goto L14
    L12:
        this.skippedFrames += (long) ((r12 - this.paddingSize) / this.bytesPerFrame);
        goto L13
    }

    private void processNoisy(ByteBuffer r4) {
        int r3 = r4.limit();
        r4.limit(Math.min(r3, r4.position() + this.maybeSilenceBuffer.length));
        int r5 = findNoiseLimit(r4);
        if (r5 != r4.position()) goto L5;
        this.state = 1;
    L6:
        r4.limit(r3);
        return;
    L5:
        r4.limit(r5);
        output(r4);
        goto L6
    }

    private void processSilence(ByteBuffer r7) {
        int r3 = r7.limit();
        int r4 = findNoisePosition(r7);
        r7.limit(r4);
        this.skippedFrames += (long) (r7.remaining() / this.bytesPerFrame);
        updatePaddingBuffer(r7, this.paddingBuffer, this.paddingSize);
        if (r4 >= r3) goto L6;
        output(this.paddingBuffer, this.paddingSize);
        this.state = 0;
        r7.limit(r3);
        return;
    }

    private void updatePaddingBuffer(ByteBuffer r5, byte[] r6, int r7) {
        int r3 = Math.min(r5.remaining(), this.paddingSize);
        int r4 = this.paddingSize - r3;
        System.arraycopy(r6, r7 - r4, this.paddingBuffer, 0, r4);
        r5.position(r5.limit() - r3);
        r5.get(this.paddingBuffer, r4, r3);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.audio.AudioProcessor
    public boolean configure(int r3, int r4, int r5) throws AudioProcessor.UnhandledFormatException {
        if (r5 != 2) goto L13;
        if (this.sampleRateHz == r3) goto L7;
    L10:
        this.sampleRateHz = r3;
        this.channelCount = r4;
        this.bytesPerFrame = r4 * 2;
        return true;
    L7:
        if (this.channelCount != r4) goto L10;
        return false;
    L13:
        throw new AudioProcessor.UnhandledFormatException(r3, r4, r5);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.audio.AudioProcessor
    public void flush() {
        if (isActive() == false) goto L10;
        int r3 = durationUsToFrames(MINIMUM_SILENCE_DURATION_US) * this.bytesPerFrame;
        if (this.maybeSilenceBuffer.length == r3) goto L7;
        this.maybeSilenceBuffer = new byte[r3];
    L7:
        int r4 = durationUsToFrames(20000) * this.bytesPerFrame;
        this.paddingSize = r4;
        if (this.paddingBuffer.length == r4) goto L10;
        this.paddingBuffer = new byte[r4];
    L10:
        this.state = 0;
        this.outputBuffer = AudioProcessor.EMPTY_BUFFER;
        this.inputEnded = false;
        this.skippedFrames = 0;
        this.maybeSilenceBufferSize = 0;
        this.hasOutputNoise = false;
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
        return this.sampleRateHz;
    }

    public long getSkippedFrames() {
        return this.skippedFrames;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.audio.AudioProcessor
    public boolean isActive() {
        if (this.sampleRateHz != (-1)) goto L5;
        return false;
    L5:
        if (this.enabled == false) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.audio.AudioProcessor
    public boolean isEnded() {
        if (this.inputEnded == true) goto L5;
        return false;
    L5:
        if (this.outputBuffer != AudioProcessor.EMPTY_BUFFER) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.audio.AudioProcessor
    public void queueEndOfStream() {
        this.inputEnded = true;
        int r3 = this.maybeSilenceBufferSize;
        if (r3 <= 0) goto L6;
        output(this.maybeSilenceBuffer, r3);
    L6:
        if (this.hasOutputNoise == true) goto L9;
        this.skippedFrames += (long) (this.paddingSize / this.bytesPerFrame);
        return;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.audio.AudioProcessor
    public void queueInput(ByteBuffer r3) {
    L3:
        if (r3.hasRemaining() == false) goto L17;
        if (this.outputBuffer.hasRemaining() == true) goto L29;
        int r4 = this.state;
        if (r4 != 0) goto L9;
        processNoisy(r3);
        goto L3
    L9:
        if (r4 != 1) goto L11;
        processMaybeSilence(r3);
        goto L3
    L11:
        if (r4 != 2) goto L14;
        processSilence(r3);
        goto L3
    L14:
        throw new IllegalStateException();
    L29:
        return;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.audio.AudioProcessor
    public void reset() {
        this.enabled = false;
        flush();
        this.buffer = AudioProcessor.EMPTY_BUFFER;
        this.channelCount = -1;
        this.sampleRateHz = -1;
        this.paddingSize = 0;
        this.maybeSilenceBuffer = new byte[0];
        this.paddingBuffer = new byte[0];
    }

    public void setEnabled(boolean r3) {
        this.enabled = r3;
        flush();
    }

    private void output(ByteBuffer r3) {
        prepareForOutput(r3.remaining());
        this.buffer.put(r3);
        this.buffer.flip();
        this.outputBuffer = this.buffer;
    }
}
