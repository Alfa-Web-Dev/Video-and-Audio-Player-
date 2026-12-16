package com.mbridge.msdk.playercommon.exoplayer2.source;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.ExoPlaybackException;
import com.mbridge.msdk.playercommon.exoplayer2.ExoPlayer;
import com.mbridge.msdk.playercommon.exoplayer2.PlayerMessage;
import com.mbridge.msdk.playercommon.exoplayer2.Timeline;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.Allocator;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class ConcatenatingMediaSource extends CompositeMediaSource<MediaSourceHolder> implements PlayerMessage.Target {
    private static final int MSG_ADD = 0;
    private static final int MSG_ADD_MULTIPLE = 1;
    private static final int MSG_CLEAR = 4;
    private static final int MSG_MOVE = 3;
    private static final int MSG_NOTIFY_LISTENER = 5;
    private static final int MSG_ON_COMPLETION = 6;
    private static final int MSG_REMOVE = 2;
    private final boolean isAtomic;
    private boolean listenerNotificationScheduled;
    private final Map<MediaPeriod, MediaSourceHolder> mediaSourceByMediaPeriod;
    private final List<MediaSourceHolder> mediaSourceHolders;
    private final List<MediaSourceHolder> mediaSourcesPublic;
    private final List<EventDispatcher> pendingOnCompletionActions;
    private int periodCount;
    private ExoPlayer player;

    /* JADX INFO: renamed from: query, reason: collision with root package name */
    private final MediaSourceHolder f55219query;
    private ShuffleOrder shuffleOrder;
    private final Timeline.Window window;
    private int windowCount;

    /* JADX INFO: renamed from: com.mbridge.msdk.playercommon.exoplayer2.source.ConcatenatingMediaSource$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private static final class ConcatenatedTimeline extends AbstractConcatenatedTimeline {
        private final HashMap<Object, Integer> childIndexByUid;
        private final int[] firstPeriodInChildIndices;
        private final int[] firstWindowInChildIndices;
        private final int periodCount;
        private final Timeline[] timelines;
        private final Object[] uids;
        private final int windowCount;

        public ConcatenatedTimeline(Collection<MediaSourceHolder> r3, int r4, int r5, ShuffleOrder r6, boolean r7) {
            super(r7, r6);
            this.windowCount = r4;
            this.periodCount = r5;
            int r8 = r3.size();
            this.firstPeriodInChildIndices = new int[r8];
            this.firstWindowInChildIndices = new int[r8];
            this.timelines = new Timeline[r8];
            this.uids = new Object[r8];
            this.childIndexByUid = new HashMap();
            Iterator<MediaSourceHolder> r9 = r3.iterator();
            int r10 = 0;
        L4:
            if (r9.hasNext() == false) goto L6;
            MediaSourceHolder r11 = r9.next();
            this.timelines[r10] = r11.timeline;
            this.firstPeriodInChildIndices[r10] = r11.firstPeriodIndexInChild;
            this.firstWindowInChildIndices[r10] = r11.firstWindowIndexInChild;
            Object[] r12 = this.uids;
            Object r13 = r11.uid;
            r12[r10] = r13;
            int r14 = r10 + 1;
            this.childIndexByUid.put(r13, Integer.valueOf(r10));
            r10 = r14;
            goto L4
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.source.AbstractConcatenatedTimeline
        protected int getChildIndexByChildUid(Object r3) {
            Integer r4 = this.childIndexByUid.get(r3);
            if (r4 != null) goto L7;
            return -1;
        L7:
            return r4.intValue();
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.source.AbstractConcatenatedTimeline
        protected int getChildIndexByPeriodIndex(int r3) {
            return Util.binarySearchFloor(this.firstPeriodInChildIndices, r3 + 1, false, false);
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.source.AbstractConcatenatedTimeline
        protected int getChildIndexByWindowIndex(int r3) {
            return Util.binarySearchFloor(this.firstWindowInChildIndices, r3 + 1, false, false);
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.source.AbstractConcatenatedTimeline
        protected Object getChildUidByChildIndex(int r3) {
            return this.uids[r3];
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.source.AbstractConcatenatedTimeline
        protected int getFirstPeriodIndexByChildIndex(int r3) {
            return this.firstPeriodInChildIndices[r3];
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.source.AbstractConcatenatedTimeline
        protected int getFirstWindowIndexByChildIndex(int r3) {
            return this.firstWindowInChildIndices[r3];
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.Timeline
        public int getPeriodCount() {
            return this.periodCount;
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.source.AbstractConcatenatedTimeline
        protected Timeline getTimelineByChildIndex(int r3) {
            return this.timelines[r3];
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.Timeline
        public int getWindowCount() {
            return this.windowCount;
        }
    }

    private static final class DeferredTimeline extends ForwardingTimeline {
        private static final Object DUMMY_ID = null;
        private static final DummyTimeline dummyTimeline = null;
        private static final Timeline.Period period = null;
        private final Object replacedId;

        static {
            DUMMY_ID = new Object();
            period = new Timeline.Period();
            dummyTimeline = new DummyTimeline(null);
        }

        public DeferredTimeline() {
            this(dummyTimeline, null);
        }

        public DeferredTimeline cloneWithNewTimeline(Timeline r5) {
            if (this.replacedId == null) goto L5;
        L7:
            Object r3 = this.replacedId;
        L9:
            return new DeferredTimeline(r5, r3);
        L5:
            if (r5.getPeriodCount() <= 0) goto L7;
            r3 = r5.getPeriod(0, period, true).uid;
            goto L9
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.source.ForwardingTimeline, com.mbridge.msdk.playercommon.exoplayer2.Timeline
        public int getIndexOfPeriod(Object r3) {
            Timeline r4 = this.timeline;
            if (DUMMY_ID.equals(r3) == false) goto L6;
            r3 = this.replacedId;
        L6:
            return r4.getIndexOfPeriod(r3);
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.source.ForwardingTimeline, com.mbridge.msdk.playercommon.exoplayer2.Timeline
        public Timeline.Period getPeriod(int r3, Timeline.Period r4, boolean r5) {
            this.timeline.getPeriod(r3, r4, r5);
            if (Util.areEqual(r4.uid, this.replacedId) == false) goto L5;
            r4.uid = DUMMY_ID;
        L5:
            return r4;
        }

        public Timeline getTimeline() {
            return this.timeline;
        }

        private DeferredTimeline(Timeline r3, Object r4) {
            super(r3);
            this.replacedId = r4;
        }
    }

    private static final class DummyTimeline extends Timeline {
        private DummyTimeline() {
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.Timeline
        public int getIndexOfPeriod(Object r3) {
            if (r3 != null) goto L5;
            return 0;
        L5:
            return -1;
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.Timeline
        public Timeline.Period getPeriod(int r9, Timeline.Period r10, boolean r11) {
            return r10.set(null, null, 0, -9223372036854775807L, 0);
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.Timeline
        public int getPeriodCount() {
            return 1;
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.Timeline
        public Timeline.Window getWindow(int r19, Timeline.Window r20, boolean r21, long r22) {
            long r3 = 0;
            if (r22 <= 0) goto L6;
            r3 = -9223372036854775807L;
        L6:
            return r20.set(null, -9223372036854775807L, -9223372036854775807L, false, true, r3, -9223372036854775807L, 0, 0, 0);
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.Timeline
        public int getWindowCount() {
            return 1;
        }

        /* synthetic */ DummyTimeline(AnonymousClass1 r3) {
            this();
        }
    }

    private static final class EventDispatcher {
        public final Handler eventHandler;
        public final Runnable runnable;

        public EventDispatcher(Runnable r3) {
            this.runnable = r3;
            if (Looper.myLooper() == null) goto L5;
            Looper r4 = Looper.myLooper();
        L6:
            this.eventHandler = new Handler(r4);
            return;
        L5:
            r4 = Looper.getMainLooper();
            goto L6
        }

        public void dispatchEvent() {
            this.eventHandler.post(this.runnable);
        }
    }

    static final class MediaSourceHolder implements Comparable<MediaSourceHolder> {
        public List<DeferredMediaPeriod> activeMediaPeriods;
        public int childIndex;
        public int firstPeriodIndexInChild;
        public int firstWindowIndexInChild;
        public boolean isPrepared;
        public boolean isRemoved;
        public final MediaSource mediaSource;
        public DeferredTimeline timeline;
        public final Object uid;

        public MediaSourceHolder(MediaSource r3) {
            this.mediaSource = r3;
            this.timeline = new DeferredTimeline();
            this.activeMediaPeriods = new ArrayList();
            this.uid = new Object();
        }

        @Override // java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(@NonNull MediaSourceHolder r3) {
            return compareTo2(r3);
        }

        public void reset(int r3, int r4, int r5) {
            this.childIndex = r3;
            this.firstWindowIndexInChild = r4;
            this.firstPeriodIndexInChild = r5;
            this.isPrepared = false;
            this.isRemoved = false;
            this.activeMediaPeriods.clear();
        }

        /* JADX INFO: renamed from: compareTo, reason: avoid collision after fix types in other method */
        public int compareTo2(@NonNull MediaSourceHolder r3) {
            return this.firstPeriodIndexInChild - r3.firstPeriodIndexInChild;
        }
    }

    private static final class MessageData<T> {

        @Nullable
        public final EventDispatcher actionOnCompletion;
        public final T customData;
        public final int index;

        public MessageData(int r3, T r4, @Nullable Runnable r5) {
            this.index = r3;
            if (r5 == null) goto L5;
            EventDispatcher r6 = new EventDispatcher(r5);
        L6:
            this.actionOnCompletion = r6;
            this.customData = r4;
            return;
        L5:
            r6 = null;
            goto L6
        }
    }

    public ConcatenatingMediaSource() {
        this(false, new ShuffleOrder.DefaultShuffleOrder(0));
    }

    private void addMediaSourceInternal(int r4, MediaSourceHolder r5) {
        if (r4 <= 0) goto L4;
        MediaSourceHolder r3 = this.mediaSourceHolders.get(r4 - 1);
        r5.reset(r4, r3.firstWindowIndexInChild + r3.timeline.getWindowCount(), r3.firstPeriodIndexInChild + r3.timeline.getPeriodCount());
    L5:
        correctOffsets(r4, 1, r5.timeline.getWindowCount(), r5.timeline.getPeriodCount());
        this.mediaSourceHolders.add(r4, r5);
        prepareChildSource(r5, r5.mediaSource);
        return;
    L4:
        r5.reset(r4, 0, 0);
        goto L5
    }

    private void addMediaSourcesInternal(int r3, Collection<MediaSourceHolder> r4) {
        Iterator<MediaSourceHolder> r5 = r4.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        addMediaSourceInternal(r3, r5.next());
        r3 = r3 + 1;
        goto L4
    }

    private void clearInternal() {
        int r3 = this.mediaSourceHolders.size() - 1;
    L3:
        if (r3 < 0) goto L5;
        removeMediaSourceInternal(r3);
        r3 = r3 - 1;
        goto L3
    }

    private void correctOffsets(int r3, int r4, int r5, int r6) {
        this.windowCount += r5;
        this.periodCount += r6;
    L4:
        if (r3 >= this.mediaSourceHolders.size()) goto L6;
        this.mediaSourceHolders.get(r3).childIndex += r4;
        this.mediaSourceHolders.get(r3).firstWindowIndexInChild += r5;
        this.mediaSourceHolders.get(r3).firstPeriodIndexInChild += r6;
        r3 = r3 + 1;
        goto L4
    }

    private int findMediaSourceHolderByPeriodIndex(int r4) {
        MediaSourceHolder r3 = this.f55219query;
        r3.firstPeriodIndexInChild = r4;
        int r5 = Collections.binarySearch(this.mediaSourceHolders, r3);
        if (r5 >= 0) goto L7;
        return (-r5) - 2;
    L7:
        if (r5 >= (this.mediaSourceHolders.size() - 1)) goto L11;
        int r6 = r5 + 1;
        if (this.mediaSourceHolders.get(r6).firstPeriodIndexInChild != r4) goto L11;
        r5 = r6;
    L11:
        return r5;
    }

    private void moveMediaSourceInternal(int r6, int r7) {
        int r3 = Math.min(r6, r7);
        int r4 = Math.max(r6, r7);
        int r5 = this.mediaSourceHolders.get(r3).firstWindowIndexInChild;
        int r8 = this.mediaSourceHolders.get(r3).firstPeriodIndexInChild;
        List<MediaSourceHolder> r9 = this.mediaSourceHolders;
        r9.add(r7, r9.remove(r6));
    L3:
        if (r3 > r4) goto L5;
        MediaSourceHolder r10 = this.mediaSourceHolders.get(r3);
        r10.firstWindowIndexInChild = r5;
        r10.firstPeriodIndexInChild = r8;
        r5 = r5 + r10.timeline.getWindowCount();
        r8 = r8 + r10.timeline.getPeriodCount();
        r3 = r3 + 1;
        goto L3
    }

    private void notifyListener() {
        this.listenerNotificationScheduled = false;
        if (this.pendingOnCompletionActions.isEmpty() == false) goto L5;
        List r3 = Collections.EMPTY_LIST;
    L6:
        this.pendingOnCompletionActions.clear();
        refreshSourceInfo(new ConcatenatedTimeline(this.mediaSourceHolders, this.windowCount, this.periodCount, this.shuffleOrder, this.isAtomic), null);
        if (r3.isEmpty() == true) goto L10;
        this.player.createMessage(this).setType(6).setPayload(r3).send();
        return;
    L10:
        return;
    L5:
        r3 = new ArrayList(this.pendingOnCompletionActions);
        goto L6
    }

    private void removeMediaSourceInternal(int r5) {
        MediaSourceHolder r3 = this.mediaSourceHolders.remove(r5);
        DeferredTimeline r4 = r3.timeline;
        correctOffsets(r5, -1, -r4.getWindowCount(), -r4.getPeriodCount());
        r3.isRemoved = true;
        if (r3.activeMediaPeriods.isEmpty() == false) goto L6;
        releaseChildSource(r3);
        return;
    }

    private void scheduleListenerNotification(@Nullable EventDispatcher r3) {
        if (this.listenerNotificationScheduled == true) goto L5;
        this.player.createMessage(this).setType(5).send();
        this.listenerNotificationScheduled = true;
    L5:
        if (r3 == null) goto L8;
        this.pendingOnCompletionActions.add(r3);
        return;
    }

    private void updateMediaSourceInternal(MediaSourceHolder r8, Timeline r9) {
        if (r8 == null) goto L22;
        DeferredTimeline r3 = r8.timeline;
        if (r3.getTimeline() != r9) goto L6;
        return;
    L6:
        int r4 = r9.getWindowCount() - r3.getWindowCount();
        int r5 = r9.getPeriodCount() - r3.getPeriodCount();
        int r6 = 0;
        if (r4 != 0) goto L9;
        if (r5 != 0) goto L9;
    L10:
        r8.timeline = r3.cloneWithNewTimeline(r9);
        if (r8.isPrepared == false) goto L13;
    L19:
        scheduleListenerNotification(null);
        return;
    L13:
        if (r9.isEmpty() == true) goto L19;
        r9.getWindow(0, this.window);
        long r7 = this.window.getPositionInFirstPeriodUs() + this.window.getDefaultPositionUs();
    L16:
        if (r6 >= r8.activeMediaPeriods.size()) goto L18;
        DeferredMediaPeriod r10 = r8.activeMediaPeriods.get(r6);
        r10.setDefaultPreparePositionUs(r7);
        r10.createPeriod();
        r6 = r6 + 1;
        goto L16
    L18:
        r8.isPrepared = true;
    L9:
        correctOffsets(r8.childIndex + 1, 0, r4, r5);
        goto L10
    L22:
        throw new IllegalArgumentException();
    }

    public final synchronized void addMediaSource(MediaSource r3) {
        monitor-enter(this);
        addMediaSource(this.mediaSourcesPublic.size(), r3, null);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void addMediaSources(Collection<MediaSource> r3) {
        monitor-enter(this);
        addMediaSources(this.mediaSourcesPublic.size(), r3, null);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void clear() {
        monitor-enter(this);
        clear(null);     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.source.MediaSource
    public final MediaPeriod createPeriod(MediaSource.MediaPeriodId r4, Allocator r5) {
        int r3 = findMediaSourceHolderByPeriodIndex(r4.periodIndex);
        MediaSourceHolder r6 = this.mediaSourceHolders.get(r3);
        MediaSource.MediaPeriodId r7 = r4.copyWithPeriodIndex(r4.periodIndex - r6.firstPeriodIndexInChild);
        DeferredMediaPeriod r8 = new DeferredMediaPeriod(r6.mediaSource, r7, r5);
        this.mediaSourceByMediaPeriod.put(r8, r6);
        r6.activeMediaPeriods.add(r8);
        if (r6.isPrepared == false) goto L5;
        r8.createPeriod();
    L5:
        return r8;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.source.CompositeMediaSource
    @Nullable
    protected /* bridge */ /* synthetic */ MediaSource.MediaPeriodId getMediaPeriodIdForChildMediaPeriodId(MediaSourceHolder r3, MediaSource.MediaPeriodId r4) {
        return getMediaPeriodIdForChildMediaPeriodId2(r3, r4);
    }

    public final synchronized MediaSource getMediaSource(int r3) {
        monitor-enter(this);
        MediaSource r4 = this.mediaSourcesPublic.get(r3).mediaSource;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r4;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized int getSize() {
        monitor-enter(this);
        int r3 = this.mediaSourcesPublic.size();     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.source.CompositeMediaSource
    protected /* bridge */ /* synthetic */ int getWindowIndexForChildWindowIndex(MediaSourceHolder r3, int r4) {
        return getWindowIndexForChildWindowIndex2(r3, r4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mbridge.msdk.playercommon.exoplayer2.PlayerMessage.Target
    public final void handleMessage(int r3, Object r4) throws ExoPlaybackException {
        switch(r3) {
            case 0: goto L21;
            case 1: goto L19;
            case 2: goto L17;
            case 3: goto L15;
            case 4: goto L13;
            case 5: goto L11;
            case 6: goto L6;
            default: goto L5;
        };
    L6:
        List r5 = (List) r4;
        int r6 = 0;
    L8:
        if (r6 >= r5.size()) goto L10;
        ((EventDispatcher) r5.get(r6)).dispatchEvent();
        r6 = r6 + 1;
        goto L8
    L10:
        return;
    L11:
        notifyListener();
        return;
    L13:
        clearInternal();
        scheduleListenerNotification((EventDispatcher) r4);
        return;
    L15:
        MessageData r7 = (MessageData) r4;
        ShuffleOrder r8 = this.shuffleOrder.cloneAndRemove(r7.index);
        this.shuffleOrder = r8;
        this.shuffleOrder = r8.cloneAndInsert(((Integer) r7.customData).intValue(), 1);
        moveMediaSourceInternal(r7.index, ((Integer) r7.customData).intValue());
        scheduleListenerNotification(r7.actionOnCompletion);
        return;
    L17:
        MessageData r9 = (MessageData) r4;
        this.shuffleOrder = this.shuffleOrder.cloneAndRemove(r9.index);
        removeMediaSourceInternal(r9.index);
        scheduleListenerNotification(r9.actionOnCompletion);
        return;
    L19:
        MessageData r10 = (MessageData) r4;
        this.shuffleOrder = this.shuffleOrder.cloneAndInsert(r10.index, ((Collection) r10.customData).size());
        addMediaSourcesInternal(r10.index, (Collection) r10.customData);
        scheduleListenerNotification(r10.actionOnCompletion);
        return;
    L21:
        MessageData r11 = (MessageData) r4;
        this.shuffleOrder = this.shuffleOrder.cloneAndInsert(r11.index, 1);
        addMediaSourceInternal(r11.index, (MediaSourceHolder) r11.customData);
        scheduleListenerNotification(r11.actionOnCompletion);
        return;
    L5:
        throw new IllegalStateException();
    }

    public final synchronized void moveMediaSource(int r3, int r4) {
        monitor-enter(this);
        moveMediaSource(r3, r4, null);     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.source.CompositeMediaSource
    protected /* bridge */ /* synthetic */ void onChildSourceInfoRefreshed(MediaSourceHolder r3, MediaSource r4, Timeline r5, @Nullable Object r6) {
        onChildSourceInfoRefreshed2(r3, r4, r5, r6);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.source.CompositeMediaSource, com.mbridge.msdk.playercommon.exoplayer2.source.BaseMediaSource
    public final synchronized void prepareSourceInternal(ExoPlayer r3, boolean r4) {
        monitor-enter(this);
        super.prepareSourceInternal(r3, r4);     // Catch: Throwable -> L6
        this.player = r3;     // Catch: Throwable -> L6
        if (this.mediaSourcesPublic.isEmpty() == false) goto L8;
        notifyListener();     // Catch: Throwable -> L6
    L9:
        monitor-exit(this);
        return;
    L8:
        this.shuffleOrder = this.shuffleOrder.cloneAndInsert(0, this.mediaSourcesPublic.size());     // Catch: Throwable -> L6
        addMediaSourcesInternal(0, this.mediaSourcesPublic);     // Catch: Throwable -> L6
        scheduleListenerNotification(null);     // Catch: Throwable -> L6
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.source.MediaSource
    public final void releasePeriod(MediaPeriod r3) {
        MediaSourceHolder r4 = this.mediaSourceByMediaPeriod.remove(r3);
        ((DeferredMediaPeriod) r3).releasePeriod();
        r4.activeMediaPeriods.remove(r3);
        if (r4.activeMediaPeriods.isEmpty() == true) goto L5;
        return;
    L5:
        if (r4.isRemoved == false) goto L9;
        releaseChildSource(r4);
        return;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.source.CompositeMediaSource, com.mbridge.msdk.playercommon.exoplayer2.source.BaseMediaSource
    public final void releaseSourceInternal() {
        super.releaseSourceInternal();
        this.mediaSourceHolders.clear();
        this.player = null;
        this.shuffleOrder = this.shuffleOrder.cloneAndClear();
        this.windowCount = 0;
        this.periodCount = 0;
    }

    public final synchronized void removeMediaSource(int r3) {
        monitor-enter(this);
        removeMediaSource(r3, null);     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public ConcatenatingMediaSource(boolean r3) {
        this(r3, new ShuffleOrder.DefaultShuffleOrder(0));
    }

    public final synchronized void addMediaSource(MediaSource r3, @Nullable Runnable r4) {
        monitor-enter(this);
        addMediaSource(this.mediaSourcesPublic.size(), r3, r4);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void addMediaSources(Collection<MediaSource> r3, @Nullable Runnable r4) {
        monitor-enter(this);
        addMediaSources(this.mediaSourcesPublic.size(), r3, r4);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void clear(@Nullable Runnable r3) {
        monitor-enter(this);
        this.mediaSourcesPublic.clear();     // Catch: Throwable -> L8
        ExoPlayer r4 = this.player;     // Catch: Throwable -> L8
        if (r4 == null) goto L12;
        PlayerMessage r5 = r4.createMessage(this).setType(4);     // Catch: Throwable -> L8
        if (r3 == null) goto L10;
        EventDispatcher r6 = new EventDispatcher(r3);     // Catch: Throwable -> L8
    L11:
        r5.setPayload(r6).send();     // Catch: Throwable -> L8
    L14:
        monitor-exit(this);
        return;
    L10:
        r6 = null;
        goto L11
    L12:
        if (r3 == null) goto L14;
        r3.run();     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        throw th;
    }

    @Nullable
    /* JADX INFO: renamed from: getMediaPeriodIdForChildMediaPeriodId, reason: avoid collision after fix types in other method */
    protected MediaSource.MediaPeriodId getMediaPeriodIdForChildMediaPeriodId2(MediaSourceHolder r6, MediaSource.MediaPeriodId r7) {
        int r3 = 0;
    L4:
        if (r3 >= r6.activeMediaPeriods.size()) goto L10;
        if (r6.activeMediaPeriods.get(r3).id.windowSequenceNumber == r7.windowSequenceNumber) goto L8;
        r3 = r3 + 1;
        goto L4
    L8:
        return r7.copyWithPeriodIndex(r7.periodIndex + r6.firstPeriodIndexInChild);
    L10:
        return null;
    }

    /* JADX INFO: renamed from: getWindowIndexForChildWindowIndex, reason: avoid collision after fix types in other method */
    protected int getWindowIndexForChildWindowIndex2(MediaSourceHolder r3, int r4) {
        return r4 + r3.firstWindowIndexInChild;
    }

    public final synchronized void moveMediaSource(int r3, int r4, @Nullable Runnable r5) {
        monitor-enter(this);
        if (r3 != r4) goto L17;
        monitor-exit(this);
        return;
    L17:
        List<MediaSourceHolder> r6 = this.mediaSourcesPublic;     // Catch: Throwable -> L9
        r6.add(r4, r6.remove(r3));     // Catch: Throwable -> L9
        ExoPlayer r7 = this.player;     // Catch: Throwable -> L9
        if (r7 == null) goto L11;
        r7.createMessage(this).setType(3).setPayload(new MessageData(r3, Integer.valueOf(r4), r5)).send();     // Catch: Throwable -> L9
    L13:
        monitor-exit(this);
        return;
    L11:
        if (r5 == null) goto L13;
        r5.run();     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        throw th;
    }

    /* JADX INFO: renamed from: onChildSourceInfoRefreshed, reason: avoid collision after fix types in other method */
    protected final void onChildSourceInfoRefreshed2(MediaSourceHolder r3, MediaSource r4, Timeline r5, @Nullable Object r6) {
        updateMediaSourceInternal(r3, r5);
    }

    public final synchronized void removeMediaSource(int r4, @Nullable Runnable r5) {
        monitor-enter(this);
        this.mediaSourcesPublic.remove(r4);     // Catch: Throwable -> L6
        ExoPlayer r3 = this.player;     // Catch: Throwable -> L6
        if (r3 == null) goto L8;
        r3.createMessage(this).setType(2).setPayload(new MessageData(r4, null, r5)).send();     // Catch: Throwable -> L6
    L10:
        monitor-exit(this);
        return;
    L8:
        if (r5 == null) goto L10;
        r5.run();     // Catch: Throwable -> L6
    L6:
        th = move-exception;
        throw th;
    }

    public ConcatenatingMediaSource(boolean r3, ShuffleOrder r4) {
        this(r3, r4, new MediaSource[0]);
    }

    public final synchronized void addMediaSource(int r3, MediaSource r4) {
        monitor-enter(this);
        addMediaSource(r3, r4, null);     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final synchronized void addMediaSources(int r3, Collection<MediaSource> r4) {
        monitor-enter(this);
        addMediaSources(r3, r4, null);     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public ConcatenatingMediaSource(MediaSource... r3) {
        this(false, r3);
    }

    public final synchronized void addMediaSource(int r3, MediaSource r4, @Nullable Runnable r5) {
        monitor-enter(this);
        Assertions.checkNotNull(r4);     // Catch: Throwable -> L6
        MediaSourceHolder r6 = new MediaSourceHolder(r4);     // Catch: Throwable -> L6
        this.mediaSourcesPublic.add(r3, r6);     // Catch: Throwable -> L6
        ExoPlayer r7 = this.player;     // Catch: Throwable -> L6
        if (r7 == null) goto L8;
        r7.createMessage(this).setType(0).setPayload(new MessageData(r3, r6, r5)).send();     // Catch: Throwable -> L6
    L10:
        monitor-exit(this);
        return;
    L8:
        if (r5 == null) goto L10;
        r5.run();     // Catch: Throwable -> L6
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void addMediaSources(int r5, Collection<MediaSource> r6, @Nullable Runnable r7) {
        monitor-enter(this);
        Iterator<MediaSource> r3 = r6.iterator();     // Catch: Throwable -> L7
    L5:
        if (r3.hasNext() == false) goto L9;
        Assertions.checkNotNull(r3.next());     // Catch: Throwable -> L7
        goto L5
    L9:
        ArrayList r4 = new ArrayList(r6.size());     // Catch: Throwable -> L7
        Iterator<MediaSource> r8 = r6.iterator();     // Catch: Throwable -> L7
    L11:
        if (r8.hasNext() == false) goto L13;
        r4.add(new MediaSourceHolder(r8.next()));     // Catch: Throwable -> L7
        goto L11
    L13:
        this.mediaSourcesPublic.addAll(r5, r4);     // Catch: Throwable -> L7
        if (this.player != null) goto L16;
    L18:
        if (r7 == null) goto L20;
        r7.run();     // Catch: Throwable -> L7
    L20:
        monitor-exit(this);
        return;
    L16:
        if (r6.isEmpty() == true) goto L18;
        this.player.createMessage(this).setType(1).setPayload(new MessageData(r5, r4, r7)).send();     // Catch: Throwable -> L7
    L7:
        th = move-exception;
        throw th;
    }

    public ConcatenatingMediaSource(boolean r3, MediaSource... r4) {
        this(r3, new ShuffleOrder.DefaultShuffleOrder(0), r4);
    }

    public ConcatenatingMediaSource(boolean r4, ShuffleOrder r5, MediaSource... r6) {
        int r3 = r6.length;
        int r7 = 0;
    L3:
        if (r7 >= r3) goto L6;
        Assertions.checkNotNull(r6[r7]);
        r7 = r7 + 1;
        goto L3
    L6:
        if (r5.getLength() <= 0) goto L8;
        r5 = r5.cloneAndClear();
    L8:
        this.shuffleOrder = r5;
        this.mediaSourceByMediaPeriod = new IdentityHashMap();
        this.mediaSourcesPublic = new ArrayList();
        this.mediaSourceHolders = new ArrayList();
        this.pendingOnCompletionActions = new ArrayList();
        this.f55219query = new MediaSourceHolder(null);
        this.isAtomic = r4;
        this.window = new Timeline.Window();
        addMediaSources(Arrays.asList(r6));
    }
}
