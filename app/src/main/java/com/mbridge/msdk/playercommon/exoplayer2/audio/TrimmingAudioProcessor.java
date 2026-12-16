package com.mbridge.msdk.playercommon.exoplayer2.audio;

import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes5.dex */
final class TrimmingAudioProcessor implements AudioProcessor {
    private ByteBuffer buffer;
    private int channelCount;
    private byte[] endBuffer;
    private int endBufferSize;
    private boolean inputEnded;
    private boolean isActive;
    private ByteBuffer outputBuffer;
    private int pendingTrimStartBytes;
    private int sampleRateHz;
    private int trimEndFrames;
    private int trimStartFrames;

    public TrimmingAudioProcessor() {
        ByteBuffer r3 = AudioProcessor.EMPTY_BUFFER;
        this.buffer = r3;
        this.outputBuffer = r3;
        this.channelCount = -1;
        this.sampleRateHz = -1;
        this.endBuffer = new byte[0];
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.audio.AudioProcessor
    public boolean configure(int r3, int r4, int r5) throws AudioProcessor.UnhandledFormatException {
        if (r5 != 2) goto L15;
        this.channelCount = r4;
        this.sampleRateHz = r3;
        int r6 = this.trimEndFrames;
        this.endBuffer = new byte[(r6 * r4) * 2];
        this.endBufferSize = 0;
        int r7 = this.trimStartFrames;
        this.pendingTrimStartBytes = (r4 * r7) * 2;
        boolean r8 = this.isActive;
        if (r7 != 0) goto L9;
        if (r6 != 0) goto L9;
        boolean r9 = false;
    L10:
        this.isActive = r9;
        if (r8 == r9) goto L13;
        return true;
    L13:
        return false;
    L9:
        r9 = true;
        goto L10
    L15:
        throw new AudioProcessor.UnhandledFormatException(r3, r4, r5);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.audio.AudioProcessor
    public void flush() {
        this.outputBuffer = AudioProcessor.EMPTY_BUFFER;
        this.inputEnded = false;
        this.pendingTrimStartBytes = 0;
        this.endBufferSize = 0;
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
        return this.isActive;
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
        int r6 = Math.min(r5, this.pendingTrimStartBytes);
        this.pendingTrimStartBytes -= r6;
        r8.position(r3 + r6);
        if (this.pendingTrimStartBytes <= 0) goto L5;
        return;
    L5:
        int r7 = r5 - r6;
        int r9 = (this.endBufferSize + r7) - this.endBuffer.length;
        if (this.buffer.capacity() >= r9) goto L8;
        this.buffer = ByteBuffer.allocateDirect(r9).order(ByteOrder.nativeOrder());
    L9:
        int r10 = Util.constrainValue(r9, 0, this.endBufferSize);
        this.buffer.put(this.endBuffer, 0, r10);
        int r11 = Util.constrainValue(r9 - r10, 0, r7);
        r8.limit(r8.position() + r11);
        this.buffer.put(r8);
        r8.limit(r4);
        int r12 = r7 - r11;
        int r13 = this.endBufferSize - r10;
        this.endBufferSize = r13;
        byte[] r14 = this.endBuffer;
        System.arraycopy(r14, r10, r14, 0, r13);
        r8.get(this.endBuffer, this.endBufferSize, r12);
        this.endBufferSize += r12;
        this.buffer.flip();
        this.outputBuffer = this.buffer;
        return;
    L8:
        this.buffer.clear();
        goto L9
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.audio.AudioProcessor
    public void reset() {
        flush();
        this.buffer = AudioProcessor.EMPTY_BUFFER;
        this.channelCount = -1;
        this.sampleRateHz = -1;
        this.endBuffer = new byte[0];
    }

    public void setTrimFrameCount(int r3, int r4) {
        this.trimStartFrames = r3;
        this.trimEndFrames = r4;
    }
}
