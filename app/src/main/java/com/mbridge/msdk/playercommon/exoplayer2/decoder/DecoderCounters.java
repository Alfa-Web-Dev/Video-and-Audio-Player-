package com.mbridge.msdk.playercommon.exoplayer2.decoder;

/* JADX INFO: loaded from: classes5.dex */
public final class DecoderCounters {
    public int decoderInitCount;
    public int decoderReleaseCount;
    public int droppedBufferCount;
    public int droppedToKeyframeCount;
    public int inputBufferCount;
    public int maxConsecutiveDroppedBufferCount;
    public int renderedOutputBufferCount;
    public int skippedInputBufferCount;
    public int skippedOutputBufferCount;

    public DecoderCounters() {
    }

    public synchronized void ensureUpdated() {
        monitor-enter(this);
        monitor-exit(this);
    }

    public void merge(DecoderCounters r3) {
        this.decoderInitCount += r3.decoderInitCount;
        this.decoderReleaseCount += r3.decoderReleaseCount;
        this.inputBufferCount += r3.inputBufferCount;
        this.skippedInputBufferCount += r3.skippedInputBufferCount;
        this.renderedOutputBufferCount += r3.renderedOutputBufferCount;
        this.skippedOutputBufferCount += r3.skippedOutputBufferCount;
        this.droppedBufferCount += r3.droppedBufferCount;
        this.maxConsecutiveDroppedBufferCount = Math.max(this.maxConsecutiveDroppedBufferCount, r3.maxConsecutiveDroppedBufferCount);
        this.droppedToKeyframeCount += r3.droppedToKeyframeCount;
    }
}
