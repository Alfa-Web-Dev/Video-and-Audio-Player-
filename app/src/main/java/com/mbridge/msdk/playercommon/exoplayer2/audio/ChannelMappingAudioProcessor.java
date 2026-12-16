package com.mbridge.msdk.playercommon.exoplayer2.audio;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
final class ChannelMappingAudioProcessor implements AudioProcessor {
    private boolean active;
    private ByteBuffer buffer;
    private int channelCount;
    private boolean inputEnded;
    private ByteBuffer outputBuffer;

    @Nullable
    private int[] outputChannels;

    @Nullable
    private int[] pendingOutputChannels;
    private int sampleRateHz;

    public ChannelMappingAudioProcessor() {
        ByteBuffer r3 = AudioProcessor.EMPTY_BUFFER;
        this.buffer = r3;
        this.outputBuffer = r3;
        this.channelCount = -1;
        this.sampleRateHz = -1;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.audio.AudioProcessor
    public boolean configure(int r6, int r7, int r8) throws AudioProcessor.UnhandledFormatException {
        boolean r3 = Arrays.equals(this.pendingOutputChannels, this.outputChannels);
        boolean r4 = !r3;
        int[] r5 = this.pendingOutputChannels;
        this.outputChannels = r5;
        if (r5 != null) goto L7;
        this.active = false;
        return r4;
    L7:
        if (r8 != 2) goto L32;
        if (r3 == true) goto L10;
    L14:
        this.sampleRateHz = r6;
        this.channelCount = r7;
        if (r7 == r5.length) goto L17;
        boolean r9 = true;
    L18:
        this.active = r9;
        int r10 = 0;
    L19:
        int[] r11 = this.outputChannels;
        if (r10 >= r11.length) goto L30;
        int r12 = r11[r10];
        if (r12 >= r7) goto L29;
        boolean r13 = this.active;
        if (r12 == r10) goto L26;
        boolean r14 = true;
    L27:
        this.active = r14 | r13;
        r10 = r10 + 1;
        goto L19
    L26:
        r14 = false;
        goto L27
    L29:
        throw new AudioProcessor.UnhandledFormatException(r6, r7, r8);
    L30:
        return true;
    L17:
        r9 = false;
        goto L18
    L10:
        if (this.sampleRateHz != r6) goto L14;
        if (this.channelCount != r7) goto L14;
        return false;
    L32:
        throw new AudioProcessor.UnhandledFormatException(r6, r7, r8);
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
        int[] r3 = this.outputChannels;
        if (r3 != null) goto L7;
        return this.channelCount;
    L7:
        return r3.length;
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
        return this.active;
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
    public void queueInput(ByteBuffer r9) {
        if (this.outputChannels == null) goto L5;
        boolean r3 = true;
    L6:
        Assertions.checkState(r3);
        int r4 = r9.position();
        int r5 = r9.limit();
        int r6 = (((r5 - r4) / (this.channelCount * 2)) * this.outputChannels.length) * 2;
        if (this.buffer.capacity() >= r6) goto L9;
        this.buffer = ByteBuffer.allocateDirect(r6).order(ByteOrder.nativeOrder());
    L10:
        if (r4 >= r5) goto L15;
        int[] r7 = this.outputChannels;
        int r8 = r7.length;
        int r10 = 0;
    L12:
        if (r10 >= r8) goto L14;
        this.buffer.putShort(r9.getShort((r7[r10] * 2) + r4));
        r10 = r10 + 1;
        goto L12
    L14:
        r4 = r4 + (this.channelCount * 2);
        goto L10
    L15:
        r9.position(r5);
        this.buffer.flip();
        this.outputBuffer = this.buffer;
        return;
    L9:
        this.buffer.clear();
        goto L10
    L5:
        r3 = false;
        goto L6
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.audio.AudioProcessor
    public void reset() {
        flush();
        this.buffer = AudioProcessor.EMPTY_BUFFER;
        this.channelCount = -1;
        this.sampleRateHz = -1;
        this.outputChannels = null;
        this.pendingOutputChannels = null;
        this.active = false;
    }

    public void setChannelMap(@Nullable int[] r3) {
        this.pendingOutputChannels = r3;
    }
}
