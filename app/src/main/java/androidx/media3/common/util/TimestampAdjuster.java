package androidx.media3.common.util;

import androidx.annotation.GuardedBy;
import com.google.common.base.Preconditions;
import java.util.concurrent.TimeoutException;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class TimestampAdjuster {
    private static final long MAX_PTS_PLUS_ONE = 8589934592L;
    public static final long MODE_NO_OFFSET = Long.MAX_VALUE;
    public static final long MODE_SHARED = 9223372036854775806L;

    @GuardedBy("this")
    private long firstSampleTimestampUs;

    @GuardedBy("this")
    private long lastUnadjustedTimestampUs;
    private final ThreadLocal<Long> nextSampleTimestampUs;

    @GuardedBy("this")
    private long timestampOffsetUs;

    public TimestampAdjuster(long r3) {
        this.nextSampleTimestampUs = new ThreadLocal();
        reset(r3);
    }

    public static long ptsToUs(long r6) {
        return Util.scaleLargeTimestamp(r6, 1000000, 90000);
    }

    public static long usToNonWrappedPts(long r6) {
        return Util.scaleLargeTimestamp(r6, 90000, 1000000);
    }

    public static long usToWrappedPts(long r3) {
        return usToNonWrappedPts(r3) % 8589934592L;
    }

    public synchronized long adjustSampleTimestamp(long r5) {
        monitor-enter(this);
        if (r5 != (-9223372036854775807L)) goto L21;
        monitor-exit(this);
        return -9223372036854775807L;
    L21:
    L12:
        th = move-exception;
        throw th;
    L8:
        if (isInitialized() == true) goto L15;
        long r3 = this.firstSampleTimestampUs;     // Catch: Throwable -> L12
        if (r3 != MODE_SHARED) goto L14;
        r3 = ((Long) Preconditions.t(this.nextSampleTimestampUs.get())).longValue();     // Catch: Throwable -> L12
    L14:
        this.timestampOffsetUs = r3 - r5;     // Catch: Throwable -> L12
        notifyAll();     // Catch: Throwable -> L12
    L15:
        this.lastUnadjustedTimestampUs = r5;     // Catch: Throwable -> L12
        long r6 = r5 + this.timestampOffsetUs;
        monitor-exit(this);
        return r6;
    }

    public synchronized long adjustTsTimestamp(long r9) {
        monitor-enter(this);
        if (r9 != (-9223372036854775807L)) goto L19;
        monitor-exit(this);
        return -9223372036854775807L;
    L19:
        long r3 = this.lastUnadjustedTimestampUs;     // Catch: Throwable -> L12
        if (r3 == (-9223372036854775807L)) goto L14;
        long r4 = usToNonWrappedPts(r3);     // Catch: Throwable -> L12
        long r5 = (IjkMediaMeta.AV_CH_WIDE_RIGHT + r4) / 8589934592L;     // Catch: Throwable -> L12
        long r6 = ((r5 - 1) * 8589934592L) + r9;     // Catch: Throwable -> L12
        r9 = r9 + (r5 * 8589934592L);     // Catch: Throwable -> L12
        if (Math.abs(r6 - r4) >= Math.abs(r9 - r4)) goto L14;
        r9 = r6;
    L14:
        long r10 = adjustSampleTimestamp(ptsToUs(r9));     // Catch: Throwable -> L12
        monitor-exit(this);
        return r10;
    L12:
        th = move-exception;
        throw th;
    }

    public synchronized long adjustTsTimestampGreaterThanPreviousTimestamp(long r11) {
        monitor-enter(this);
        if (r11 != (-9223372036854775807L)) goto L19;
        monitor-exit(this);
        return -9223372036854775807L;
    L19:
        long r3 = this.lastUnadjustedTimestampUs;     // Catch: Throwable -> L12
        if (r3 == (-9223372036854775807L)) goto L14;
        long r4 = usToNonWrappedPts(r3);     // Catch: Throwable -> L12
        long r5 = r4 / 8589934592L;     // Catch: Throwable -> L12
        long r6 = (r5 * 8589934592L) + r11;     // Catch: Throwable -> L12
        r11 = r11 + ((r5 + 1) * 8589934592L);     // Catch: Throwable -> L12
        if (r6 < r4) goto L14;
        r11 = r6;
    L14:
        long r12 = adjustSampleTimestamp(ptsToUs(r11));     // Catch: Throwable -> L12
        monitor-exit(this);
        return r12;
    L12:
        th = move-exception;
        throw th;
    }

    public synchronized long getFirstSampleTimestampUs() {
        monitor-enter(this);
        long r3 = this.firstSampleTimestampUs;     // Catch: Throwable -> L11
        if (r3 != Long.MAX_VALUE) goto L7;
    L8:
        r3 = -9223372036854775807L;
    L9:
        monitor-exit(this);
        return r3;
    L7:
        if (r3 != MODE_SHARED) goto L9;
    L11:
        th = move-exception;
        throw th;
    }

    public synchronized long getLastAdjustedTimestampUs() {
        monitor-enter(this);
        long r3 = this.lastUnadjustedTimestampUs;     // Catch: Throwable -> L6
        if (r3 == (-9223372036854775807L)) goto L8;
        long r4 = r3 + this.timestampOffsetUs;     // Catch: Throwable -> L6
    L9:
        monitor-exit(this);
        return r4;
    L8:
        r4 = getFirstSampleTimestampUs();     // Catch: Throwable -> L6
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized long getTimestampOffsetUs() {
        monitor-enter(this);
        long r3 = this.timestampOffsetUs;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    public synchronized boolean isInitialized() {
        monitor-enter(this);
        if (this.timestampOffsetUs == (-9223372036854775807L)) goto L7;
        boolean r3 = true;
    L8:
        monitor-exit(this);
        return r3;
    L7:
        r3 = false;
    L10:
        th = move-exception;
        throw th;
    }

    public synchronized void reset(long r3) {
        monitor-enter(this);
        this.firstSampleTimestampUs = r3;     // Catch: Throwable -> L10
        if (r3 != Long.MAX_VALUE) goto L6;
        long r4 = 0;
    L7:
        this.timestampOffsetUs = r4;     // Catch: Throwable -> L10
        this.lastUnadjustedTimestampUs = -9223372036854775807L;     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L6:
        r4 = -9223372036854775807L;
    L10:
        th = move-exception;
        throw th;
    }

    public synchronized void sharedInitializeOrWait(boolean r10, long r11, long r13) throws InterruptedException, TimeoutException {
        monitor-enter(this);
    L13:
        th = move-exception;
        throw th;
    L4:
        if (this.firstSampleTimestampUs != MODE_SHARED) goto L6;
        boolean r3 = true;
    L7:
        Preconditions.z(r3);     // Catch: Throwable -> L13
        if (isInitialized() == false) goto L11;
        monitor-exit(this);
        return;
    L11:
        if (r10 == false) goto L15;
        this.nextSampleTimestampUs.set(Long.valueOf(r11));     // Catch: Throwable -> L13
    L33:
        monitor-exit(this);
        return;
    L15:
        long r5 = 0;
        long r4 = r13;
    L17:
        if (isInitialized() == true) goto L33;
        if (r13 == 0) goto L20;
        if (r4 <= 0) goto L24;
        boolean r12 = true;
    L25:
        Preconditions.z(r12);     // Catch: Throwable -> L13
        long r7 = android.os.SystemClock.elapsedRealtime();     // Catch: Throwable -> L13
        wait(r4);     // Catch: Throwable -> L13
        r5 = r5 + (android.os.SystemClock.elapsedRealtime() - r7);     // Catch: Throwable -> L13
        if (r5 >= r13) goto L28;
    L32:
        r4 = r13 - r5;
        goto L17
    L28:
        if (isInitialized() == true) goto L32;
        throw new TimeoutException("TimestampAdjuster failed to initialize in " + r13 + " milliseconds");     // Catch: Throwable -> L13
    L24:
        r12 = false;
        goto L25
    L20:
        wait();     // Catch: Throwable -> L13
        goto L17
    L6:
        r3 = false;
        goto L7
    }
}
