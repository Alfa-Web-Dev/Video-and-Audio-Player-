package com.mbridge.msdk.playercommon.exoplayer2.source;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.Timeline;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;

/* JADX INFO: loaded from: classes5.dex */
public final class SinglePeriodTimeline extends Timeline {
    private static final Object UID = null;
    private final boolean isDynamic;
    private final boolean isSeekable;
    private final long periodDurationUs;
    private final long presentationStartTimeMs;

    @Nullable
    private final Object tag;
    private final long windowDefaultStartPositionUs;
    private final long windowDurationUs;
    private final long windowPositionInPeriodUs;
    private final long windowStartTimeMs;

    static {
        UID = new Object();
    }

    public SinglePeriodTimeline(long r7, boolean r9, boolean r10) {
        this(r7, r9, r10, null);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.Timeline
    public int getIndexOfPeriod(Object r3) {
        if (UID.equals(r3) == false) goto L6;
        return 0;
    L6:
        return -1;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.Timeline
    public Timeline.Period getPeriod(int r9, Timeline.Period r10, boolean r11) {
        Assertions.checkIndex(r9, 0, 1);
        if (r11 == false) goto L6;
        Object r12 = UID;
    L5:
        Object r3 = r12;
        return r10.set(null, r3, 0, this.periodDurationUs, -this.windowPositionInPeriodUs);
    L6:
        r12 = null;
        goto L5
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.Timeline
    public int getPeriodCount() {
        return 1;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.Timeline
    public Timeline.Window getWindow(int r19, Timeline.Window r20, boolean r21, long r22) {
        Assertions.checkIndex(r19, 0, 1);
        if (r21 == false) goto L6;
        Object r3 = this.tag;
    L5:
        Object r4 = r3;
        long r5 = this.windowDefaultStartPositionUs;
        boolean r9 = this.isDynamic;
        if (r9 == true) goto L10;
    L17:
        long r10 = r5;
    L19:
        return r20.set(r4, this.presentationStartTimeMs, this.windowStartTimeMs, this.isSeekable, r9, r10, this.windowDurationUs, 0, 0, this.windowPositionInPeriodUs);
    L10:
        if (r22 == 0) goto L17;
        long r6 = this.windowDurationUs;
        if (r6 == (-9223372036854775807L)) goto L16;
        r5 = r5 + r22;
        if (r5 <= r6) goto L17;
    L16:
        r10 = -9223372036854775807L;
        goto L19
    L6:
        r3 = null;
        goto L5
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.Timeline
    public int getWindowCount() {
        return 1;
    }

    public SinglePeriodTimeline(long r13, boolean r15, boolean r16, @Nullable Object r17) {
        this(r13, r13, 0, 0, r15, r16, r17);
    }

    public SinglePeriodTimeline(long r17, long r19, long r21, long r23, boolean r25, boolean r26, @Nullable Object r27) {
        this(-9223372036854775807L, -9223372036854775807L, r17, r19, r21, r23, r25, r26, r27);
    }

    public SinglePeriodTimeline(long r3, long r4, long r5, long r7, long r9, long r11, boolean r13, boolean r14, @Nullable Object r15) {
        this.presentationStartTimeMs = r3;
        this.windowStartTimeMs = r4;
        this.periodDurationUs = r5;
        this.windowDurationUs = r7;
        this.windowPositionInPeriodUs = r9;
        this.windowDefaultStartPositionUs = r11;
        this.isSeekable = r13;
        this.isDynamic = r14;
        this.tag = r15;
    }
}
