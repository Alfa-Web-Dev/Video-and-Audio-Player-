package androidx.media3.exoplayer.source;

import androidx.annotation.Nullable;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public abstract class ForwardingTimeline extends Timeline {
    protected final Timeline timeline;

    public ForwardingTimeline(Timeline r3) {
        this.timeline = r3;
    }

    @Override // androidx.media3.common.Timeline
    public final boolean equals(@Nullable Object r3) {
        return super.equals(r3);
    }

    @Override // androidx.media3.common.Timeline
    public int getFirstWindowIndex(boolean r3) {
        return this.timeline.getFirstWindowIndex(r3);
    }

    @Override // androidx.media3.common.Timeline
    public int getIndexOfPeriod(Object r3) {
        return this.timeline.getIndexOfPeriod(r3);
    }

    @Override // androidx.media3.common.Timeline
    public int getLastWindowIndex(boolean r3) {
        return this.timeline.getLastWindowIndex(r3);
    }

    @Override // androidx.media3.common.Timeline
    public int getNextWindowIndex(int r3, int r4, boolean r5) {
        return this.timeline.getNextWindowIndex(r3, r4, r5);
    }

    @Override // androidx.media3.common.Timeline
    public Timeline.Period getPeriod(int r3, Timeline.Period r4, boolean r5) {
        return this.timeline.getPeriod(r3, r4, r5);
    }

    @Override // androidx.media3.common.Timeline
    public final Timeline.Period getPeriodByUid(Object r3, Timeline.Period r4) {
        return super.getPeriodByUid(r3, r4);
    }

    @Override // androidx.media3.common.Timeline
    public int getPeriodCount() {
        return this.timeline.getPeriodCount();
    }

    @Override // androidx.media3.common.Timeline
    public int getPreviousWindowIndex(int r3, int r4, boolean r5) {
        return this.timeline.getPreviousWindowIndex(r3, r4, r5);
    }

    @Override // androidx.media3.common.Timeline
    public Object getUidOfPeriod(int r3) {
        return this.timeline.getUidOfPeriod(r3);
    }

    @Override // androidx.media3.common.Timeline
    public Timeline.Window getWindow(int r3, Timeline.Window r4, long r5) {
        return this.timeline.getWindow(r3, r4, r5);
    }

    @Override // androidx.media3.common.Timeline
    public int getWindowCount() {
        return this.timeline.getWindowCount();
    }

    @Override // androidx.media3.common.Timeline
    public final int hashCode() {
        return super.hashCode();
    }
}
