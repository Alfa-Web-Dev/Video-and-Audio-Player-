package androidx.media3.common;

import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.util.Pair;
import androidx.annotation.Nullable;
import androidx.media3.common.util.BundleCollectionUtil;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.InlineMe;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Timeline {
    public static final Timeline EMPTY = null;
    private static final String FIELD_PERIODS = null;
    private static final String FIELD_SHUFFLED_WINDOW_INDICES = null;
    private static final String FIELD_WINDOWS = null;

    public static final class Period {
        private static final String FIELD_AD_PLAYBACK_STATE = null;
        private static final String FIELD_DURATION_US = null;
        private static final String FIELD_PLACEHOLDER = null;
        private static final String FIELD_POSITION_IN_WINDOW_US = null;
        private static final String FIELD_WINDOW_INDEX = null;

        @UnstableApi
        public AdPlaybackState adPlaybackState;

        @UnstableApi
        public long durationUs;

        @Nullable
        public Object id;
        public boolean isPlaceholder;

        @UnstableApi
        public long positionInWindowUs;

        @Nullable
        public Object uid;
        public int windowIndex;

        static {
            FIELD_WINDOW_INDEX = Util.intToStringMaxRadix(0);
            FIELD_DURATION_US = Util.intToStringMaxRadix(1);
            FIELD_POSITION_IN_WINDOW_US = Util.intToStringMaxRadix(2);
            FIELD_PLACEHOLDER = Util.intToStringMaxRadix(3);
            FIELD_AD_PLAYBACK_STATE = Util.intToStringMaxRadix(4);
        }

        public Period() {
            this.adPlaybackState = AdPlaybackState.NONE;
        }

        @UnstableApi
        public static Period fromBundle(Bundle r12) {
            int r5 = r12.getInt(FIELD_WINDOW_INDEX, 0);
            long r6 = r12.getLong(FIELD_DURATION_US, -9223372036854775807L);
            long r8 = r12.getLong(FIELD_POSITION_IN_WINDOW_US, 0);
            boolean r11 = r12.getBoolean(FIELD_PLACEHOLDER, false);
            Bundle r13 = r12.getBundle(FIELD_AD_PLAYBACK_STATE);
            if (r13 == null) goto L6;
            AdPlaybackState r14 = AdPlaybackState.fromBundle(r13);
        L5:
            AdPlaybackState r10 = r14;
            Period r3 = new Period();
            r3.set(null, null, r5, r6, r8, r10, r11);
            return r3;
        L6:
            r14 = AdPlaybackState.NONE;
            goto L5
        }

        public boolean equals(@Nullable Object r7) {
            if (this != r7) goto L6;
            return true;
        L6:
            if (r7 != null) goto L8;
        L25:
            return false;
        L8:
            if (Period.class.equals(r7.getClass()) == false) goto L25;
            Period r8 = (Period) r7;
            if (Objects.equals(this.id, r8.id) == false) goto L25;
            if (Objects.equals(this.uid, r8.uid) == false) goto L25;
            if (this.windowIndex != r8.windowIndex) goto L25;
            if (this.durationUs != r8.durationUs) goto L25;
            if (this.positionInWindowUs != r8.positionInWindowUs) goto L25;
            if (this.isPlaceholder != r8.isPlaceholder) goto L25;
            if (Objects.equals(this.adPlaybackState, r8.adPlaybackState) == false) goto L25;
            return true;
        }

        public int getAdCountInAdGroup(int r3) {
            return this.adPlaybackState.getAdGroup(r3).count;
        }

        public long getAdDurationUs(int r3, int r4) {
            AdPlaybackState.AdGroup r5 = this.adPlaybackState.getAdGroup(r3);
            if (r5.count != (-1)) goto L5;
            return -9223372036854775807L;
        L5:
            return r5.durationsUs[r4];
        }

        public int getAdGroupCount() {
            return this.adPlaybackState.adGroupCount;
        }

        public int getAdGroupIndexAfterPositionUs(long r4) {
            return this.adPlaybackState.getAdGroupIndexAfterPositionUs(r4, this.durationUs);
        }

        public int getAdGroupIndexForPositionUs(long r4) {
            return this.adPlaybackState.getAdGroupIndexForPositionUs(r4, this.durationUs);
        }

        public long getAdGroupTimeUs(int r3) {
            return this.adPlaybackState.getAdGroup(r3).timeUs;
        }

        public long getAdResumePositionUs() {
            return this.adPlaybackState.adResumePositionUs;
        }

        @UnstableApi
        public int getAdState(int r3, int r4) {
            AdPlaybackState.AdGroup r5 = this.adPlaybackState.getAdGroup(r3);
            if (r5.count != (-1)) goto L5;
            return 0;
        L5:
            return r5.states[r4];
        }

        @Nullable
        public Object getAdsId() {
            return this.adPlaybackState.adsId;
        }

        @UnstableApi
        public long getContentResumeOffsetUs(int r3) {
            return this.adPlaybackState.getAdGroup(r3).contentResumeOffsetUs;
        }

        public long getDurationMs() {
            return Util.usToMs(this.durationUs);
        }

        public long getDurationUs() {
            return this.durationUs;
        }

        public int getFirstAdIndexToPlay(int r3) {
            return this.adPlaybackState.getAdGroup(r3).getFirstAdIndexToPlay();
        }

        public int getNextAdIndexToPlay(int r3, int r4) {
            return this.adPlaybackState.getAdGroup(r3).getNextAdIndexToPlay(r4);
        }

        public long getPositionInWindowMs() {
            return Util.usToMs(this.positionInWindowUs);
        }

        public long getPositionInWindowUs() {
            return this.positionInWindowUs;
        }

        public int getRemovedAdGroupCount() {
            return this.adPlaybackState.removedAdGroupCount;
        }

        public boolean hasPlayedAdGroup(int r3) {
            return !this.adPlaybackState.getAdGroup(r3).hasUnplayedAds();
        }

        public int hashCode() {
            Object r3 = this.id;
            int r4 = 0;
            if (r3 != null) goto L5;
            int r5 = 0;
        L6:
            int r6 = (Sdk.SDKError.Reason.AD_RESPONSE_TIMED_OUT_VALUE + r5) * 31;
            Object r7 = this.uid;
            if (r7 == null) goto L10;
            r4 = r7.hashCode();
        L10:
            int r8 = (((r6 + r4) * 31) + this.windowIndex) * 31;
            long r9 = this.durationUs;
            int r10 = (r8 + ((int) (r9 ^ (r9 >>> 32)))) * 31;
            long r11 = this.positionInWindowUs;
            return ((((r10 + ((int) (r11 ^ (r11 >>> 32)))) * 31) + (this.isPlaceholder ? 1 : 0)) * 31) + this.adPlaybackState.hashCode();
        L5:
            r5 = r3.hashCode();
            goto L6
        }

        @UnstableApi
        public boolean isLivePostrollPlaceholder(int r3) {
            if (r3 == (getAdGroupCount() - 1)) goto L5;
            return false;
        L5:
            if (this.adPlaybackState.isLivePostrollPlaceholder(r3) == false) goto L9;
            return true;
        L9:
            return false;
        }

        @UnstableApi
        public boolean isServerSideInsertedAdGroup(int r3) {
            return this.adPlaybackState.getAdGroup(r3).isServerSideInserted;
        }

        @CanIgnoreReturnValue
        @UnstableApi
        public Period set(@Nullable Object r11, @Nullable Object r12, int r13, long r14, long r16) {
            return set(r11, r12, r13, r14, r16, AdPlaybackState.NONE, false);
        }

        @UnstableApi
        public Bundle toBundle() {
            Bundle r3 = new Bundle();
            int r4 = this.windowIndex;
            if (r4 == 0) goto L5;
            r3.putInt(FIELD_WINDOW_INDEX, r4);
        L5:
            long r5 = this.durationUs;
            if (r5 == (-9223372036854775807L)) goto L8;
            r3.putLong(FIELD_DURATION_US, r5);
        L8:
            long r6 = this.positionInWindowUs;
            if (r6 == 0) goto L11;
            r3.putLong(FIELD_POSITION_IN_WINDOW_US, r6);
        L11:
            boolean r7 = this.isPlaceholder;
            if (r7 == false) goto L15;
            r3.putBoolean(FIELD_PLACEHOLDER, r7);
        L15:
            if (this.adPlaybackState.equals(AdPlaybackState.NONE) == true) goto L17;
            r3.putBundle(FIELD_AD_PLAYBACK_STATE, this.adPlaybackState.toBundle());
        L17:
            return r3;
        }

        @CanIgnoreReturnValue
        @UnstableApi
        public Period set(@Nullable Object r3, @Nullable Object r4, int r5, long r6, long r7, AdPlaybackState r8, boolean r9) {
            this.id = r3;
            this.uid = r4;
            this.windowIndex = r5;
            this.durationUs = r6;
            this.positionInWindowUs = r7;
            this.adPlaybackState = r8;
            this.isPlaceholder = r9;
            return this;
        }
    }

    @UnstableApi
    public static final class RemotableTimeline extends Timeline {
        private final ImmutableList<Period> periods;
        private final int[] shuffledWindowIndices;
        private final int[] windowIndicesInShuffled;
        private final ImmutableList<Window> windows;

        public RemotableTimeline(ImmutableList<Window> r4, ImmutableList<Period> r5, int[] r6) {
            int r3 = 0;
            if (r4.size() != r6.length) goto L5;
            boolean r7 = true;
        L6:
            Preconditions.d(r7);
            this.windows = r4;
            this.periods = r5;
            this.shuffledWindowIndices = r6;
            this.windowIndicesInShuffled = new int[r6.length];
        L8:
            if (r3 >= r6.length) goto L10;
            this.windowIndicesInShuffled[r6[r3]] = r3;
            r3 = r3 + 1;
            goto L8
        L10:
            return;
        L5:
            r7 = false;
            goto L6
        }

        @Override // androidx.media3.common.Timeline
        public int getFirstWindowIndex(boolean r3) {
            if (isEmpty() == false) goto L7;
            return -1;
        L7:
            if (r3 == true) goto L9;
            return 0;
        L9:
            return this.shuffledWindowIndices[0];
        }

        @Override // androidx.media3.common.Timeline
        public int getIndexOfPeriod(Object r3) {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.media3.common.Timeline
        public int getLastWindowIndex(boolean r3) {
            if (isEmpty() == false) goto L6;
            return -1;
        L6:
            if (r3 == false) goto L10;
            return this.shuffledWindowIndices[getWindowCount() - 1];
        L10:
            return getWindowCount() - 1;
        }

        @Override // androidx.media3.common.Timeline
        public int getNextWindowIndex(int r3, int r4, boolean r5) {
            if (r4 != 1) goto L6;
            return r3;
        L6:
            if (r3 == getLastWindowIndex(r5)) goto L8;
            if (r5 == false) goto L17;
            return this.shuffledWindowIndices[this.windowIndicesInShuffled[r3] + 1];
        L17:
            return r3 + 1;
        L8:
            if (r4 == 2) goto L10;
            return -1;
        L10:
            return getFirstWindowIndex(r5);
        }

        @Override // androidx.media3.common.Timeline
        public Period getPeriod(int r11, Period r12, boolean r13) {
            Period r14 = this.periods.get(r11);
            r12.set(r14.id, r14.uid, r14.windowIndex, r14.durationUs, r14.positionInWindowUs, r14.adPlaybackState, r14.isPlaceholder);
            return r12;
        }

        @Override // androidx.media3.common.Timeline
        public int getPeriodCount() {
            return this.periods.size();
        }

        @Override // androidx.media3.common.Timeline
        public int getPreviousWindowIndex(int r3, int r4, boolean r5) {
            if (r4 != 1) goto L6;
            return r3;
        L6:
            if (r3 == getFirstWindowIndex(r5)) goto L8;
            if (r5 == false) goto L17;
            return this.shuffledWindowIndices[this.windowIndicesInShuffled[r3] - 1];
        L17:
            return r3 - 1;
        L8:
            if (r4 == 2) goto L10;
            return -1;
        L10:
            return getLastWindowIndex(r5);
        }

        @Override // androidx.media3.common.Timeline
        public Object getUidOfPeriod(int r3) {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.media3.common.Timeline
        public Window getWindow(int r27, Window r28, long r29) {
            Window r3 = this.windows.get(r27);
            r28.set(r3.uid, r3.mediaItem, r3.manifest, r3.presentationStartTimeMs, r3.windowStartTimeMs, r3.elapsedRealtimeEpochOffsetMs, r3.isSeekable, r3.isDynamic, r3.liveConfiguration, r3.defaultPositionUs, r3.durationUs, r3.firstPeriodIndex, r3.lastPeriodIndex, r3.positionInFirstPeriodUs);
            r28.isPlaceholder = r3.isPlaceholder;
            return r28;
        }

        @Override // androidx.media3.common.Timeline
        public int getWindowCount() {
            return this.windows.size();
        }
    }

    public static final class Window {
        private static final Object FAKE_WINDOW_UID = null;
        private static final String FIELD_DEFAULT_POSITION_US = null;
        private static final String FIELD_DURATION_US = null;
        private static final String FIELD_ELAPSED_REALTIME_EPOCH_OFFSET_MS = null;
        private static final String FIELD_FIRST_PERIOD_INDEX = null;
        private static final String FIELD_IS_DYNAMIC = null;
        private static final String FIELD_IS_PLACEHOLDER = null;
        private static final String FIELD_IS_SEEKABLE = null;
        private static final String FIELD_LAST_PERIOD_INDEX = null;
        private static final String FIELD_LIVE_CONFIGURATION = null;
        private static final String FIELD_MEDIA_ITEM = null;
        private static final String FIELD_POSITION_IN_FIRST_PERIOD_US = null;
        private static final String FIELD_PRESENTATION_START_TIME_MS = null;
        private static final String FIELD_WINDOW_START_TIME_MS = null;
        private static final MediaItem PLACEHOLDER_MEDIA_ITEM = null;
        public static final Object SINGLE_WINDOW_UID = null;

        @UnstableApi
        public long defaultPositionUs;

        @UnstableApi
        public long durationUs;
        public long elapsedRealtimeEpochOffsetMs;
        public int firstPeriodIndex;
        public boolean isDynamic;
        public boolean isPlaceholder;
        public boolean isSeekable;
        public int lastPeriodIndex;

        @Nullable
        public MediaItem.LiveConfiguration liveConfiguration;

        @Nullable
        public Object manifest;
        public MediaItem mediaItem;

        @UnstableApi
        public long positionInFirstPeriodUs;
        public long presentationStartTimeMs;

        @Nullable
        @UnstableApi
        @Deprecated
        public Object tag;
        public Object uid;
        public long windowStartTimeMs;

        static {
            SINGLE_WINDOW_UID = new Object();
            FAKE_WINDOW_UID = new Object();
            PLACEHOLDER_MEDIA_ITEM = new MediaItem.Builder().setMediaId("androidx.media3.common.Timeline").setUri(Uri.EMPTY).build();
            FIELD_MEDIA_ITEM = Util.intToStringMaxRadix(1);
            FIELD_PRESENTATION_START_TIME_MS = Util.intToStringMaxRadix(2);
            FIELD_WINDOW_START_TIME_MS = Util.intToStringMaxRadix(3);
            FIELD_ELAPSED_REALTIME_EPOCH_OFFSET_MS = Util.intToStringMaxRadix(4);
            FIELD_IS_SEEKABLE = Util.intToStringMaxRadix(5);
            FIELD_IS_DYNAMIC = Util.intToStringMaxRadix(6);
            FIELD_LIVE_CONFIGURATION = Util.intToStringMaxRadix(7);
            FIELD_IS_PLACEHOLDER = Util.intToStringMaxRadix(8);
            FIELD_DEFAULT_POSITION_US = Util.intToStringMaxRadix(9);
            FIELD_DURATION_US = Util.intToStringMaxRadix(10);
            FIELD_FIRST_PERIOD_INDEX = Util.intToStringMaxRadix(11);
            FIELD_LAST_PERIOD_INDEX = Util.intToStringMaxRadix(12);
            FIELD_POSITION_IN_FIRST_PERIOD_US = Util.intToStringMaxRadix(13);
        }

        public Window() {
            this.uid = SINGLE_WINDOW_UID;
            this.mediaItem = PLACEHOLDER_MEDIA_ITEM;
        }

        @UnstableApi
        public static Window fromBundle(Bundle r26) {
            Bundle r3 = r26.getBundle(FIELD_MEDIA_ITEM);
            if (r3 == null) goto L6;
            MediaItem r4 = MediaItem.fromBundle(r3);
        L5:
            MediaItem r5 = r4;
            long r6 = r26.getLong(FIELD_PRESENTATION_START_TIME_MS, -9223372036854775807L);
            long r8 = r26.getLong(FIELD_WINDOW_START_TIME_MS, -9223372036854775807L);
            long r10 = r26.getLong(FIELD_ELAPSED_REALTIME_EPOCH_OFFSET_MS, -9223372036854775807L);
            boolean r12 = r26.getBoolean(FIELD_IS_SEEKABLE, false);
            boolean r13 = r26.getBoolean(FIELD_IS_DYNAMIC, false);
            Bundle r7 = r26.getBundle(FIELD_LIVE_CONFIGURATION);
            if (r7 == null) goto L11;
            MediaItem.LiveConfiguration r9 = MediaItem.LiveConfiguration.fromBundle(r7);
        L10:
            MediaItem.LiveConfiguration r14 = r9;
            boolean r11 = r26.getBoolean(FIELD_IS_PLACEHOLDER, false);
            long r18 = r26.getLong(FIELD_DEFAULT_POSITION_US, 0);
            long r15 = r26.getLong(FIELD_DURATION_US, -9223372036854775807L);
            int r16 = r26.getInt(FIELD_FIRST_PERIOD_INDEX, 0);
            int r17 = r26.getInt(FIELD_LAST_PERIOD_INDEX, 0);
            long r19 = r26.getLong(FIELD_POSITION_IN_FIRST_PERIOD_US, 0);
            Window r20 = new Window();
            r20.set(FAKE_WINDOW_UID, r5, null, r6, r8, r10, r12, r13, r14, r18, r15, r16, r17, r19);
            r20.isPlaceholder = r11;
            return r20;
        L11:
            r9 = null;
            goto L10
        L6:
            r4 = MediaItem.EMPTY;
            goto L5
        }

        public boolean equals(@Nullable Object r7) {
            if (this != r7) goto L6;
            return true;
        L6:
            if (r7 != null) goto L8;
        L41:
            return false;
        L8:
            if (Window.class.equals(r7.getClass()) == false) goto L41;
            Window r8 = (Window) r7;
            if (Objects.equals(this.uid, r8.uid) == false) goto L41;
            if (Objects.equals(this.mediaItem, r8.mediaItem) == false) goto L41;
            if (Objects.equals(this.manifest, r8.manifest) == false) goto L41;
            if (Objects.equals(this.liveConfiguration, r8.liveConfiguration) == false) goto L41;
            if (this.presentationStartTimeMs != r8.presentationStartTimeMs) goto L41;
            if (this.windowStartTimeMs != r8.windowStartTimeMs) goto L41;
            if (this.elapsedRealtimeEpochOffsetMs != r8.elapsedRealtimeEpochOffsetMs) goto L41;
            if (this.isSeekable != r8.isSeekable) goto L41;
            if (this.isDynamic != r8.isDynamic) goto L41;
            if (this.isPlaceholder != r8.isPlaceholder) goto L41;
            if (this.defaultPositionUs != r8.defaultPositionUs) goto L41;
            if (this.durationUs != r8.durationUs) goto L41;
            if (this.firstPeriodIndex != r8.firstPeriodIndex) goto L41;
            if (this.lastPeriodIndex != r8.lastPeriodIndex) goto L41;
            if (this.positionInFirstPeriodUs != r8.positionInFirstPeriodUs) goto L41;
            return true;
        }

        public long getCurrentUnixTimeMs() {
            return Util.getNowUnixTimeMs(this.elapsedRealtimeEpochOffsetMs);
        }

        public long getDefaultPositionMs() {
            return Util.usToMs(this.defaultPositionUs);
        }

        public long getDefaultPositionUs() {
            return this.defaultPositionUs;
        }

        public long getDurationMs() {
            return Util.usToMs(this.durationUs);
        }

        public long getDurationUs() {
            return this.durationUs;
        }

        public long getPositionInFirstPeriodMs() {
            return Util.usToMs(this.positionInFirstPeriodUs);
        }

        public long getPositionInFirstPeriodUs() {
            return this.positionInFirstPeriodUs;
        }

        public int hashCode() {
            int r3 = (((Sdk.SDKError.Reason.AD_RESPONSE_TIMED_OUT_VALUE + this.uid.hashCode()) * 31) + this.mediaItem.hashCode()) * 31;
            Object r4 = this.manifest;
            int r5 = 0;
            if (r4 != null) goto L5;
            int r6 = 0;
        L6:
            int r7 = (r3 + r6) * 31;
            MediaItem.LiveConfiguration r8 = this.liveConfiguration;
            if (r8 == null) goto L10;
            r5 = r8.hashCode();
        L10:
            int r9 = (r7 + r5) * 31;
            long r10 = this.presentationStartTimeMs;
            int r11 = (r9 + ((int) (r10 ^ (r10 >>> 32)))) * 31;
            long r12 = this.windowStartTimeMs;
            int r13 = (r11 + ((int) (r12 ^ (r12 >>> 32)))) * 31;
            long r14 = this.elapsedRealtimeEpochOffsetMs;
            int r15 = (((((((r13 + ((int) (r14 ^ (r14 >>> 32)))) * 31) + (this.isSeekable ? 1 : 0)) * 31) + (this.isDynamic ? 1 : 0)) * 31) + (this.isPlaceholder ? 1 : 0)) * 31;
            long r16 = this.defaultPositionUs;
            int r17 = (r15 + ((int) (r16 ^ (r16 >>> 32)))) * 31;
            long r18 = this.durationUs;
            int r19 = (((((r17 + ((int) (r18 ^ (r18 >>> 32)))) * 31) + this.firstPeriodIndex) * 31) + this.lastPeriodIndex) * 31;
            long r20 = this.positionInFirstPeriodUs;
            return r19 + ((int) (r20 ^ (r20 >>> 32)));
        L5:
            r6 = r4.hashCode();
            goto L6
        }

        public boolean isLive() {
            if (this.liveConfiguration == null) goto L6;
            return true;
        L6:
            return false;
        }

        @CanIgnoreReturnValue
        @UnstableApi
        public Window set(Object r3, @Nullable MediaItem r4, @Nullable Object r5, long r6, long r7, long r8, boolean r10, boolean r11, @Nullable MediaItem.LiveConfiguration r12, long r13, long r15, int r17, int r18, long r19) {
            this.uid = r3;
            if (r4 == null) goto L5;
            MediaItem r9 = r4;
        L6:
            this.mediaItem = r9;
            if (r4 == null) goto L11;
            MediaItem.LocalConfiguration r14 = r4.localConfiguration;
            if (r14 == null) goto L11;
            Object r16 = r14.tag;
        L12:
            this.tag = r16;
            this.manifest = r5;
            this.presentationStartTimeMs = r6;
            this.windowStartTimeMs = r7;
            this.elapsedRealtimeEpochOffsetMs = r8;
            this.isSeekable = r10;
            this.isDynamic = r11;
            this.liveConfiguration = r12;
            this.defaultPositionUs = r13;
            this.durationUs = r15;
            this.firstPeriodIndex = r17;
            this.lastPeriodIndex = r18;
            this.positionInFirstPeriodUs = r19;
            this.isPlaceholder = false;
            return this;
        L11:
            r16 = null;
            goto L12
        L5:
            r9 = PLACEHOLDER_MEDIA_ITEM;
            goto L6
        }

        @UnstableApi
        public Bundle toBundle() {
            Bundle r3 = new Bundle();
            if (MediaItem.EMPTY.equals(this.mediaItem) == true) goto L5;
            r3.putBundle(FIELD_MEDIA_ITEM, this.mediaItem.toBundle());
        L5:
            long r4 = this.presentationStartTimeMs;
            if (r4 == (-9223372036854775807L)) goto L8;
            r3.putLong(FIELD_PRESENTATION_START_TIME_MS, r4);
        L8:
            long r5 = this.windowStartTimeMs;
            if (r5 == (-9223372036854775807L)) goto L11;
            r3.putLong(FIELD_WINDOW_START_TIME_MS, r5);
        L11:
            long r6 = this.elapsedRealtimeEpochOffsetMs;
            if (r6 == (-9223372036854775807L)) goto L14;
            r3.putLong(FIELD_ELAPSED_REALTIME_EPOCH_OFFSET_MS, r6);
        L14:
            boolean r7 = this.isSeekable;
            if (r7 == false) goto L17;
            r3.putBoolean(FIELD_IS_SEEKABLE, r7);
        L17:
            boolean r8 = this.isDynamic;
            if (r8 == false) goto L20;
            r3.putBoolean(FIELD_IS_DYNAMIC, r8);
        L20:
            MediaItem.LiveConfiguration r9 = this.liveConfiguration;
            if (r9 == null) goto L23;
            r3.putBundle(FIELD_LIVE_CONFIGURATION, r9.toBundle());
        L23:
            boolean r10 = this.isPlaceholder;
            if (r10 == false) goto L26;
            r3.putBoolean(FIELD_IS_PLACEHOLDER, r10);
        L26:
            long r11 = this.defaultPositionUs;
            if (r11 == 0) goto L29;
            r3.putLong(FIELD_DEFAULT_POSITION_US, r11);
        L29:
            long r12 = this.durationUs;
            if (r12 == (-9223372036854775807L)) goto L32;
            r3.putLong(FIELD_DURATION_US, r12);
        L32:
            int r13 = this.firstPeriodIndex;
            if (r13 == 0) goto L35;
            r3.putInt(FIELD_FIRST_PERIOD_INDEX, r13);
        L35:
            int r14 = this.lastPeriodIndex;
            if (r14 == 0) goto L38;
            r3.putInt(FIELD_LAST_PERIOD_INDEX, r14);
        L38:
            long r15 = this.positionInFirstPeriodUs;
            if (r15 == 0) goto L41;
            r3.putLong(FIELD_POSITION_IN_FIRST_PERIOD_US, r15);
        L41:
            return r3;
        }
    }

    static {
        EMPTY = new AnonymousClass1();
        FIELD_WINDOWS = Util.intToStringMaxRadix(0);
        FIELD_PERIODS = Util.intToStringMaxRadix(1);
        FIELD_SHUFFLED_WINDOW_INDICES = Util.intToStringMaxRadix(2);
    }

    @UnstableApi
    protected Timeline() {
    }

    @UnstableApi
    public static Timeline fromBundle(Bundle r3) {
        ImmutableList r4 = fromBundleListRetriever(new p2(), r3.getBinder(FIELD_WINDOWS));
        ImmutableList r5 = fromBundleListRetriever(new q2(), r3.getBinder(FIELD_PERIODS));
        int[] r6 = r3.getIntArray(FIELD_SHUFFLED_WINDOW_INDICES);
        if (r6 != null) goto L6;
        r6 = generateUnshuffledIndices(r4.size());
    L6:
        return new RemotableTimeline(r4, r5, r6);
    }

    private static <T> ImmutableList<T> fromBundleListRetriever(Function<Bundle, T> r3, @Nullable IBinder r4) {
        if (r4 != null) goto L6;
        return ImmutableList.F();
    L6:
        return BundleCollectionUtil.fromBundleList(r3, BundleListRetriever.getList(r4));
    }

    private static int[] generateUnshuffledIndices(int r3) {
        int[] r4 = new int[r3];
        int r5 = 0;
    L3:
        if (r5 >= r3) goto L5;
        r4[r5] = r5;
        r5 = r5 + 1;
        goto L3
    L5:
        return r4;
    }

    @UnstableApi
    public final Timeline copyWithSingleWindow(int r6) {
        if (getWindowCount() != 1) goto L5;
        return this;
    L5:
        Window r7 = getWindow(r6, new Window(), 0);
        ImmutableList.Builder r3 = ImmutableList.u();
        int r4 = r7.firstPeriodIndex;
    L6:
        int r5 = r7.lastPeriodIndex;
        if (r4 > r5) goto L9;
        Period r8 = getPeriod(r4, new Period(), true);
        r8.windowIndex = 0;
        r3.i(r8);
        r4 = r4 + 1;
        goto L6
    L9:
        r7.lastPeriodIndex = r5 - r7.firstPeriodIndex;
        r7.firstPeriodIndex = 0;
        return new RemotableTimeline(ImmutableList.G(r7), r3.m(), new int[]{0});
    }

    public boolean equals(@Nullable Object r10) {
        if (this != r10) goto L6;
        return true;
    L6:
        if ((r10 instanceof Timeline) == true) goto L8;
        return false;
    L8:
        Timeline r11 = (Timeline) r10;
        if (r11.getWindowCount() == getWindowCount()) goto L11;
    L39:
        return false;
    L11:
        if (r11.getPeriodCount() != getPeriodCount()) goto L39;
        Window r3 = new Window();
        Period r4 = new Period();
        Window r5 = new Window();
        Period r6 = new Period();
        int r7 = 0;
    L15:
        if (r7 >= getWindowCount()) goto L20;
        if (getWindow(r7, r3).equals(r11.getWindow(r7, r5)) == false) goto L18;
        r7 = r7 + 1;
        goto L15
    L18:
        return false;
    L20:
        int r8 = 0;
    L22:
        if (r8 >= getPeriodCount()) goto L27;
        if (getPeriod(r8, r4, true).equals(r11.getPeriod(r8, r6, true)) == false) goto L25;
        r8 = r8 + 1;
        goto L22
    L25:
        return false;
    L27:
        int r9 = getFirstWindowIndex(true);
        if (r9 == r11.getFirstWindowIndex(true)) goto L30;
        return false;
    L30:
        int r12 = getLastWindowIndex(true);
        if (r12 == r11.getLastWindowIndex(true)) goto L33;
        return false;
    L33:
        if (r9 == r12) goto L38;
        int r13 = getNextWindowIndex(r9, 0, true);
        if (r13 != r11.getNextWindowIndex(r9, 0, true)) goto L36;
        r9 = r13;
        goto L33
    L36:
        return false;
    L38:
        return true;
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

    public Period getPeriodByUid(Object r3, Period r4) {
        return getPeriod(getIndexOfPeriod(r3), r4, true);
    }

    public abstract int getPeriodCount();

    @InlineMe
    @UnstableApi
    @Deprecated
    public final Pair<Object, Long> getPeriodPosition(Window r3, Period r4, int r5, long r6) {
        return getPeriodPositionUs(r3, r4, r5, r6);
    }

    public final Pair<Object, Long> getPeriodPositionUs(Window r9, Period r10, int r11, long r12) {
        return (Pair) Preconditions.t(getPeriodPositionUs(r9, r10, r11, r12, 0));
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

    public abstract Object getUidOfPeriod(int r3);

    public final Window getWindow(int r3, Window r4) {
        return getWindow(r3, r4, 0);
    }

    public abstract Window getWindow(int r3, Window r4, long r5);

    public abstract int getWindowCount();

    public int hashCode() {
        Window r3 = new Window();
        Period r4 = new Period();
        int r5 = Sdk.SDKError.Reason.AD_RESPONSE_TIMED_OUT_VALUE + getWindowCount();
        int r6 = 0;
    L4:
        if (r6 >= getWindowCount()) goto L6;
        r5 = (r5 * 31) + getWindow(r6, r3).hashCode();
        r6 = r6 + 1;
        goto L4
    L6:
        int r7 = (r5 * 31) + getPeriodCount();
        int r8 = 0;
    L8:
        if (r8 >= getPeriodCount()) goto L10;
        r7 = (r7 * 31) + getPeriod(r8, r4, true).hashCode();
        r8 = r8 + 1;
        goto L8
    L10:
        int r9 = getFirstWindowIndex(true);
    L12:
        if (r9 == (-1)) goto L14;
        r7 = (r7 * 31) + r9;
        r9 = getNextWindowIndex(r9, 0, true);
        goto L12
    L14:
        return r7;
    }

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

    @UnstableApi
    public final Bundle toBundle() {
        ArrayList r3 = new ArrayList();
        int r4 = getWindowCount();
        Window r5 = new Window();
        int r6 = 0;
    L3:
        if (r6 >= r4) goto L5;
        r3.add(getWindow(r6, r5, 0).toBundle());
        r6 = r6 + 1;
        goto L3
    L5:
        ArrayList r7 = new ArrayList();
        int r8 = getPeriodCount();
        Period r9 = new Period();
        int r10 = 0;
    L6:
        if (r10 >= r8) goto L8;
        r7.add(getPeriod(r10, r9, false).toBundle());
        r10 = r10 + 1;
        goto L6
    L8:
        int[] r11 = new int[r4];
        if (r4 <= 0) goto L11;
        r11[0] = getFirstWindowIndex(true);
    L11:
        int r12 = 1;
    L12:
        if (r12 >= r4) goto L14;
        r11[r12] = getNextWindowIndex(r11[r12 - 1], 0, true);
        r12 = r12 + 1;
        goto L12
    L14:
        Bundle r13 = new Bundle();
        r13.putBinder(FIELD_WINDOWS, new BundleListRetriever(r3));
        r13.putBinder(FIELD_PERIODS, new BundleListRetriever(r7));
        r13.putIntArray(FIELD_SHUFFLED_WINDOW_INDICES, r11);
        return r13;
    }

    @Deprecated
    @Nullable
    @InlineMe
    @UnstableApi
    public final Pair<Object, Long> getPeriodPosition(Window r3, Period r4, int r5, long r6, long r7) {
        return getPeriodPositionUs(r3, r4, r5, r6, r7);
    }

    @Nullable
    public final Pair<Object, Long> getPeriodPositionUs(Window r4, Period r5, int r6, long r7, long r9) {
        Preconditions.r(r6, getWindowCount());
        getWindow(r6, r4, r9);
        if (r7 != (-9223372036854775807L)) goto L8;
        r7 = r4.getDefaultPositionUs();
        if (r7 != (-9223372036854775807L)) goto L8;
        return null;
    L8:
        int r8 = r4.firstPeriodIndex;
        getPeriod(r8, r5);
    L10:
        if (r8 >= r4.lastPeriodIndex) goto L16;
        if (r5.positionInWindowUs == r7) goto L16;
        int r3 = r8 + 1;
        if (getPeriod(r3, r5).positionInWindowUs > r7) goto L16;
        r8 = r3;
    L16:
        getPeriod(r8, r5, true);
        long r10 = r7 - r5.positionInWindowUs;
        long r11 = r5.durationUs;
        if (r11 == (-9223372036854775807L)) goto L19;
        r10 = Math.min(r10, r11 - 1);
    L19:
        long r12 = Math.max(0, r10);
        return Pair.create(Preconditions.t(r5.uid), Long.valueOf(r12));
    }
}
