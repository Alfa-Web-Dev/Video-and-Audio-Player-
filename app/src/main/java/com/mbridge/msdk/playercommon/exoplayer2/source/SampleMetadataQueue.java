package com.mbridge.msdk.playercommon.exoplayer2.source;

import com.mbridge.msdk.playercommon.exoplayer2.Format;
import com.mbridge.msdk.playercommon.exoplayer2.FormatHolder;
import com.mbridge.msdk.playercommon.exoplayer2.decoder.DecoderInputBuffer;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.TrackOutput;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;

/* JADX INFO: loaded from: classes5.dex */
final class SampleMetadataQueue {
    private static final int SAMPLE_CAPACITY_INCREMENT = 1000;
    private int absoluteFirstIndex;
    private int capacity;
    private TrackOutput.CryptoData[] cryptoDatas;
    private int[] flags;
    private Format[] formats;
    private long largestDiscardedTimestampUs;
    private long largestQueuedTimestampUs;
    private int length;
    private long[] offsets;
    private int readPosition;
    private int relativeFirstIndex;
    private int[] sizes;
    private int[] sourceIds;
    private long[] timesUs;
    private Format upstreamFormat;
    private boolean upstreamFormatRequired;
    private boolean upstreamKeyframeRequired;
    private int upstreamSourceId;

    public static final class SampleExtrasHolder {
        public TrackOutput.CryptoData cryptoData;
        public long offset;
        public int size;

        public SampleExtrasHolder() {
        }
    }

    public SampleMetadataQueue() {
        this.capacity = 1000;
        this.sourceIds = new int[1000];
        this.offsets = new long[1000];
        this.timesUs = new long[1000];
        this.flags = new int[1000];
        this.sizes = new int[1000];
        this.cryptoDatas = new TrackOutput.CryptoData[1000];
        this.formats = new Format[1000];
        this.largestDiscardedTimestampUs = Long.MIN_VALUE;
        this.largestQueuedTimestampUs = Long.MIN_VALUE;
        this.upstreamFormatRequired = true;
        this.upstreamKeyframeRequired = true;
    }

    private long discardSamples(int r5) {
        this.largestDiscardedTimestampUs = Math.max(this.largestDiscardedTimestampUs, getLargestTimestamp(r5));
        int r3 = this.length - r5;
        this.length = r3;
        this.absoluteFirstIndex += r5;
        int r4 = this.relativeFirstIndex + r5;
        this.relativeFirstIndex = r4;
        int r6 = this.capacity;
        if (r4 < r6) goto L5;
        this.relativeFirstIndex = r4 - r6;
    L5:
        int r7 = this.readPosition - r5;
        this.readPosition = r7;
        if (r7 >= 0) goto L8;
        this.readPosition = 0;
    L8:
        if (r3 != 0) goto L16;
        int r8 = this.relativeFirstIndex;
        if (r8 == 0) goto L13;
        r6 = r8;
    L13:
        int r9 = r6 - 1;
        return this.offsets[r9] + ((long) this.sizes[r9]);
    L16:
        return this.offsets[this.relativeFirstIndex];
    }

    private int findSampleBefore(int r7, int r8, long r9, boolean r11) {
        int r3 = -1;
        int r4 = 0;
    L3:
        if (r4 >= r8) goto L14;
        if (this.timesUs[r7] > r9) goto L14;
        if (r11 == true) goto L8;
    L9:
        r3 = r4;
    L10:
        r7 = r7 + 1;
        if (r7 != this.capacity) goto L13;
        r7 = 0;
    L13:
        r4 = r4 + 1;
        goto L3
    L8:
        if ((this.flags[r7] & 1) == 0) goto L10;
    L14:
        return r3;
    }

    private long getLargestTimestamp(int r8) {
        long r3 = Long.MIN_VALUE;
        if (r8 != 0) goto L5;
        return Long.MIN_VALUE;
    L5:
        int r4 = getRelativeIndex(r8 - 1);
        int r5 = 0;
    L6:
        if (r5 >= r8) goto L14;
        r3 = Math.max(r3, this.timesUs[r4]);
        if ((this.flags[r4] & 1) != 0) goto L9;
        r4 = r4 - 1;
        if (r4 != (-1)) goto L13;
        r4 = this.capacity - 1;
    L13:
        r5 = r5 + 1;
        goto L6
    L9:
        return r3;
    L14:
        return r3;
    }

    private int getRelativeIndex(int r3) {
        int r4 = this.relativeFirstIndex + r3;
        int r5 = this.capacity;
        if (r4 >= r5) goto L6;
        return r4;
    L6:
        return r4 - r5;
    }

    public synchronized int advanceTo(long r9, boolean r11, boolean r12) {
        monitor-enter(this);
        int r3 = getRelativeIndex(this.readPosition);     // Catch: Throwable -> L22
        if (hasNextSample() == false) goto L24;
        if (r9 < this.timesUs[r3]) goto L24;
        if (r9 <= this.largestQueuedTimestampUs) goto L11;
        if (r12 == false) goto L24;
    L11:
        int r10 = findSampleBefore(r3, this.length - this.readPosition, r9, r11);     // Catch: Throwable -> L20
        if (r10 != (-1)) goto L17;
        monitor-exit(this);
        return -1;
    L17:
        this.readPosition += r10;     // Catch: Throwable -> L20
        monitor-exit(this);
        return r10;
    L24:
        monitor-exit(this);
        return -1;
    L20:
        th = th;
    L21:
        Throwable r13 = th;
        monitor-exit(this);     // Catch: Throwable -> L20
        throw r13;
    L22:
        th = th;
        goto L21
    }

    public synchronized int advanceToEnd() {
        monitor-enter(this);
        int r3 = this.length;     // Catch: Throwable -> L6
        int r4 = r3 - this.readPosition;     // Catch: Throwable -> L6
        this.readPosition = r3;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r4;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized boolean attemptSplice(long r8) {
        monitor-enter(this);
        boolean r3 = false;
        if (this.length != 0) goto L15;
        if (r8 <= this.largestDiscardedTimestampUs) goto L9;
        r3 = true;
    L9:
        monitor-exit(this);
        return r3;
    L15:
        if (Math.max(this.largestDiscardedTimestampUs, getLargestTimestamp(this.readPosition)) < r8) goto L18;
        monitor-exit(this);
        return false;
    L18:
        int r4 = this.length;     // Catch: Throwable -> L11
        int r5 = getRelativeIndex(r4 - 1);     // Catch: Throwable -> L11
    L20:
        if (r4 <= this.readPosition) goto L26;
        if (this.timesUs[r5] < r8) goto L26;
        r4 = r4 - 1;     // Catch: Throwable -> L11
        r5 = r5 - 1;     // Catch: Throwable -> L11
        if (r5 != (-1)) goto L20;
        r5 = this.capacity - 1;     // Catch: Throwable -> L11
    L26:
        discardUpstreamSamples(this.absoluteFirstIndex + r4);     // Catch: Throwable -> L11
        monitor-exit(this);
        return true;
    L11:
        th = move-exception;
        throw th;
    }

    public synchronized void commitSample(long r6, int r8, long r9, int r11, TrackOutput.CryptoData r12) {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L5:
        if (this.upstreamKeyframeRequired == true) goto L7;
    L13:
        Assertions.checkState(!this.upstreamFormatRequired);     // Catch: Throwable -> L11
        commitSampleTimestamp(r6);     // Catch: Throwable -> L11
        int r3 = getRelativeIndex(this.length);     // Catch: Throwable -> L11
        this.timesUs[r3] = r6;     // Catch: Throwable -> L11
        long[] r7 = this.offsets;     // Catch: Throwable -> L11
        r7[r3] = r9;     // Catch: Throwable -> L11
        this.sizes[r3] = r11;     // Catch: Throwable -> L11
        this.flags[r3] = r8;     // Catch: Throwable -> L11
        this.cryptoDatas[r3] = r12;     // Catch: Throwable -> L11
        this.formats[r3] = this.upstreamFormat;     // Catch: Throwable -> L11
        this.sourceIds[r3] = this.upstreamSourceId;     // Catch: Throwable -> L11
        int r10 = this.length + 1;     // Catch: Throwable -> L11
        this.length = r10;     // Catch: Throwable -> L11
        int r13 = this.capacity;     // Catch: Throwable -> L11
        if (r10 != r13) goto L16;
        int r14 = r13 + 1000;     // Catch: Throwable -> L11
        int[] r15 = new int[r14];     // Catch: Throwable -> L11
        long[] r16 = new long[r14];     // Catch: Throwable -> L11
        long[] r17 = new long[r14];     // Catch: Throwable -> L11
        int[] r18 = new int[r14];     // Catch: Throwable -> L11
        int[] r4 = new int[r14];     // Catch: Throwable -> L11
        TrackOutput.CryptoData[] r5 = new TrackOutput.CryptoData[r14];     // Catch: Throwable -> L11
        Format[] r19 = new Format[r14];     // Catch: Throwable -> L11
        int r20 = this.relativeFirstIndex;     // Catch: Throwable -> L11
        int r21 = r13 - r20;     // Catch: Throwable -> L11
        System.arraycopy(r7, r20, r16, 0, r21);     // Catch: Throwable -> L11
        System.arraycopy(this.timesUs, this.relativeFirstIndex, r17, 0, r21);     // Catch: Throwable -> L11
        System.arraycopy(this.flags, this.relativeFirstIndex, r18, 0, r21);     // Catch: Throwable -> L11
        System.arraycopy(this.sizes, this.relativeFirstIndex, r4, 0, r21);     // Catch: Throwable -> L11
        System.arraycopy(this.cryptoDatas, this.relativeFirstIndex, r5, 0, r21);     // Catch: Throwable -> L11
        System.arraycopy(this.formats, this.relativeFirstIndex, r19, 0, r21);     // Catch: Throwable -> L11
        System.arraycopy(this.sourceIds, this.relativeFirstIndex, r15, 0, r21);     // Catch: Throwable -> L11
        int r22 = this.relativeFirstIndex;     // Catch: Throwable -> L11
        System.arraycopy(this.offsets, 0, r16, r21, r22);     // Catch: Throwable -> L11
        System.arraycopy(this.timesUs, 0, r17, r21, r22);     // Catch: Throwable -> L11
        System.arraycopy(this.flags, 0, r18, r21, r22);     // Catch: Throwable -> L11
        System.arraycopy(this.sizes, 0, r4, r21, r22);     // Catch: Throwable -> L11
        System.arraycopy(this.cryptoDatas, 0, r5, r21, r22);     // Catch: Throwable -> L11
        System.arraycopy(this.formats, 0, r19, r21, r22);     // Catch: Throwable -> L11
        System.arraycopy(this.sourceIds, 0, r15, r21, r22);     // Catch: Throwable -> L11
        this.offsets = r16;     // Catch: Throwable -> L11
        this.timesUs = r17;     // Catch: Throwable -> L11
        this.flags = r18;     // Catch: Throwable -> L11
        this.sizes = r4;     // Catch: Throwable -> L11
        this.cryptoDatas = r5;     // Catch: Throwable -> L11
        this.formats = r19;     // Catch: Throwable -> L11
        this.sourceIds = r15;     // Catch: Throwable -> L11
        this.relativeFirstIndex = 0;     // Catch: Throwable -> L11
        this.length = this.capacity;     // Catch: Throwable -> L11
        this.capacity = r14;     // Catch: Throwable -> L11
    L16:
        monitor-exit(this);
        return;
    L7:
        if ((r8 & 1) != 0) goto L10;
        monitor-exit(this);
        return;
    L10:
        this.upstreamKeyframeRequired = false;     // Catch: Throwable -> L11
        goto L13
    }

    public synchronized void commitSampleTimestamp(long r3) {
        monitor-enter(this);
        this.largestQueuedTimestampUs = Math.max(this.largestQueuedTimestampUs, r3);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized long discardTo(long r11, boolean r13, boolean r14) {
        monitor-enter(this);
        int r3 = this.length;     // Catch: Throwable -> L26
        if (r3 == 0) goto L28;
        long[] r4 = this.timesUs;     // Catch: Throwable -> L26
        int r5 = this.relativeFirstIndex;     // Catch: Throwable -> L26
        if (r11 < r4[r5]) goto L28;
        if (r14 == false) goto L16;
        int r15 = this.readPosition;     // Catch: Throwable -> L14
        if (r15 == r3) goto L16;
        r3 = r15 + 1;
    L14:
        th = move-exception;
        Throwable r12 = th;
    L30:
        monitor-exit(this);     // Catch: Throwable -> L24
        throw r12;
    L16:
        int r16 = findSampleBefore(r5, r3, r11, r13);     // Catch: Throwable -> L24
        if (r16 != (-1)) goto L21;
        monitor-exit(this);
        return -1;
    L21:
        long r17 = discardSamples(r16);     // Catch: Throwable -> L24
        monitor-exit(this);
        return r17;
    L28:
        monitor-exit(this);
        return -1;
    L24:
        th = th;
    L25:
        r12 = th;
    L26:
        th = th;
        goto L25
    }

    public synchronized long discardToEnd() {
        monitor-enter(this);
        int r3 = this.length;     // Catch: Throwable -> L11
        if (r3 != 0) goto L8;
        monitor-exit(this);
        return -1;
    L8:
        long r4 = discardSamples(r3);     // Catch: Throwable -> L11
        monitor-exit(this);
        return r4;
    L11:
        th = move-exception;
        throw th;
    }

    public synchronized long discardToRead() {
        monitor-enter(this);
        int r3 = this.readPosition;     // Catch: Throwable -> L11
        if (r3 != 0) goto L8;
        monitor-exit(this);
        return -1;
    L8:
        long r4 = discardSamples(r3);     // Catch: Throwable -> L11
        monitor-exit(this);
        return r4;
    L11:
        th = move-exception;
        throw th;
    }

    public long discardUpstreamSamples(int r6) {
        int r3 = getWriteIndex() - r6;
        if (r3 >= 0) goto L5;
    L7:
        boolean r4 = false;
    L8:
        Assertions.checkArgument(r4);
        int r5 = this.length - r3;
        this.length = r5;
        this.largestQueuedTimestampUs = Math.max(this.largestDiscardedTimestampUs, getLargestTimestamp(r5));
        int r7 = this.length;
        if (r7 != 0) goto L12;
        return 0;
    L12:
        int r8 = getRelativeIndex(r7 - 1);
        return this.offsets[r8] + ((long) this.sizes[r8]);
    L5:
        if (r3 > (this.length - this.readPosition)) goto L7;
        r4 = true;
        goto L8
    }

    public synchronized boolean format(Format r4) {
        monitor-enter(this);
        if (r4 != null) goto L10;
        this.upstreamFormatRequired = true;     // Catch: Throwable -> L8
        monitor-exit(this);
        return false;
    L10:
        this.upstreamFormatRequired = false;     // Catch: Throwable -> L8
        if (Util.areEqual(r4, this.upstreamFormat) == false) goto L14;
        monitor-exit(this);
        return false;
    L14:
        this.upstreamFormat = r4;     // Catch: Throwable -> L8
        monitor-exit(this);
        return true;
    L8:
        th = move-exception;
        throw th;
    }

    public int getFirstIndex() {
        return this.absoluteFirstIndex;
    }

    public synchronized long getFirstTimestampUs() {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (this.length != 0) goto L6;
        long r3 = Long.MIN_VALUE;
    L8:
        monitor-exit(this);
        return r3;
    L6:
        r3 = this.timesUs[this.relativeFirstIndex];     // Catch: Throwable -> L10
        goto L8
    }

    public synchronized long getLargestQueuedTimestampUs() {
        monitor-enter(this);
        long r3 = this.largestQueuedTimestampUs;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    public int getReadIndex() {
        return this.absoluteFirstIndex + this.readPosition;
    }

    public synchronized Format getUpstreamFormat() {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.upstreamFormatRequired == false) goto L6;
        Format r3 = null;
    L7:
        monitor-exit(this);
        return r3;
    L6:
        r3 = this.upstreamFormat;     // Catch: Throwable -> L9
        goto L7
    }

    public int getWriteIndex() {
        return this.absoluteFirstIndex + this.length;
    }

    public synchronized boolean hasNextSample() {
        monitor-enter(this);
        if (this.readPosition == this.length) goto L6;
        boolean r3 = true;
    L7:
        monitor-exit(this);
        return r3;
    L6:
        r3 = false;
    L9:
        th = move-exception;
        throw th;
    }

    public int peekSourceId() {
        int r3 = getRelativeIndex(this.readPosition);
        if (hasNextSample() == false) goto L7;
        return this.sourceIds[r3];
    L7:
        return this.upstreamSourceId;
    }

    public synchronized int read(FormatHolder r5, DecoderInputBuffer r6, boolean r7, boolean r8, Format r9, SampleExtrasHolder r10) {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (hasNextSample() == true) goto L20;
        if (r8 == false) goto L11;
        r6.setFlags(4);     // Catch: Throwable -> L9
        monitor-exit(this);
        return -4;
    L11:
        Format r11 = this.upstreamFormat;     // Catch: Throwable -> L9
        if (r11 == null) goto L18;
        if (r7 == true) goto L15;
        if (r11 == r9) goto L18;
    L15:
        r5.format = r11;     // Catch: Throwable -> L9
        monitor-exit(this);
        return -5;
    L18:
        monitor-exit(this);
        return -3;
    L20:
        int r12 = getRelativeIndex(this.readPosition);     // Catch: Throwable -> L9
        if (r7 == false) goto L23;
    L32:
        r5.format = this.formats[r12];     // Catch: Throwable -> L9
        monitor-exit(this);
        return -5;
    L23:
        if (this.formats[r12] != r9) goto L32;
        if (r6.isFlagsOnly() == false) goto L29;
        monitor-exit(this);
        return -3;
    L29:
        r6.timeUs = this.timesUs[r12];     // Catch: Throwable -> L9
        r6.setFlags(this.flags[r12]);     // Catch: Throwable -> L9
        r10.size = this.sizes[r12];     // Catch: Throwable -> L9
        r10.offset = this.offsets[r12];     // Catch: Throwable -> L9
        r10.cryptoData = this.cryptoDatas[r12];     // Catch: Throwable -> L9
        this.readPosition++;     // Catch: Throwable -> L9
        monitor-exit(this);
        return -4;
    }

    public void reset(boolean r4) {
        this.length = 0;
        this.absoluteFirstIndex = 0;
        this.relativeFirstIndex = 0;
        this.readPosition = 0;
        this.upstreamKeyframeRequired = true;
        this.largestDiscardedTimestampUs = Long.MIN_VALUE;
        this.largestQueuedTimestampUs = Long.MIN_VALUE;
        if (r4 == false) goto L6;
        this.upstreamFormat = null;
        this.upstreamFormatRequired = true;
        return;
    }

    public synchronized void rewind() {
        monitor-enter(this);
        this.readPosition = 0;     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public synchronized boolean setReadPosition(int r3) {
        monitor-enter(this);
        int r4 = this.absoluteFirstIndex;     // Catch: Throwable -> L11
        if (r4 <= r3) goto L6;
    L13:
        monitor-exit(this);
        return false;
    L6:
        if (r3 > (this.length + r4)) goto L13;
        this.readPosition = r3 - r4;     // Catch: Throwable -> L11
        monitor-exit(this);
        return true;
    L11:
        th = move-exception;
        throw th;
    }

    public void sourceId(int r3) {
        this.upstreamSourceId = r3;
    }
}
