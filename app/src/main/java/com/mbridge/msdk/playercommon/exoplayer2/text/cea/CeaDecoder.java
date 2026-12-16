package com.mbridge.msdk.playercommon.exoplayer2.text.cea;

import androidx.annotation.NonNull;
import com.mbridge.msdk.playercommon.exoplayer2.text.Subtitle;
import com.mbridge.msdk.playercommon.exoplayer2.text.SubtitleDecoder;
import com.mbridge.msdk.playercommon.exoplayer2.text.SubtitleDecoderException;
import com.mbridge.msdk.playercommon.exoplayer2.text.SubtitleInputBuffer;
import com.mbridge.msdk.playercommon.exoplayer2.text.SubtitleOutputBuffer;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import java.util.ArrayDeque;
import java.util.PriorityQueue;

/* JADX INFO: loaded from: classes5.dex */
abstract class CeaDecoder implements SubtitleDecoder {
    private static final int NUM_INPUT_BUFFERS = 10;
    private static final int NUM_OUTPUT_BUFFERS = 2;
    private final ArrayDeque<CeaInputBuffer> availableInputBuffers;
    private final ArrayDeque<SubtitleOutputBuffer> availableOutputBuffers;
    private CeaInputBuffer dequeuedInputBuffer;
    private long playbackPositionUs;
    private long queuedInputBufferCount;
    private final PriorityQueue<CeaInputBuffer> queuedInputBuffers;

    /* JADX INFO: renamed from: com.mbridge.msdk.playercommon.exoplayer2.text.cea.CeaDecoder$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private static final class CeaInputBuffer extends SubtitleInputBuffer implements Comparable<CeaInputBuffer> {
        private long queuedInputBufferCount;

        private CeaInputBuffer() {
        }

        static /* synthetic */ long access$202(CeaInputBuffer r3, long r4) {
            r3.queuedInputBufferCount = r4;
            return r4;
        }

        @Override // java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(@NonNull CeaInputBuffer r3) {
            return compareTo2(r3);
        }

        /* synthetic */ CeaInputBuffer(AnonymousClass1 r3) {
            this();
        }

        /* JADX INFO: renamed from: compareTo, reason: avoid collision after fix types in other method */
        public int compareTo2(@NonNull CeaInputBuffer r9) {
            if (isEndOfStream() != r9.isEndOfStream()) goto L5;
            long r3 = this.timeUs - r9.timeUs;
            if (r3 != 0) goto L15;
            r3 = this.queuedInputBufferCount - r9.queuedInputBufferCount;
            if (r3 != 0) goto L15;
            return 0;
        L15:
            if (r3 <= 0) goto L17;
            return 1;
        L17:
            return -1;
        L5:
            if (isEndOfStream() == false) goto L7;
            return 1;
        L7:
            return -1;
        }
    }

    private final class CeaOutputBuffer extends SubtitleOutputBuffer {
        final /* synthetic */ CeaDecoder this$0;

        private CeaOutputBuffer(CeaDecoder r3) {
            this.this$0 = r3;
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.text.SubtitleOutputBuffer, com.mbridge.msdk.playercommon.exoplayer2.decoder.OutputBuffer
        public final void release() {
            this.this$0.releaseOutputBuffer(this);
        }

        /* synthetic */ CeaOutputBuffer(CeaDecoder r3, AnonymousClass1 r4) {
            this(r3);
        }
    }

    public CeaDecoder() {
        this.availableInputBuffers = new ArrayDeque();
        int r3 = 0;
        int r4 = 0;
    L3:
        AnonymousClass1 r5 = null;
        if (r4 >= 10) goto L6;
        this.availableInputBuffers.add(new CeaInputBuffer(r5));
        r4 = r4 + 1;
        goto L3
    L6:
        this.availableOutputBuffers = new ArrayDeque();
    L8:
        if (r3 >= 2) goto L10;
        this.availableOutputBuffers.add(new CeaOutputBuffer(this, r5));
        r3 = r3 + 1;
        goto L8
    L10:
        this.queuedInputBuffers = new PriorityQueue();
    }

    private void releaseInputBuffer(CeaInputBuffer r3) {
        r3.clear();
        this.availableInputBuffers.add(r3);
    }

    protected abstract Subtitle createSubtitle();

    protected abstract void decode(SubtitleInputBuffer r3);

    @Override // com.mbridge.msdk.playercommon.exoplayer2.decoder.Decoder
    public /* bridge */ /* synthetic */ SubtitleInputBuffer dequeueInputBuffer() throws Exception {
        return dequeueInputBuffer();
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.decoder.Decoder
    public /* bridge */ /* synthetic */ SubtitleOutputBuffer dequeueOutputBuffer() throws Exception {
        return dequeueOutputBuffer();
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.decoder.Decoder
    public void flush() {
        this.queuedInputBufferCount = 0;
        this.playbackPositionUs = 0;
    L4:
        if (this.queuedInputBuffers.isEmpty() == true) goto L6;
        releaseInputBuffer(this.queuedInputBuffers.poll());
        goto L4
    L6:
        CeaInputBuffer r3 = this.dequeuedInputBuffer;
        if (r3 == null) goto L11;
        releaseInputBuffer(r3);
        this.dequeuedInputBuffer = null;
        return;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.decoder.Decoder
    public abstract String getName();

    protected abstract boolean isNewSubtitleDataAvailable();

    @Override // com.mbridge.msdk.playercommon.exoplayer2.decoder.Decoder
    public /* bridge */ /* synthetic */ void queueInputBuffer(SubtitleInputBuffer r3) throws Exception {
        queueInputBuffer(r3);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.decoder.Decoder
    public void release() {
    }

    protected void releaseOutputBuffer(SubtitleOutputBuffer r3) {
        r3.clear();
        this.availableOutputBuffers.add(r3);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.text.SubtitleDecoder
    public void setPositionUs(long r3) {
        this.playbackPositionUs = r3;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.mbridge.msdk.playercommon.exoplayer2.decoder.Decoder
    public SubtitleInputBuffer dequeueInputBuffer() throws SubtitleDecoderException {
        if (this.dequeuedInputBuffer != null) goto L5;
        boolean r3 = true;
    L6:
        Assertions.checkState(r3);
        if (this.availableInputBuffers.isEmpty() == false) goto L10;
        return null;
    L10:
        CeaInputBuffer r4 = this.availableInputBuffers.pollFirst();
        this.dequeuedInputBuffer = r4;
        return r4;
    L5:
        r3 = false;
        goto L6
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.mbridge.msdk.playercommon.exoplayer2.decoder.Decoder
    public SubtitleOutputBuffer dequeueOutputBuffer() throws SubtitleDecoderException {
        if (this.availableOutputBuffers.isEmpty() == false) goto L6;
        return null;
    L6:
        if (this.queuedInputBuffers.isEmpty() == true) goto L20;
        if (this.queuedInputBuffers.peek().timeUs > this.playbackPositionUs) goto L20;
        CeaInputBuffer r3 = this.queuedInputBuffers.poll();
        if (r3.isEndOfStream() == true) goto L11;
        decode(r3);
        if (isNewSubtitleDataAvailable() == false) goto L19;
        Subtitle r6 = createSubtitle();
        if (r3.isDecodeOnly() == true) goto L19;
        SubtitleOutputBuffer r4 = this.availableOutputBuffers.pollFirst();
        r4.setContent(r3.timeUs, r6, Long.MAX_VALUE);
        releaseInputBuffer(r3);
        return r4;
    L19:
        releaseInputBuffer(r3);
        goto L6
    L11:
        SubtitleOutputBuffer r5 = this.availableOutputBuffers.pollFirst();
        r5.addFlag(4);
        releaseInputBuffer(r3);
        return r5;
    L20:
        return null;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    public void queueInputBuffer(SubtitleInputBuffer r5) throws SubtitleDecoderException {
        if (r5 != this.dequeuedInputBuffer) goto L5;
        boolean r3 = true;
    L6:
        Assertions.checkArgument(r3);
        if (r5.isDecodeOnly() == false) goto L9;
        releaseInputBuffer(this.dequeuedInputBuffer);
    L10:
        this.dequeuedInputBuffer = null;
        return;
    L9:
        CeaInputBuffer r6 = this.dequeuedInputBuffer;
        long r4 = this.queuedInputBufferCount;
        this.queuedInputBufferCount = 1 + r4;
        CeaInputBuffer.access$202(r6, r4);
        this.queuedInputBuffers.add(this.dequeuedInputBuffer);
        goto L10
    L5:
        r3 = false;
        goto L6
    }
}
