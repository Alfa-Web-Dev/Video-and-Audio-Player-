package com.mbridge.msdk.playercommon.exoplayer2.source.ads;

import com.mbridge.msdk.playercommon.exoplayer2.Timeline;
import com.mbridge.msdk.playercommon.exoplayer2.source.ForwardingTimeline;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;

/* JADX INFO: loaded from: classes5.dex */
final class SinglePeriodAdTimeline extends ForwardingTimeline {
    private final AdPlaybackState adPlaybackState;

    public SinglePeriodAdTimeline(Timeline r4, AdPlaybackState r5) {
        super(r4);
        boolean r3 = false;
        if (r4.getPeriodCount() != 1) goto L5;
        boolean r6 = true;
    L6:
        Assertions.checkState(r6);
        if (r4.getWindowCount() != 1) goto L9;
        r3 = true;
    L9:
        Assertions.checkState(r3);
        this.adPlaybackState = r5;
        return;
    L5:
        r6 = false;
        goto L6
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.source.ForwardingTimeline, com.mbridge.msdk.playercommon.exoplayer2.Timeline
    public Timeline.Period getPeriod(int r11, Timeline.Period r12, boolean r13) {
        this.timeline.getPeriod(r11, r12, r13);
        r12.set(r12.id, r12.uid, r12.windowIndex, r12.durationUs, r12.getPositionInWindowUs(), this.adPlaybackState);
        return r12;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.source.ForwardingTimeline, com.mbridge.msdk.playercommon.exoplayer2.Timeline
    public Timeline.Window getWindow(int r3, Timeline.Window r4, boolean r5, long r6) {
        Timeline.Window r7 = super.getWindow(r3, r4, r5, r6);
        if (r7.durationUs != (-9223372036854775807L)) goto L5;
        r7.durationUs = this.adPlaybackState.contentDurationUs;
    L5:
        return r7;
    }
}
