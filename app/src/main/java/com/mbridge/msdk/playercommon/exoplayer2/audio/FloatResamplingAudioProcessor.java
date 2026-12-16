package com.mbridge.msdk.playercommon.exoplayer2.audio;

import com.inmobi.media.core.config.models.AdConfig;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes5.dex */
final class FloatResamplingAudioProcessor implements AudioProcessor {
    private static final int FLOAT_NAN_AS_INT = 0;
    private static final double PCM_32_BIT_INT_TO_PCM_32_BIT_FLOAT_FACTOR = 4.656612875245797E-10d;
    private ByteBuffer buffer;
    private int channelCount;
    private boolean inputEnded;
    private ByteBuffer outputBuffer;
    private int sampleRateHz;
    private int sourceEncoding;

    static {
        FLOAT_NAN_AS_INT = Float.floatToIntBits(Float.NaN);
    }

    public FloatResamplingAudioProcessor() {
        this.sampleRateHz = -1;
        this.channelCount = -1;
        this.sourceEncoding = 0;
        ByteBuffer r3 = AudioProcessor.EMPTY_BUFFER;
        this.buffer = r3;
        this.outputBuffer = r3;
    }

    private static void writePcm32BitFloat(int r4, ByteBuffer r5) {
        int r6 = Float.floatToIntBits((float) (((double) r4) * PCM_32_BIT_INT_TO_PCM_32_BIT_FLOAT_FACTOR));
        if (r6 != FLOAT_NAN_AS_INT) goto L5;
        r6 = Float.floatToIntBits(0.0f);
    L5:
        r5.putInt(r6);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.audio.AudioProcessor
    public boolean configure(int r3, int r4, int r5) throws AudioProcessor.UnhandledFormatException {
        if (Util.isEncodingHighResolutionIntegerPcm(r5) == false) goto L15;
        if (this.sampleRateHz == r3) goto L7;
    L12:
        this.sampleRateHz = r3;
        this.channelCount = r4;
        this.sourceEncoding = r5;
        return true;
    L7:
        if (this.channelCount != r4) goto L12;
        if (this.sourceEncoding != r5) goto L12;
        return false;
    L15:
        throw new AudioProcessor.UnhandledFormatException(r3, r4, r5);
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
        return 4;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.audio.AudioProcessor
    public int getOutputSampleRateHz() {
        return this.sampleRateHz;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.audio.AudioProcessor
    public boolean isActive() {
        return Util.isEncodingHighResolutionIntegerPcm(this.sourceEncoding);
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
    public void queueInput(ByteBuffer r6) {
        if (this.sourceEncoding != 1073741824) goto L5;
        boolean r3 = true;
    L6:
        int r4 = r6.position();
        int r5 = r6.limit();
        int r7 = r5 - r4;
        if (r3 == true) goto L11;
        r7 = (r7 / 3) * 4;
    L11:
        if (this.buffer.capacity() >= r7) goto L13;
        this.buffer = ByteBuffer.allocateDirect(r7).order(ByteOrder.nativeOrder());
    L14:
        if (r3 == false) goto L17;
    L15:
        if (r4 >= r5) goto L19;
        writePcm32BitFloat((((r6.get(r4) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((r6.get(r4 + 1) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8)) | ((r6.get(r4 + 2) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16)) | ((r6.get(r4 + 3) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24), this.buffer);
        r4 = r4 + 4;
    L19:
        r6.position(r6.limit());
        this.buffer.flip();
        this.outputBuffer = this.buffer;
        return;
    L17:
        if (r4 >= r5) goto L19;
        writePcm32BitFloat((((r6.get(r4) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | ((r6.get(r4 + 1) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16)) | ((r6.get(r4 + 2) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24), this.buffer);
        r4 = r4 + 3;
        goto L17
    L13:
        this.buffer.clear();
        goto L14
    L5:
        r3 = false;
        goto L6
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.audio.AudioProcessor
    public void reset() {
        flush();
        this.sampleRateHz = -1;
        this.channelCount = -1;
        this.sourceEncoding = 0;
        this.buffer = AudioProcessor.EMPTY_BUFFER;
    }
}
