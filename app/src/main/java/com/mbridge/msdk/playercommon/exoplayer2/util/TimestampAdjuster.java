package com.mbridge.msdk.playercommon.exoplayer2.util;

import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes5.dex */
public final class TimestampAdjuster {
    public static final long DO_NOT_OFFSET = Long.MAX_VALUE;
    private static final long MAX_PTS_PLUS_ONE = 8589934592L;
    private long firstSampleTimestampUs;
    private volatile long lastSampleTimestampUs;
    private long timestampOffsetUs;

    public TimestampAdjuster(long r3) {
        this.lastSampleTimestampUs = -9223372036854775807L;
        setFirstSampleTimestampUs(r3);
    }

    public static long ptsToUs(long r3) {
        return (r3 * 1000000) / 90000;
    }

    public static long usToPts(long r3) {
        return (r3 * 90000) / 1000000;
    }

    public long adjustSampleTimestamp(long r5) {
        if (r5 != (-9223372036854775807L)) goto L6;
        return -9223372036854775807L;
    L6:
        if (this.lastSampleTimestampUs == (-9223372036854775807L)) goto L8;
        this.lastSampleTimestampUs = r5;
    L15:
        return r5 + this.timestampOffsetUs;
    L8:
        long r3 = this.firstSampleTimestampUs;
        if (r3 == Long.MAX_VALUE) goto L11;
        this.timestampOffsetUs = r3 - r5;
    L11:
        monitor-enter(this);
        this.lastSampleTimestampUs = r5;     // Catch: Throwable -> L16
        notifyAll();     // Catch: Throwable -> L16
        monitor-exit(this);     // Catch: Throwable -> L16
    L16:
        th = move-exception;
        throw th;
    }

    public long adjustTsTimestamp(long r9) {
        if (r9 != (-9223372036854775807L)) goto L6;
        return -9223372036854775807L;
    L6:
        if (this.lastSampleTimestampUs == (-9223372036854775807L)) goto L11;
        long r3 = usToPts(this.lastSampleTimestampUs);
        long r4 = (IjkMediaMeta.AV_CH_WIDE_RIGHT + r3) / 8589934592L;
        long r6 = ((r4 - 1) * 8589934592L) + r9;
        r9 = r9 + (r4 * 8589934592L);
        if (Math.abs(r6 - r3) >= Math.abs(r9 - r3)) goto L11;
        r9 = r6;
    L11:
        return adjustSampleTimestamp(ptsToUs(r9));
    }

    public long getFirstSampleTimestampUs() {
        return this.firstSampleTimestampUs;
    }

    public long getLastAdjustedTimestampUs() {
        if (this.lastSampleTimestampUs != (-9223372036854775807L)) goto L5;
        long r3 = this.firstSampleTimestampUs;
        if (r3 == Long.MAX_VALUE) goto L9;
        return r3;
    L9:
        return -9223372036854775807L;
    L5:
        return this.lastSampleTimestampUs + this.timestampOffsetUs;
    }

    public long getTimestampOffsetUs() {
        if (this.firstSampleTimestampUs != Long.MAX_VALUE) goto L7;
        return 0;
    L7:
        if (this.lastSampleTimestampUs != (-9223372036854775807L)) goto L10;
        return -9223372036854775807L;
    L10:
        return this.timestampOffsetUs;
    }

    public void reset() {
        this.lastSampleTimestampUs = -9223372036854775807L;
    }

    public synchronized void setFirstSampleTimestampUs(long r5) {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (this.lastSampleTimestampUs != (-9223372036854775807L)) goto L6;
        boolean r3 = true;
    L7:
        Assertions.checkState(r3);     // Catch: Throwable -> L10
        this.firstSampleTimestampUs = r5;     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L6:
        r3 = false;
        goto L7
    }

    public synchronized void waitUntilInitialized() throws InterruptedException {
        monitor-enter(this);
    L13:
    L7:
        th = move-exception;
        throw th;
    L4:
        if (this.lastSampleTimestampUs != (-9223372036854775807L)) goto L9;
        wait();     // Catch: Throwable -> L7
        goto L13
    L9:
        monitor-exit(this);
    }
}
