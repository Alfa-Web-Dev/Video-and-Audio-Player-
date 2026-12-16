package com.mbridge.msdk.playercommon.exoplayer2.audio;

import com.inmobi.media.core.config.models.AdConfig;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes5.dex */
final class ResamplingAudioProcessor implements AudioProcessor {
    private ByteBuffer buffer;
    private int channelCount;
    private int encoding;
    private boolean inputEnded;
    private ByteBuffer outputBuffer;
    private int sampleRateHz;

    public ResamplingAudioProcessor() {
        this.sampleRateHz = -1;
        this.channelCount = -1;
        this.encoding = 0;
        ByteBuffer r3 = AudioProcessor.EMPTY_BUFFER;
        this.buffer = r3;
        this.outputBuffer = r3;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.audio.AudioProcessor
    public boolean configure(int r3, int r4, int r5) throws AudioProcessor.UnhandledFormatException {
        if (r5 == 3) goto L14;
        if (r5 == 2) goto L14;
        if (r5 == Integer.MIN_VALUE) goto L14;
        if (r5 == 1073741824) goto L14;
        throw new AudioProcessor.UnhandledFormatException(r3, r4, r5);
    L14:
        if (this.sampleRateHz == r3) goto L16;
    L21:
        this.sampleRateHz = r3;
        this.channelCount = r4;
        this.encoding = r5;
        return true;
    L16:
        if (this.channelCount != r4) goto L21;
        if (this.encoding != r5) goto L21;
        return false;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.audio.AudioProcessor
    public void flush() {
        this.outputBuffer = AudioProcessor.EMPTY_BUFFER;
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
        return this.sampleRateHz;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.audio.AudioProcessor
    public boolean isActive() {
        int r3 = this.encoding;
        if (r3 != 0) goto L5;
        return false;
    L5:
        if (r3 == 2) goto L10;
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
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.audio.AudioProcessor
    public void queueInput(ByteBuffer r8) {
        int r3 = r8.position();
        int r4 = r8.limit();
        int r5 = r4 - r3;
        int r6 = this.encoding;
        if (r6 == Integer.MIN_VALUE) goto L10;
        if (r6 == 3) goto L9;
        if (r6 != 1073741824) goto L8;
        int r7 = r5 / 2;
    L12:
        if (this.buffer.capacity() >= r7) goto L14;
        this.buffer = ByteBuffer.allocateDirect(r7).order(ByteOrder.nativeOrder());
    L15:
        int r9 = this.encoding;
        if (r9 == Integer.MIN_VALUE) goto L25;
        if (r9 == 3) goto L23;
        if (r9 != 1073741824) goto L22;
    L19:
        if (r3 >= r4) goto L27;
        this.buffer.put(r8.get(r3 + 2));
        this.buffer.put(r8.get(r3 + 3));
        r3 = r3 + 4;
    L27:
        r8.position(r8.limit());
        this.buffer.flip();
        this.outputBuffer = this.buffer;
        return;
    L22:
        throw new IllegalStateException();
    L23:
        if (r3 >= r4) goto L27;
        this.buffer.put((byte) 0);
        this.buffer.put((byte) ((r8.get(r3) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) - 128));
        r3 = r3 + 1;
    L25:
        if (r3 >= r4) goto L27;
        this.buffer.put(r8.get(r3 + 1));
        this.buffer.put(r8.get(r3 + 2));
        r3 = r3 + 3;
        goto L25
    L14:
        this.buffer.clear();
        goto L15
    L8:
        throw new IllegalStateException();
    L9:
        r7 = r5 * 2;
        goto L12
    L10:
        r5 = r5 / 3;
        goto L9
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.audio.AudioProcessor
    public void reset() {
        flush();
        this.sampleRateHz = -1;
        this.channelCount = -1;
        this.encoding = 0;
        this.buffer = AudioProcessor.EMPTY_BUFFER;
    }
}
