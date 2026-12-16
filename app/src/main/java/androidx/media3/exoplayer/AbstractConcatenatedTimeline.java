package androidx.media3.exoplayer;

import android.util.Pair;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.exoplayer.source.ShuffleOrder;
import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public abstract class AbstractConcatenatedTimeline extends Timeline {
    private final int childCount;
    private final boolean isAtomic;
    private final ShuffleOrder shuffleOrder;

    public AbstractConcatenatedTimeline(boolean r3, ShuffleOrder r4) {
        this.isAtomic = r3;
        this.shuffleOrder = r4;
        this.childCount = r4.getLength();
    }

    public static Object getChildPeriodUidFromConcatenatedUid(Object r3) {
        return ((Pair) r3).second;
    }

    public static Object getChildTimelineUidFromConcatenatedUid(Object r3) {
        return ((Pair) r3).first;
    }

    public static Object getConcatenatedUid(Object r3, Object r4) {
        return Pair.create(r3, r4);
    }

    private int getNextChildIndex(int r3, boolean r4) {
        if (r4 == false) goto L6;
        return this.shuffleOrder.getNextIndex(r3);
    L6:
        if (r3 < (this.childCount - 1)) goto L8;
        return -1;
    L8:
        return r3 + 1;
    }

    private int getPreviousChildIndex(int r3, boolean r4) {
        if (r4 == true) goto L4;
        if (r3 > 0) goto L7;
        return -1;
    L7:
        return r3 - 1;
    L4:
        return this.shuffleOrder.getPreviousIndex(r3);
    }

    protected abstract int getChildIndexByChildUid(Object r3);

    protected abstract int getChildIndexByPeriodIndex(int r3);

    protected abstract int getChildIndexByWindowIndex(int r3);

    protected abstract Object getChildUidByChildIndex(int r3);

    protected abstract int getFirstPeriodIndexByChildIndex(int r3);

    @Override // androidx.media3.common.Timeline
    public int getFirstWindowIndex(boolean r4) {
        if (this.childCount != 0) goto L5;
        return -1;
    L5:
        int r3 = 0;
        if (this.isAtomic == false) goto L8;
        r4 = false;
    L8:
        if (r4 == false) goto L11;
        r3 = this.shuffleOrder.getFirstIndex();
    L11:
        if (getTimelineByChildIndex(r3).isEmpty() == false) goto L16;
        r3 = getNextChildIndex(r3, r4);
        if (r3 != (-1)) goto L11;
        return -1;
    L16:
        return getFirstWindowIndexByChildIndex(r3) + getTimelineByChildIndex(r3).getFirstWindowIndex(r4);
    }

    protected abstract int getFirstWindowIndexByChildIndex(int r3);

    @Override // androidx.media3.common.Timeline
    public final int getIndexOfPeriod(Object r4) {
        if ((r4 instanceof Pair) == true) goto L5;
        return -1;
    L5:
        Object r3 = getChildTimelineUidFromConcatenatedUid(r4);
        Object r5 = getChildPeriodUidFromConcatenatedUid(r4);
        int r6 = getChildIndexByChildUid(r3);
        if (r6 != (-1)) goto L8;
        return -1;
    L8:
        int r7 = getTimelineByChildIndex(r6).getIndexOfPeriod(r5);
        if (r7 != (-1)) goto L12;
        return -1;
    L12:
        return getFirstPeriodIndexByChildIndex(r6) + r7;
    }

    @Override // androidx.media3.common.Timeline
    public int getLastWindowIndex(boolean r4) {
        int r3 = this.childCount;
        if (r3 != 0) goto L6;
        return -1;
    L6:
        if (this.isAtomic == false) goto L8;
        r4 = false;
    L8:
        if (r4 == false) goto L10;
        int r5 = this.shuffleOrder.getLastIndex();
    L12:
        if (getTimelineByChildIndex(r5).isEmpty() == false) goto L17;
        r5 = getPreviousChildIndex(r5, r4);
        if (r5 != (-1)) goto L12;
        return -1;
    L17:
        return getFirstWindowIndexByChildIndex(r5) + getTimelineByChildIndex(r5).getLastWindowIndex(r4);
    L10:
        r5 = r3 - 1;
        goto L12
    }

    @Override // androidx.media3.common.Timeline
    public int getNextWindowIndex(int r6, int r7, boolean r8) {
        int r3 = 0;
        if (this.isAtomic == true) goto L5;
    L8:
        int r4 = getChildIndexByWindowIndex(r6);
        int r5 = getFirstWindowIndexByChildIndex(r4);
        Timeline r9 = getTimelineByChildIndex(r4);
        int r10 = r6 - r5;
        if (r7 == 2) goto L12;
        r3 = r7;
    L12:
        int r11 = r9.getNextWindowIndex(r10, r3, r8);
        if (r11 != (-1)) goto L15;
        int r12 = getNextChildIndex(r4, r8);
    L17:
        if (r12 == (-1)) goto L21;
        if (getTimelineByChildIndex(r12).isEmpty() == false) goto L21;
        r12 = getNextChildIndex(r12, r8);
    L21:
        if (r12 != (-1)) goto L23;
        if (r7 == 2) goto L26;
        return -1;
    L26:
        return getFirstWindowIndex(r8);
    L23:
        return getFirstWindowIndexByChildIndex(r12) + getTimelineByChildIndex(r12).getFirstWindowIndex(r8);
    L15:
        return r5 + r11;
    L5:
        if (r7 != 1) goto L7;
        r7 = 2;
    L7:
        r8 = false;
        goto L8
    }

    @Override // androidx.media3.common.Timeline
    public final Timeline.Period getPeriod(int r5, Timeline.Period r6, boolean r7) {
        int r3 = getChildIndexByPeriodIndex(r5);
        int r4 = getFirstWindowIndexByChildIndex(r3);
        getTimelineByChildIndex(r3).getPeriod(r5 - getFirstPeriodIndexByChildIndex(r3), r6, r7);
        r6.windowIndex += r4;
        if (r7 == false) goto L5;
        r6.uid = getConcatenatedUid(getChildUidByChildIndex(r3), Preconditions.t(r6.uid));
    L5:
        return r6;
    }

    @Override // androidx.media3.common.Timeline
    public final Timeline.Period getPeriodByUid(Object r4, Timeline.Period r5) {
        Object r3 = getChildTimelineUidFromConcatenatedUid(r4);
        Object r6 = getChildPeriodUidFromConcatenatedUid(r4);
        int r7 = getChildIndexByChildUid(r3);
        int r8 = getFirstWindowIndexByChildIndex(r7);
        getTimelineByChildIndex(r7).getPeriodByUid(r6, r5);
        r5.windowIndex += r8;
        r5.uid = r4;
        return r5;
    }

    @Override // androidx.media3.common.Timeline
    public int getPreviousWindowIndex(int r6, int r7, boolean r8) {
        int r3 = 0;
        if (this.isAtomic == true) goto L5;
    L8:
        int r4 = getChildIndexByWindowIndex(r6);
        int r5 = getFirstWindowIndexByChildIndex(r4);
        Timeline r9 = getTimelineByChildIndex(r4);
        int r10 = r6 - r5;
        if (r7 == 2) goto L12;
        r3 = r7;
    L12:
        int r11 = r9.getPreviousWindowIndex(r10, r3, r8);
        if (r11 != (-1)) goto L15;
        int r12 = getPreviousChildIndex(r4, r8);
    L17:
        if (r12 == (-1)) goto L21;
        if (getTimelineByChildIndex(r12).isEmpty() == false) goto L21;
        r12 = getPreviousChildIndex(r12, r8);
    L21:
        if (r12 != (-1)) goto L23;
        if (r7 == 2) goto L26;
        return -1;
    L26:
        return getLastWindowIndex(r8);
    L23:
        return getFirstWindowIndexByChildIndex(r12) + getTimelineByChildIndex(r12).getLastWindowIndex(r8);
    L15:
        return r5 + r11;
    L5:
        if (r7 != 1) goto L7;
        r7 = 2;
    L7:
        r8 = false;
        goto L8
    }

    protected abstract Timeline getTimelineByChildIndex(int r3);

    @Override // androidx.media3.common.Timeline
    public final Object getUidOfPeriod(int r4) {
        int r3 = getChildIndexByPeriodIndex(r4);
        int r5 = getFirstPeriodIndexByChildIndex(r3);
        Object r6 = getTimelineByChildIndex(r3).getUidOfPeriod(r4 - r5);
        return getConcatenatedUid(getChildUidByChildIndex(r3), r6);
    }

    @Override // androidx.media3.common.Timeline
    public final Timeline.Window getWindow(int r5, Timeline.Window r6, long r7) {
        int r3 = getChildIndexByWindowIndex(r5);
        int r4 = getFirstWindowIndexByChildIndex(r3);
        int r8 = getFirstPeriodIndexByChildIndex(r3);
        getTimelineByChildIndex(r3).getWindow(r5 - r4, r6, r7);
        Object r9 = getChildUidByChildIndex(r3);
        if (Timeline.Window.SINGLE_WINDOW_UID.equals(r6.uid) == true) goto L6;
        r9 = getConcatenatedUid(r9, r6.uid);
    L6:
        r6.uid = r9;
        r6.firstPeriodIndex += r8;
        r6.lastPeriodIndex += r8;
        return r6;
    }
}
