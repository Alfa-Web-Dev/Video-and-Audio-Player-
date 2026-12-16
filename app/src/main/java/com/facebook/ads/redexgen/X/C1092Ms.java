package com.facebook.ads.redexgen.X;

import androidx.media3.common.util.TimestampAdjuster;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ms, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1092Ms {
    public long A00;
    public long A01;
    public long A02;
    public final ThreadLocal<Long> A03;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public final synchronized long A06(long r12) {
        monitor-enter(this);
        if (r12 != (-9223372036854775807L)) goto L20;
        monitor-exit(this);
        return -9223372036854775807L;
    L20:
    L17:
        th = move-exception;
        throw th;
    L8:
        if (this.A01 == (-9223372036854775807L)) goto L14;
        long r9 = A01(this.A01);     // Catch: Throwable -> L17
        long r3 = (IjkMediaMeta.AV_CH_WIDE_RIGHT + r9) / IjkMediaMeta.AV_CH_SURROUND_DIRECT_LEFT;     // Catch: Throwable -> L17
        long r5 = ((r3 - 1) * IjkMediaMeta.AV_CH_SURROUND_DIRECT_LEFT) + r12;     // Catch: Throwable -> L17
        long r7 = (IjkMediaMeta.AV_CH_SURROUND_DIRECT_LEFT * r3) + r12;     // Catch: Throwable -> L17
        if (Math.abs(r5 - r9) < Math.abs(r7 - r9)) goto L13;
        r5 = r7;
    L13:
        r12 = r5;
    L14:
        long r4 = A05(A00(r12));     // Catch: Throwable -> L17
        monitor-exit(this);
        return r4;
    }

    public C1092Ms(long r3) {
        this.A03 = new ThreadLocal();
        A07(r3);
    }

    public static long A00(long r4) {
        return (1000000 * r4) / 90000;
    }

    public static long A01(long r4) {
        return (90000 * r4) / 1000000;
    }

    public final synchronized long A02() {
        monitor-enter(this);
    L12:
        th = move-exception;
        throw th;
    L4:
        if (this.A00 != Long.MAX_VALUE) goto L6;
    L9:
        long r3 = -9223372036854775807L;
    L10:
        monitor-exit(this);
        return r3;
    L6:
        if (this.A00 == TimestampAdjuster.MODE_SHARED) goto L9;
        r3 = this.A00;     // Catch: Throwable -> L12
        goto L10
    }

    public final synchronized long A03() {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.A01 == (-9223372036854775807L)) goto L6;
        long r3 = this.A01 + this.A02;     // Catch: Throwable -> L9
    L7:
        monitor-exit(this);
        return r3;
    L6:
        r3 = A02();     // Catch: Throwable -> L9
        goto L7
    }

    public final synchronized long A04() {
        monitor-enter(this);
        long r3 = this.A02;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized long A05(long r6) {
        monitor-enter(this);
        if (r6 != (-9223372036854775807L)) goto L21;
        monitor-exit(this);
        return -9223372036854775807L;
    L21:
    L18:
        th = move-exception;
        throw th;
    L8:
        if (this.A02 == (-9223372036854775807L)) goto L10;
    L13:
        this.A01 = r6;     // Catch: Throwable -> L18
        long r3 = this.A02 + r6;
        monitor-exit(this);
        return r3;
    L10:
        if (this.A00 != TimestampAdjuster.MODE_SHARED) goto L14;
        long desiredSampleTimestampUs = ((Long) AbstractC1062Ln.A01(this.A03.get())).longValue();     // Catch: Throwable -> L18
    L12:
        this.A02 = desiredSampleTimestampUs - r6;     // Catch: Throwable -> L18
        notifyAll();     // Catch: Throwable -> L18
        goto L13
    L14:
        desiredSampleTimestampUs = this.A00;     // Catch: Throwable -> L18
        goto L12
    }

    public final synchronized void A07(long r7) {
        monitor-enter(this);
        this.A00 = r7;     // Catch: Throwable -> L10
        if (r7 != Long.MAX_VALUE) goto L6;
        long r3 = 0;
    L7:
        this.A02 = r3;     // Catch: Throwable -> L10
        this.A01 = -9223372036854775807L;     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L6:
        r3 = -9223372036854775807L;
    L10:
        th = move-exception;
        throw th;
    }
}
