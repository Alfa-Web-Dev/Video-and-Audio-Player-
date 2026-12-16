package com.mbridge.msdk.playercommon.exoplayer2;

import android.util.Pair;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.source.ads.AdPlaybackState;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;

/* JADX INFO: loaded from: classes5.dex */
public abstract class Timeline {
    public static final Timeline EMPTY = null;

    public static final class Period {
        private AdPlaybackState adPlaybackState;
        public long durationUs;
        public Object id;
        private long positionInWindowUs;
        public Object uid;
        public int windowIndex;

        public Period() {
        }

        public int getAdCountInAdGroup(int r3) {
            return this.adPlaybackState.adGroups[r3].count;
        }

        public long getAdDurationUs(int r3, int r4) {
            AdPlaybackState.AdGroup r5 = this.adPlaybackState.adGroups[r3];
            if (r5.count != (-1)) goto L5;
            return -9223372036854775807L;
        L5:
            return r5.durationsUs[r4];
        }

        public int getAdGroupCount() {
            return this.adPlaybackState.adGroupCount;
        }

        public int getAdGroupIndexAfterPositionUs(long r3) {
            return this.adPlaybackState.getAdGroupIndexAfterPositionUs(r3);
        }

        public int getAdGroupIndexForPositionUs(long r3) {
            return this.adPlaybackState.getAdGroupIndexForPositionUs(r3);
        }

        public long getAdGroupTimeUs(int r4) {
            return this.adPlaybackState.adGroupTimesUs[r4];
        }

        public long getAdResumePositionUs() {
            return this.adPlaybackState.adResumePositionUs;
        }

        public long getDurationMs() {
            return C.usToMs(this.durationUs);
        }

        public long getDurationUs() {
            return this.durationUs;
        }

        public int getFirstAdIndexToPlay(int r3) {
            return this.adPlaybackState.adGroups[r3].getFirstAdIndexToPlay();
        }

        public int getNextAdIndexToPlay(int r3, int r4) {
            return this.adPlaybackState.adGroups[r3].getNextAdIndexToPlay(r4);
        }

        public long getPositionInWindowMs() {
            return C.usToMs(this.positionInWindowUs);
        }

        public long getPositionInWindowUs() {
            return this.positionInWindowUs;
        }

        public boolean hasPlayedAdGroup(int r3) {
            return !this.adPlaybackState.adGroups[r3].hasUnplayedAds();
        }

        public boolean isAdAvailable(int r3, int r4) {
            AdPlaybackState.AdGroup r5 = this.adPlaybackState.adGroups[r3];
            if (r5.count != (-1)) goto L5;
            return false;
        L5:
            if (r5.states[r4] == 0) goto L10;
            return true;
        L10:
            return false;
        }

        public Period set(Object r10, Object r11, int r12, long r13, long r15) {
            return set(r10, r11, r12, r13, r15, AdPlaybackState.NONE);
        }

        public Period set(Object r3, Object r4, int r5, long r6, long r7, AdPlaybackState r8) {
            this.id = r3;
            this.uid = r4;
            this.windowIndex = r5;
            this.durationUs = r6;
            this.positionInWindowUs = r7;
            this.adPlaybackState = r8;
            return this;
        }
    }

    public static final class Window {
        public long defaultPositionUs;
        public long durationUs;
        public int firstPeriodIndex;
        public boolean isDynamic;
        public boolean isSeekable;
        public int lastPeriodIndex;
        public long positionInFirstPeriodUs;
        public long presentationStartTimeMs;

        @Nullable
        public Object tag;
        public long windowStartTimeMs;

        public Window() {
        }

        public long getDefaultPositionMs() {
            return C.usToMs(this.defaultPositionUs);
        }

        public long getDefaultPositionUs() {
            return this.defaultPositionUs;
        }

        public long getDurationMs() {
            return C.usToMs(this.durationUs);
        }

        public long getDurationUs() {
            return this.durationUs;
        }

        public long getPositionInFirstPeriodMs() {
            return C.usToMs(this.positionInFirstPeriodUs);
        }

        public long getPositionInFirstPeriodUs() {
            return this.positionInFirstPeriodUs;
        }

        public Window set(@Nullable Object r3, long r4, long r5, boolean r6, boolean r7, long r8, long r10, int r12, int r13, long r14) {
            this.tag = r3;
            this.presentationStartTimeMs = r4;
            this.windowStartTimeMs = r5;
            this.isSeekable = r6;
            this.isDynamic = r7;
            this.defaultPositionUs = r8;
            this.durationUs = r10;
            this.firstPeriodIndex = r12;
            this.lastPeriodIndex = r13;
            this.positionInFirstPeriodUs = r14;
            return this;
        }
    }

    static {
        EMPTY = new AnonymousClass1();
    }

    public Timeline() {
    }

    public int getFirstWindowIndex(boolean r3) {
        if (isEmpty() == false) goto L6;
        return -1;
    L6:
        return 0;
    }

    public abstract int getIndexOfPeriod(Object r3);

    public int getLastWindowIndex(boolean r3) {
        if (isEmpty() == false) goto L7;
        return -1;
    L7:
        return getWindowCount() - 1;
    }

    public final int getNextPeriodIndex(int r3, Period r4, Window r5, int r6, boolean r7) {
        int r8 = getPeriod(r3, r4).windowIndex;
        if (getWindow(r8, r5).lastPeriodIndex != r3) goto L10;
        int r9 = getNextWindowIndex(r8, r6, r7);
        if (r9 != (-1)) goto L8;
        return -1;
    L8:
        return getWindow(r9, r5).firstPeriodIndex;
    L10:
        return r3 + 1;
    }

    public int getNextWindowIndex(int r3, int r4, boolean r5) {
        if (r4 == 0) goto L17;
        if (r4 != 1) goto L6;
        return r3;
    L6:
        if (r4 != 2) goto L14;
        if (r3 != getLastWindowIndex(r5)) goto L12;
        return getFirstWindowIndex(r5);
    L12:
        return r3 + 1;
    L14:
        throw new IllegalStateException();
    L17:
        if (r3 != getLastWindowIndex(r5)) goto L21;
        return -1;
    L21:
        return r3 + 1;
    }

    public final Period getPeriod(int r3, Period r4) {
        return getPeriod(r3, r4, false);
    }

    public abstract Period getPeriod(int r3, Period r4, boolean r5);

    public abstract int getPeriodCount();

    public final Pair<Integer, Long> getPeriodPosition(Window r9, Period r10, int r11, long r12) {
        return getPeriodPosition(r9, r10, r11, r12, 0);
    }

    public int getPreviousWindowIndex(int r3, int r4, boolean r5) {
        if (r4 == 0) goto L17;
        if (r4 != 1) goto L6;
        return r3;
    L6:
        if (r4 != 2) goto L14;
        if (r3 != getFirstWindowIndex(r5)) goto L12;
        return getLastWindowIndex(r5);
    L12:
        return r3 - 1;
    L14:
        throw new IllegalStateException();
    L17:
        if (r3 != getFirstWindowIndex(r5)) goto L21;
        return -1;
    L21:
        return r3 - 1;
    }

    public final Window getWindow(int r3, Window r4) {
        return getWindow(r3, r4, false);
    }

    public abstract Window getWindow(int r3, Window r4, boolean r5, long r6);

    public abstract int getWindowCount();

    public final boolean isEmpty() {
        if (getWindowCount() != 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean isLastPeriod(int r3, Period r4, Window r5, int r6, boolean r7) {
        if (getNextPeriodIndex(r3, r4, r5, r6, r7) != (-1)) goto L6;
        return true;
    L6:
        return false;
    }

    public final Pair<Integer, Long> getPeriodPosition(Window r9, Period r10, int r11, long r12, long r14) {
        Assertions.checkIndex(r11, 0, getWindowCount());
        getWindow(r11, r9, false, r14);
        if (r12 != (-9223372036854775807L)) goto L8;
        r12 = r9.getDefaultPositionUs();
        if (r12 != (-9223372036854775807L)) goto L8;
        return null;
    L8:
        int r13 = r9.firstPeriodIndex;
        long r3 = r9.getPositionInFirstPeriodUs() + r12;
        long r15 = getPeriod(r13, r10).getDurationUs();
    L10:
        if (r15 == (-9223372036854775807L)) goto L17;
        if (r3 < r15) goto L17;
        if (r13 >= r9.lastPeriodIndex) goto L17;
        r3 = r3 - r15;
        r13 = r13 + 1;
        r15 = getPeriod(r13, r10).getDurationUs();
    L17:
        return Pair.create(Integer.valueOf(r13), Long.valueOf(r3));
    }

    public final Window getWindow(int r7, Window r8, boolean r9) {
        return getWindow(r7, r8, r9, 0);
    }
}
