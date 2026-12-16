package com.mbridge.msdk.playercommon.exoplayer2;

import com.mbridge.msdk.playercommon.exoplayer2.source.MediaSource;

/* JADX INFO: loaded from: classes5.dex */
final class MediaPeriodInfo {
    public final long contentPositionUs;
    public final long durationUs;
    public final long endPositionUs;
    public final MediaSource.MediaPeriodId id;
    public final boolean isFinal;
    public final boolean isLastInTimelinePeriod;
    public final long startPositionUs;

    MediaPeriodInfo(MediaSource.MediaPeriodId r3, long r4, long r5, long r6, long r8, boolean r10, boolean r11) {
        this.id = r3;
        this.startPositionUs = r4;
        this.endPositionUs = r5;
        this.contentPositionUs = r6;
        this.durationUs = r8;
        this.isLastInTimelinePeriod = r10;
        this.isFinal = r11;
    }

    public MediaPeriodInfo copyWithPeriodIndex(int r13) {
        return new MediaPeriodInfo(this.id.copyWithPeriodIndex(r13), this.startPositionUs, this.endPositionUs, this.contentPositionUs, this.durationUs, this.isLastInTimelinePeriod, this.isFinal);
    }

    public MediaPeriodInfo copyWithStartPositionUs(long r13) {
        return new MediaPeriodInfo(this.id, r13, this.endPositionUs, this.contentPositionUs, this.durationUs, this.isLastInTimelinePeriod, this.isFinal);
    }
}
