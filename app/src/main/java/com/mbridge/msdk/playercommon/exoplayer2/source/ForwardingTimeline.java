package com.mbridge.msdk.playercommon.exoplayer2.source;

import com.mbridge.msdk.playercommon.exoplayer2.Timeline;

/* JADX INFO: loaded from: classes5.dex */
public abstract class ForwardingTimeline extends Timeline {
    protected final Timeline timeline;

    public ForwardingTimeline(Timeline r3) {
        this.timeline = r3;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.Timeline
    public int getFirstWindowIndex(boolean r3) {
        return this.timeline.getFirstWindowIndex(r3);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.Timeline
    public int getIndexOfPeriod(Object r3) {
        return this.timeline.getIndexOfPeriod(r3);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.Timeline
    public int getLastWindowIndex(boolean r3) {
        return this.timeline.getLastWindowIndex(r3);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.Timeline
    public int getNextWindowIndex(int r3, int r4, boolean r5) {
        return this.timeline.getNextWindowIndex(r3, r4, r5);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.Timeline
    public Timeline.Period getPeriod(int r3, Timeline.Period r4, boolean r5) {
        return this.timeline.getPeriod(r3, r4, r5);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.Timeline
    public int getPeriodCount() {
        return this.timeline.getPeriodCount();
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.Timeline
    public int getPreviousWindowIndex(int r3, int r4, boolean r5) {
        return this.timeline.getPreviousWindowIndex(r3, r4, r5);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.Timeline
    public Timeline.Window getWindow(int r7, Timeline.Window r8, boolean r9, long r10) {
        return this.timeline.getWindow(r7, r8, r9, r10);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.Timeline
    public int getWindowCount() {
        return this.timeline.getWindowCount();
    }
}
