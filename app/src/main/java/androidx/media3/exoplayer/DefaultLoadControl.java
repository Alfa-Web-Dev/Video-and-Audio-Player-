package androidx.media3.exoplayer;

import android.text.TextUtils;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.source.TrackGroupArray;
import androidx.media3.exoplayer.trackselection.ExoTrackSelection;
import androidx.media3.exoplayer.upstream.Allocation;
import androidx.media3.exoplayer.upstream.Allocator;
import androidx.media3.exoplayer.upstream.DefaultAllocator;
import androidx.media3.exoplayer.upstream.PlayerIdAwareAllocator;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public class DefaultLoadControl implements LoadControl {
    public static final int DEFAULT_AUDIO_BUFFER_SIZE = 13107200;
    public static final int DEFAULT_BACK_BUFFER_DURATION_MS = 0;
    public static final int DEFAULT_BUFFER_FOR_PLAYBACK_AFTER_REBUFFER_FOR_LOCAL_PLAYBACK_MS = 1000;
    public static final int DEFAULT_BUFFER_FOR_PLAYBACK_AFTER_REBUFFER_MS = 2000;
    public static final int DEFAULT_BUFFER_FOR_PLAYBACK_FOR_LOCAL_PLAYBACK_MS = 1000;
    public static final int DEFAULT_BUFFER_FOR_PLAYBACK_MS = 1000;
    public static final int DEFAULT_CAMERA_MOTION_BUFFER_SIZE = 131072;
    public static final int DEFAULT_IMAGE_BUFFER_SIZE = 26214400;
    public static final int DEFAULT_MAX_BUFFER_FOR_LOCAL_PLAYBACK_MS = 50000;
    public static final int DEFAULT_MAX_BUFFER_MS = 50000;
    public static final int DEFAULT_MAX_BUFFER_SIZE = 210239488;
    public static final int DEFAULT_METADATA_BUFFER_SIZE = 131072;
    public static final int DEFAULT_MIN_BUFFER_FOR_LOCAL_PLAYBACK_MS = 1000;
    public static final int DEFAULT_MIN_BUFFER_MS = 50000;
    public static final int DEFAULT_MIN_BUFFER_SIZE = 13107200;
    public static final int DEFAULT_MUXED_BUFFER_SIZE = 144310272;
    public static final boolean DEFAULT_PRIORITIZE_TIME_OVER_SIZE_THRESHOLDS = false;
    public static final boolean DEFAULT_PRIORITIZE_TIME_OVER_SIZE_THRESHOLDS_FOR_LOCAL_PLAYBACK = true;
    public static final boolean DEFAULT_RETAIN_BACK_BUFFER_FROM_KEYFRAME = false;
    public static final int DEFAULT_TARGET_BUFFER_BYTES = -1;
    public static final int DEFAULT_TARGET_BUFFER_BYTES_FOR_PRELOAD = 144179200;
    public static final int DEFAULT_TEXT_BUFFER_SIZE = 131072;
    public static final int DEFAULT_VIDEO_BUFFER_SIZE = 131072000;
    public static final int DEFAULT_VIDEO_BUFFER_SIZE_FOR_LOCAL_PLAYBACK = 19660800;
    public static final ImmutableList<String> LOCAL_PLAYBACK_SCHEMES = null;
    private final DefaultAllocator allocator;
    private final long backBufferDurationUs;
    private final long bufferForPlaybackAfterRebufferForLocalPlaybackUs;
    private final long bufferForPlaybackAfterRebufferUs;
    private final long bufferForPlaybackForLocalPlaybackUs;
    private final long bufferForPlaybackUs;
    private final ConcurrentHashMap<PlayerId, PlayerLoadingState> loadingStates;
    private final long maxBufferForLocalPlaybackUs;
    private final long maxBufferUs;
    private final long minBufferForLocalPlaybackUs;
    private final long minBufferUs;
    private final Timeline.Period period;
    private final ImmutableMap<String, Integer> playerTargetBufferBytesOverwrites;
    private final boolean prioritizeTimeOverSizeThresholds;
    private final boolean prioritizeTimeOverSizeThresholdsForLocalPlayback;
    private final boolean retainBackBufferFromKeyframe;
    private final int targetBufferBytesOverwrite;
    private long threadId;
    private final Timeline.Window window;

    public static final class Builder {

        @Nullable
        private DefaultAllocator allocator;
        private int backBufferDurationMs;
        private int bufferForPlaybackAfterRebufferForLocalPlaybackMs;
        private int bufferForPlaybackAfterRebufferMs;
        private int bufferForPlaybackForLocalPlaybackMs;
        private int bufferForPlaybackMs;
        private boolean buildCalled;
        private int maxBufferForLocalPlaybackMs;
        private int maxBufferMs;
        private int minBufferForLocalPlaybackMs;
        private int minBufferMs;

        @Nullable
        private Boolean onlyGenericConfigurationMethodsCalled;
        private final HashMap<String, Integer> playerTargetBufferBytes;
        private boolean prioritizeTimeOverSizeThresholds;
        private boolean prioritizeTimeOverSizeThresholdsForLocalPlayback;
        private boolean retainBackBufferFromKeyframe;
        private int targetBufferBytes;

        public Builder() {
            HashMap<String, Integer> r3 = new HashMap();
            this.playerTargetBufferBytes = r3;
            r3.put(PlayerId.PRELOAD.name, Integer.valueOf(DefaultLoadControl.DEFAULT_TARGET_BUFFER_BYTES_FOR_PRELOAD));
            this.minBufferMs = 50000;
            this.minBufferForLocalPlaybackMs = 1000;
            this.maxBufferMs = 50000;
            this.maxBufferForLocalPlaybackMs = 50000;
            this.bufferForPlaybackMs = 1000;
            this.bufferForPlaybackForLocalPlaybackMs = 1000;
            this.bufferForPlaybackAfterRebufferMs = 2000;
            this.bufferForPlaybackAfterRebufferForLocalPlaybackMs = 1000;
            this.targetBufferBytes = -1;
            this.prioritizeTimeOverSizeThresholds = false;
            this.prioritizeTimeOverSizeThresholdsForLocalPlayback = true;
            this.backBufferDurationMs = 0;
            this.retainBackBufferFromKeyframe = false;
        }

        public DefaultLoadControl build() {
            Preconditions.z(!this.buildCalled);
            this.buildCalled = true;
            if (this.allocator != null) goto L5;
            this.allocator = new DefaultAllocator(true, 65536);
        L5:
            Boolean r3 = this.onlyGenericConfigurationMethodsCalled;
            if (r3 == null) goto L11;
            if (r3.booleanValue() == false) goto L11;
            this.minBufferForLocalPlaybackMs = this.minBufferMs;
            this.maxBufferForLocalPlaybackMs = this.maxBufferMs;
            this.bufferForPlaybackForLocalPlaybackMs = this.bufferForPlaybackMs;
            this.bufferForPlaybackAfterRebufferForLocalPlaybackMs = this.bufferForPlaybackAfterRebufferMs;
            this.prioritizeTimeOverSizeThresholdsForLocalPlayback = this.prioritizeTimeOverSizeThresholds;
        L11:
            return new DefaultLoadControl(this.allocator, this.minBufferMs, this.minBufferForLocalPlaybackMs, this.maxBufferMs, this.maxBufferForLocalPlaybackMs, this.bufferForPlaybackMs, this.bufferForPlaybackForLocalPlaybackMs, this.bufferForPlaybackAfterRebufferMs, this.bufferForPlaybackAfterRebufferForLocalPlaybackMs, this.targetBufferBytes, this.prioritizeTimeOverSizeThresholds, this.prioritizeTimeOverSizeThresholdsForLocalPlayback, this.backBufferDurationMs, this.retainBackBufferFromKeyframe, this.playerTargetBufferBytes);
        }

        @CanIgnoreReturnValue
        public Builder setAllocator(DefaultAllocator r3) {
            Preconditions.z(!this.buildCalled);
            this.allocator = r3;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setBackBuffer(int r4, boolean r5) {
            Preconditions.z(!this.buildCalled);
            DefaultLoadControl.access$000(r4, 0, "backBufferDurationMs", "0");
            this.backBufferDurationMs = r4;
            this.retainBackBufferFromKeyframe = r5;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setBufferDurationsMs(int r5, int r6, int r7, int r8) {
            Preconditions.z(!this.buildCalled);
            DefaultLoadControl.access$000(r7, 0, "bufferForPlaybackMs", "0");
            DefaultLoadControl.access$000(r8, 0, "bufferForPlaybackAfterRebufferMs", "0");
            DefaultLoadControl.access$000(r5, r7, "minBufferMs", "bufferForPlaybackMs");
            DefaultLoadControl.access$000(r5, r8, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
            DefaultLoadControl.access$000(r6, r5, "maxBufferMs", "minBufferMs");
            this.minBufferMs = r5;
            this.maxBufferMs = r6;
            this.bufferForPlaybackMs = r7;
            this.bufferForPlaybackAfterRebufferMs = r8;
            this.minBufferForLocalPlaybackMs = r5;
            this.maxBufferForLocalPlaybackMs = r6;
            this.bufferForPlaybackForLocalPlaybackMs = r7;
            this.bufferForPlaybackAfterRebufferForLocalPlaybackMs = r8;
            if (this.onlyGenericConfigurationMethodsCalled != null) goto L5;
            this.onlyGenericConfigurationMethodsCalled = Boolean.TRUE;
        L5:
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setBufferDurationsMsForLocalPlayback(int r5, int r6, int r7, int r8) {
            Preconditions.z(!this.buildCalled);
            DefaultLoadControl.access$000(r7, 0, "bufferForPlaybackMs", "0");
            DefaultLoadControl.access$000(r8, 0, "bufferForPlaybackAfterRebufferMs", "0");
            DefaultLoadControl.access$000(r5, r7, "minBufferMs", "bufferForPlaybackMs");
            DefaultLoadControl.access$000(r5, r8, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
            DefaultLoadControl.access$000(r6, r5, "maxBufferMs", "minBufferMs");
            this.minBufferForLocalPlaybackMs = r5;
            this.maxBufferForLocalPlaybackMs = r6;
            this.bufferForPlaybackForLocalPlaybackMs = r7;
            this.bufferForPlaybackAfterRebufferForLocalPlaybackMs = r8;
            this.onlyGenericConfigurationMethodsCalled = Boolean.FALSE;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setBufferDurationsMsForStreaming(int r5, int r6, int r7, int r8) {
            Preconditions.z(!this.buildCalled);
            DefaultLoadControl.access$000(r7, 0, "bufferForPlaybackMs", "0");
            DefaultLoadControl.access$000(r8, 0, "bufferForPlaybackAfterRebufferMs", "0");
            DefaultLoadControl.access$000(r5, r7, "minBufferMs", "bufferForPlaybackMs");
            DefaultLoadControl.access$000(r5, r8, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
            DefaultLoadControl.access$000(r6, r5, "maxBufferMs", "minBufferMs");
            this.minBufferMs = r5;
            this.maxBufferMs = r6;
            this.bufferForPlaybackMs = r7;
            this.bufferForPlaybackAfterRebufferMs = r8;
            this.onlyGenericConfigurationMethodsCalled = Boolean.FALSE;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setPlayerTargetBufferBytes(String r3, int r4) {
            Preconditions.z(!this.buildCalled);
            this.playerTargetBufferBytes.put(r3, Integer.valueOf(r4));
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setPrioritizeTimeOverSizeThresholds(boolean r3) {
            Preconditions.z(!this.buildCalled);
            this.prioritizeTimeOverSizeThresholds = r3;
            this.prioritizeTimeOverSizeThresholdsForLocalPlayback = r3;
            if (this.onlyGenericConfigurationMethodsCalled != null) goto L5;
            this.onlyGenericConfigurationMethodsCalled = Boolean.TRUE;
        L5:
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setPrioritizeTimeOverSizeThresholdsForLocalPlayback(boolean r3) {
            Preconditions.z(!this.buildCalled);
            this.prioritizeTimeOverSizeThresholdsForLocalPlayback = r3;
            this.onlyGenericConfigurationMethodsCalled = Boolean.FALSE;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setPrioritizeTimeOverSizeThresholdsForStreaming(boolean r3) {
            Preconditions.z(!this.buildCalled);
            this.prioritizeTimeOverSizeThresholds = r3;
            this.onlyGenericConfigurationMethodsCalled = Boolean.FALSE;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setTargetBufferBytes(int r3) {
            Preconditions.z(!this.buildCalled);
            this.targetBufferBytes = r3;
            return this;
        }
    }

    private final class PlayerIdFilteringAllocatorImpl implements PlayerIdAwareAllocator {

        @GuardedBy("this")
        private final HashMap<Allocation, PlayerId> allocationPlayerIdMap;

        @GuardedBy("this")
        private PlayerId playerId;
        final /* synthetic */ DefaultLoadControl this$0;

        public PlayerIdFilteringAllocatorImpl(DefaultLoadControl r3, PlayerId r4) {
            this.this$0 = r3;
            this.allocationPlayerIdMap = new HashMap();
            this.playerId = r4;
        }

        @GuardedBy("this")
        private void releaseInternal(Allocation r3) {
            PlayerId r4 = (PlayerId) Preconditions.t(this.allocationPlayerIdMap.remove(r3));
            PlayerLoadingState r5 = (PlayerLoadingState) DefaultLoadControl.access$200(this.this$0).get(r4);
            if (r5 == null) goto L6;
            r5.decreaseAllocatedCounts();
            return;
        }

        @Override // androidx.media3.exoplayer.upstream.Allocator
        public synchronized Allocation allocate() {
            monitor-enter(this);
            Allocation r3 = DefaultLoadControl.access$100(this.this$0).allocate();     // Catch: Throwable -> L7
            this.allocationPlayerIdMap.put(r3, this.playerId);     // Catch: Throwable -> L7
            PlayerLoadingState r4 = (PlayerLoadingState) DefaultLoadControl.access$200(this.this$0).get(this.playerId);     // Catch: Throwable -> L7
            if (r4 == null) goto L9;
            r4.increaseAllocatedCounts();     // Catch: Throwable -> L7
        L9:
            monitor-exit(this);
            return r3;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // androidx.media3.exoplayer.upstream.Allocator
        public synchronized int getIndividualAllocationLength() {
            monitor-enter(this);
            int r3 = DefaultLoadControl.access$100(this.this$0).getIndividualAllocationLength();     // Catch: Throwable -> L6
            monitor-exit(this);
            return r3;
        L6:
            th = move-exception;
            throw th;
        }

        @Override // androidx.media3.exoplayer.upstream.PlayerIdAwareAllocator, androidx.media3.exoplayer.upstream.Allocator
        public synchronized int getTotalBytesAllocated() {
            monitor-enter(this);
            int r3 = DefaultLoadControl.access$300(this.this$0, this.playerId);     // Catch: Throwable -> L6
            monitor-exit(this);
            return r3;
        L6:
            th = move-exception;
            throw th;
        }

        @Override // androidx.media3.exoplayer.upstream.Allocator
        public synchronized void release(Allocation r3) {
            monitor-enter(this);
            DefaultLoadControl.access$100(this.this$0).release(r3);     // Catch: Throwable -> L6
            releaseInternal(r3);     // Catch: Throwable -> L6
            monitor-exit(this);
            return;
        L6:
            th = move-exception;
            throw th;
        }

        @Override // androidx.media3.exoplayer.upstream.PlayerIdAwareAllocator
        public synchronized void setPlayerId(PlayerId r3) {
            monitor-enter(this);
            this.playerId = r3;     // Catch: Throwable -> L6
            monitor-exit(this);
            return;
        L6:
            th = move-exception;
            throw th;
        }

        @Override // androidx.media3.exoplayer.upstream.Allocator
        public synchronized void trim() {
            monitor-enter(this);
            DefaultLoadControl.access$100(this.this$0).trim();     // Catch: Throwable -> L6
            monitor-exit(this);
            return;
        L6:
            th = move-exception;
            throw th;
        }

        @Override // androidx.media3.exoplayer.upstream.Allocator
        public synchronized void release(@Nullable Allocator.AllocationNode r3) {
            monitor-enter(this);
            DefaultLoadControl.access$100(this.this$0).release(r3);     // Catch: Throwable -> L7
        L4:
            if (r3 == null) goto L9;
            releaseInternal(r3.getAllocation());     // Catch: Throwable -> L7
            r3 = r3.next();     // Catch: Throwable -> L7
            goto L4
        L9:
            monitor-exit(this);
            return;
        L7:
            th = move-exception;
            throw th;
        }
    }

    private static class PlayerLoadingState {

        @GuardedBy("this")
        private int allocatedCounts;
        public boolean isLoading;
        public int referenceCount;
        public int targetBufferBytes;

        public PlayerLoadingState() {
            this.referenceCount = 1;
        }

        public synchronized void decreaseAllocatedCounts() {
            monitor-enter(this);
            this.allocatedCounts--;     // Catch: Throwable -> L6
            monitor-exit(this);
            return;
        L6:
            th = move-exception;
            throw th;
        }

        public synchronized int getAllocatedCounts() {
            monitor-enter(this);
            int r3 = this.allocatedCounts;     // Catch: Throwable -> L6
            monitor-exit(this);
            return r3;
        L6:
            th = move-exception;
            throw th;
        }

        public synchronized void increaseAllocatedCounts() {
            monitor-enter(this);
            this.allocatedCounts++;     // Catch: Throwable -> L6
            monitor-exit(this);
            return;
        L6:
            th = move-exception;
            throw th;
        }
    }

    static {
        LOCAL_PLAYBACK_SCHEMES = ImmutableList.N("file", HandleInvocationsFromAdViewer.KEY_PRIVACY_UPDATE_CONTENT, "data", "android.resource", "rawresource", "asset");
    }

    public DefaultLoadControl() {
        this(new DefaultAllocator(true, 65536), 50000, 1000, 50000, 50000, 1000, 1000, 2000, 1000, -1, false, true, 0, false);
    }

    static /* synthetic */ void access$000(int r3, int r4, String r5, String r6) {
        assertGreaterOrEqual(r3, r4, r5, r6);
    }

    static /* synthetic */ DefaultAllocator access$100(DefaultLoadControl r3) {
        return r3.allocator;
    }

    static /* synthetic */ ConcurrentHashMap access$200(DefaultLoadControl r3) {
        return r3.loadingStates;
    }

    static /* synthetic */ int access$300(DefaultLoadControl r3, PlayerId r4) {
        return r3.getTotalBufferBytesAllocated(r4);
    }

    private static void assertGreaterOrEqual(int r3, int r4, String r5, String r6) {
        if (r3 < r4) goto L4;
        boolean r7 = true;
    L5:
        Preconditions.n(r7, "%s cannot be less than %s", r5, r6);
        return;
    L4:
        r7 = false;
        goto L5
    }

    private long getBufferForPlaybackAfterRebufferUs(boolean r3) {
        if (r3 == false) goto L6;
        return this.bufferForPlaybackAfterRebufferForLocalPlaybackUs;
    L6:
        return this.bufferForPlaybackAfterRebufferUs;
    }

    private long getBufferForPlaybackUs(boolean r3) {
        if (r3 == false) goto L6;
        return this.bufferForPlaybackForLocalPlaybackUs;
    L6:
        return this.bufferForPlaybackUs;
    }

    private static int getDefaultBufferSize(int r3, boolean r4) {
        switch(r3) {
            case -2: goto L19;
            case -1: goto L18;
            case 0: goto L16;
            case 1: goto L15;
            case 2: goto L10;
            case 3: goto L9;
            case 4: goto L7;
            case 5: goto L6;
            case 6: goto L6;
            default: goto L5;
        };
    L6:
        return 131072;
    L7:
        return DEFAULT_IMAGE_BUFFER_SIZE;
    L9:
        return 131072;
    L10:
        if (r4 == false) goto L13;
        return DEFAULT_VIDEO_BUFFER_SIZE_FOR_LOCAL_PLAYBACK;
    L13:
        return DEFAULT_VIDEO_BUFFER_SIZE;
    L15:
        return 13107200;
    L16:
        return DEFAULT_MUXED_BUFFER_SIZE;
    L18:
        return 13107200;
    L19:
        return 0;
    L5:
        throw new IllegalArgumentException();
    }

    private long getMaxBufferUs(boolean r3) {
        if (r3 == false) goto L6;
        return this.maxBufferForLocalPlaybackUs;
    L6:
        return this.maxBufferUs;
    }

    private long getMinBufferUs(boolean r3) {
        if (r3 == false) goto L6;
        return this.minBufferForLocalPlaybackUs;
    L6:
        return this.minBufferUs;
    }

    private int getTargetBufferBytes(PlayerId r3) {
        return ((PlayerLoadingState) Preconditions.t(this.loadingStates.get(r3))).targetBufferBytes;
    }

    private int getTargetBufferBytesOverwrite(PlayerId r3) {
        Integer r4 = (Integer) this.playerTargetBufferBytesOverwrites.get(r3.name);
        if (r4 == null) goto L9;
        if (r4.intValue() == (-1)) goto L9;
        return r4.intValue();
    L9:
        return this.targetBufferBytesOverwrite;
    }

    private int getTotalBufferBytesAllocated(PlayerId r3) {
        return ((PlayerLoadingState) Preconditions.t(this.loadingStates.get(r3))).getAllocatedCounts() * this.allocator.getIndividualAllocationLength();
    }

    private boolean isLocalPlayback(LoadControl.Parameters r4) {
        int r3 = r4.timeline.getPeriodByUid(r4.mediaPeriodId.periodUid, this.period).windowIndex;
        MediaItem.LocalConfiguration r5 = r4.timeline.getWindow(r3, this.window).mediaItem.localConfiguration;
        if (r5 != null) goto L5;
        return false;
    L5:
        String r6 = r5.uri.getScheme();
        if (TextUtils.isEmpty(r6) == false) goto L8;
        return true;
    L8:
        if (LOCAL_PLAYBACK_SCHEMES.contains(r6) == true) goto L13;
        return false;
    L13:
        return true;
    }

    private boolean prioritizeTimeOverSizeThresholds(boolean r3) {
        if (r3 == false) goto L6;
        return this.prioritizeTimeOverSizeThresholdsForLocalPlayback;
    L6:
        return this.prioritizeTimeOverSizeThresholds;
    }

    private void removePlayer(PlayerId r3) {
        PlayerLoadingState r4 = this.loadingStates.get(r3);
        if (r4 == null) goto L8;
        int r5 = r4.referenceCount - 1;
        r4.referenceCount = r5;
        if (r5 != 0) goto L9;
        this.loadingStates.remove(r3);
        updateAllocator();
        return;
    L9:
        return;
    }

    private void resetPlayerLoadingState(PlayerId r3) {
        PlayerLoadingState r4 = (PlayerLoadingState) Preconditions.t(this.loadingStates.get(r3));
        int r5 = getTargetBufferBytesOverwrite(r3);
        if (r5 != (-1)) goto L6;
        r5 = 13107200;
    L6:
        r4.targetBufferBytes = r5;
        r4.isLoading = false;
    }

    private void updateAllocator() {
        if (this.loadingStates.isEmpty() == false) goto L6;
        this.allocator.reset();
        return;
    L6:
        this.allocator.setTargetBufferSize(calculateTotalTargetBufferBytes());
    }

    @Deprecated
    protected int calculateTargetBufferBytes(ExoTrackSelection[] r3) {
        return -1;
    }

    @VisibleForTesting
    int calculateTotalTargetBufferBytes() {
        Iterator<PlayerLoadingState> r3 = this.loadingStates.values().iterator();
        int r4 = 0;
    L4:
        if (r3.hasNext() == false) goto L6;
        r4 = r4 + r3.next().targetBufferBytes;
        goto L4
    L6:
        return r4;
    }

    @Override // androidx.media3.exoplayer.LoadControl
    public Allocator getAllocator(PlayerId r3) {
        return new PlayerIdFilteringAllocatorImpl(this, r3);
    }

    @Override // androidx.media3.exoplayer.LoadControl
    public long getBackBufferDurationUs(PlayerId r3) {
        return this.backBufferDurationUs;
    }

    @Override // androidx.media3.exoplayer.LoadControl
    public void onPrepared(PlayerId r7) {
        long r3 = Thread.currentThread().getId();
        long r4 = this.threadId;
        if (r4 != (-1)) goto L5;
    L8:
        boolean r5 = true;
    L9:
        Preconditions.A(r5, "Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).");
        this.threadId = r3;
        PlayerLoadingState r6 = this.loadingStates.get(r7);
        if (r6 != null) goto L12;
        this.loadingStates.put(r7, new PlayerLoadingState());
    L13:
        resetPlayerLoadingState(r7);
        return;
    L12:
        r6.referenceCount++;
        goto L13
    L5:
        if (r4 == r3) goto L8;
        r5 = false;
        goto L9
    }

    @Override // androidx.media3.exoplayer.LoadControl
    public void onReleased(PlayerId r3) {
        removePlayer(r3);
        if (this.loadingStates.isEmpty() == false) goto L6;
        this.threadId = -1;
        return;
    }

    @Override // androidx.media3.exoplayer.LoadControl
    public void onStopped(PlayerId r3) {
        removePlayer(r3);
    }

    @Override // androidx.media3.exoplayer.LoadControl
    public void onTracksSelected(LoadControl.Parameters r3, TrackGroupArray r4, ExoTrackSelection[] r5) {
        int r6 = getTargetBufferBytesOverwrite(r3.playerId);
        PlayerLoadingState r7 = (PlayerLoadingState) Preconditions.t(this.loadingStates.get(r3.playerId));
        if (r6 != (-1)) goto L5;
        r6 = calculateTargetBufferBytes(r3, r5);
    L5:
        r7.targetBufferBytes = r6;
        updateAllocator();
    }

    @Override // androidx.media3.exoplayer.LoadControl
    public boolean retainBackBufferFromKeyframe(PlayerId r3) {
        return this.retainBackBufferFromKeyframe;
    }

    @Override // androidx.media3.exoplayer.LoadControl
    public boolean shouldContinueLoading(LoadControl.Parameters r15) {
        PlayerId r3 = r15.playerId;
        PlayerLoadingState r4 = (PlayerLoadingState) Preconditions.t(this.loadingStates.get(r3));
        boolean r5 = false;
        if (getTotalBufferBytesAllocated(r3) < getTargetBufferBytes(r3)) goto L5;
        boolean r6 = true;
    L7:
        if (r3.equals(PlayerId.PRELOAD) == true) goto L9;
        boolean r7 = isLocalPlayback(r15);
        long r8 = getMinBufferUs(r7);
        long r9 = getMaxBufferUs(r7);
        float r10 = r15.playbackSpeed;
        if (r10 <= 1.0f) goto L13;
        r8 = Math.min(Util.getMediaDurationForPlayoutDuration(r8, r10), r9);
    L13:
        long r11 = Math.max(r8, 500000);
        long r12 = r15.bufferedDurationUs;
        if (r12 >= r11) goto L25;
        if (prioritizeTimeOverSizeThresholds(r7) == true) goto L18;
        if (r6 == false) goto L18;
    L19:
        r4.isLoading = r5;
        if (r5 == true) goto L29;
        if (r15.bufferedDurationUs >= 500000) goto L29;
        Log.w("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
    L29:
        return r4.isLoading;
    L18:
        r5 = true;
        goto L19
    L25:
        if (r12 >= r9) goto L27;
        if (r6 == false) goto L29;
    L27:
        r4.isLoading = false;
        goto L29
    L9:
        return !r6;
    L5:
        r6 = false;
        goto L7
    }

    @Override // androidx.media3.exoplayer.LoadControl
    public boolean shouldContinuePreloading(PlayerId r3, Timeline r4, MediaSource.MediaPeriodId r5, long r6) {
        Iterator<PlayerLoadingState> r7 = this.loadingStates.values().iterator();
    L4:
        if (r7.hasNext() == false) goto L9;
        if (r7.next().isLoading == false) goto L4;
        return false;
    L9:
        return true;
    }

    @Override // androidx.media3.exoplayer.LoadControl
    public boolean shouldStartPlayback(LoadControl.Parameters r10) {
        boolean r3 = isLocalPlayback(r10);
        long r4 = Util.getPlayoutDurationForMediaDuration(r10.bufferedDurationUs, r10.playbackSpeed);
        if (r10.rebuffering == false) goto L5;
        long r5 = getBufferForPlaybackAfterRebufferUs(r3);
    L6:
        long r6 = r10.targetLiveOffsetUs;
        if (r6 == (-9223372036854775807L)) goto L10;
        r5 = Math.min(r6 / 2, r5);
    L10:
        if (r5 > 0) goto L12;
        return true;
    L12:
        if (r4 < r5) goto L14;
        return true;
    L14:
        if (prioritizeTimeOverSizeThresholds(r3) == false) goto L16;
        return false;
    L16:
        if (getTotalBufferBytesAllocated(r10.playerId) >= getTargetBufferBytes(r10.playerId)) goto L24;
        return false;
    L24:
        return true;
    L5:
        r5 = getBufferForPlaybackUs(r3);
        goto L6
    }

    protected DefaultLoadControl(DefaultAllocator r17, int r18, int r19, int r20, int r21, int r22, int r23, int r24, int r25, int r26, boolean r27, boolean r28, int r29, boolean r30, Map<String, Integer> r31) {
        assertGreaterOrEqual(r22, 0, "bufferForPlaybackMs", "0");
        assertGreaterOrEqual(r23, 0, "bufferForPlaybackForLocalPlaybackMs", "0");
        assertGreaterOrEqual(r24, 0, "bufferForPlaybackAfterRebufferMs", "0");
        assertGreaterOrEqual(r25, 0, "bufferForPlaybackAfterRebufferForLocalPlaybackMs", "0");
        assertGreaterOrEqual(r18, r22, "minBufferMs", "bufferForPlaybackMs");
        assertGreaterOrEqual(r19, r23, "minBufferForLocalPlaybackMs", "bufferForPlaybackForLocalPlaybackMs");
        assertGreaterOrEqual(r18, r24, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        assertGreaterOrEqual(r19, r25, "minBufferForLocalPlaybackMs", "bufferForPlaybackAfterRebufferForLocalPlaybackMs");
        assertGreaterOrEqual(r20, r18, "maxBufferMs", "minBufferMs");
        assertGreaterOrEqual(r21, r19, "maxBufferForLocalPlaybackMs", "minBufferForLocalPlaybackMs");
        assertGreaterOrEqual(r29, 0, "backBufferDurationMs", "0");
        this.window = new Timeline.Window();
        this.period = new Timeline.Period();
        this.allocator = r17;
        this.minBufferUs = Util.msToUs(r18);
        this.minBufferForLocalPlaybackUs = Util.msToUs(r19);
        this.maxBufferUs = Util.msToUs(r20);
        this.maxBufferForLocalPlaybackUs = Util.msToUs(r21);
        this.bufferForPlaybackUs = Util.msToUs(r22);
        this.bufferForPlaybackForLocalPlaybackUs = Util.msToUs(r23);
        this.bufferForPlaybackAfterRebufferUs = Util.msToUs(r24);
        this.bufferForPlaybackAfterRebufferForLocalPlaybackUs = Util.msToUs(r25);
        this.targetBufferBytesOverwrite = r26;
        this.prioritizeTimeOverSizeThresholds = r27;
        this.prioritizeTimeOverSizeThresholdsForLocalPlayback = r28;
        this.backBufferDurationUs = Util.msToUs(r29);
        this.retainBackBufferFromKeyframe = r30;
        this.loadingStates = new ConcurrentHashMap();
        this.playerTargetBufferBytesOverwrites = ImmutableMap.j(r31);
        this.threadId = -1;
    }

    protected int calculateTargetBufferBytes(LoadControl.Parameters r5, ExoTrackSelection[] r6) {
        int r3 = calculateTargetBufferBytes(r6);
        if (r3 == (-1)) goto L5;
        return r3;
    L5:
        boolean r7 = isLocalPlayback(r5);
        int r4 = r6.length;
        int r8 = 0;
        int r9 = 0;
    L6:
        if (r8 >= r4) goto L12;
        ExoTrackSelection r10 = r6[r8];
        if (r10 == null) goto L10;
        r9 = r9 + getDefaultBufferSize(r10.getTrackGroup().type, r7);
    L10:
        r8 = r8 + 1;
        goto L6
    L12:
        return Util.constrainValue(r9, 13107200, DEFAULT_MAX_BUFFER_SIZE);
    }

    protected DefaultLoadControl(DefaultAllocator r17, int r18, int r19, int r20, int r21, int r22, int r23, int r24, int r25, int r26, boolean r27, boolean r28, int r29, boolean r30) {
        this(r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, ImmutableMap.t());
    }
}
