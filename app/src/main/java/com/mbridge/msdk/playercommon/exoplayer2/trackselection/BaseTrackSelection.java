package com.mbridge.msdk.playercommon.exoplayer2.trackselection;

import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.Format;
import com.mbridge.msdk.playercommon.exoplayer2.source.TrackGroup;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.MediaChunk;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public abstract class BaseTrackSelection implements TrackSelection {
    private final long[] blacklistUntilTimes;
    private final Format[] formats;
    protected final TrackGroup group;
    private int hashCode;
    protected final int length;
    protected final int[] tracks;

    /* JADX INFO: renamed from: com.mbridge.msdk.playercommon.exoplayer2.trackselection.BaseTrackSelection$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private static final class DecreasingBandwidthComparator implements Comparator<Format> {
        private DecreasingBandwidthComparator() {
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(Format r3, Format r4) {
            return compare2(r3, r4);
        }

        /* synthetic */ DecreasingBandwidthComparator(AnonymousClass1 r3) {
            this();
        }

        /* JADX INFO: renamed from: compare, reason: avoid collision after fix types in other method */
        public int compare2(Format r3, Format r4) {
            return r4.bitrate - r3.bitrate;
        }
    }

    public BaseTrackSelection(TrackGroup r5, int... r6) {
        int r3 = 0;
        if (r6.length <= 0) goto L5;
        boolean r4 = true;
    L6:
        Assertions.checkState(r4);
        this.group = (TrackGroup) Assertions.checkNotNull(r5);
        int r7 = r6.length;
        this.length = r7;
        this.formats = new Format[r7];
        int r8 = 0;
    L8:
        if (r8 >= r6.length) goto L10;
        this.formats[r8] = r5.getFormat(r6[r8]);
        r8 = r8 + 1;
        goto L8
    L10:
        Arrays.sort(this.formats, new DecreasingBandwidthComparator(null));
        this.tracks = new int[this.length];
    L11:
        int r9 = this.length;
        if (r3 >= r9) goto L14;
        this.tracks[r3] = r5.indexOf(this.formats[r3]);
        r3 = r3 + 1;
        goto L11
    L14:
        this.blacklistUntilTimes = new long[r9];
        return;
    L5:
        r4 = false;
        goto L6
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.trackselection.TrackSelection
    public final boolean blacklist(int r8, long r9) {
        long r3 = SystemClock.elapsedRealtime();
        boolean r4 = isBlacklisted(r8, r3);
        int r5 = 0;
    L4:
        if (r5 >= this.length) goto L12;
        if (r4 == true) goto L12;
        if (r5 != r8) goto L8;
    L10:
        r4 = false;
    L11:
        r5 = r5 + 1;
        goto L4
    L8:
        if (isBlacklisted(r5, r3) == true) goto L10;
        r4 = true;
    L12:
        if (r4 == true) goto L14;
        return false;
    L14:
        long[] r6 = this.blacklistUntilTimes;
        r6[r8] = Math.max(r6[r8], r3 + r9);
        return true;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.trackselection.TrackSelection
    public void disable() {
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.trackselection.TrackSelection
    public void enable() {
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L15:
        return false;
    L8:
        if (getClass() != r5.getClass()) goto L15;
        BaseTrackSelection r6 = (BaseTrackSelection) r5;
        if (this.group != r6.group) goto L15;
        if (Arrays.equals(this.tracks, r6.tracks) == false) goto L15;
        return true;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.trackselection.TrackSelection
    public int evaluateQueueSize(long r3, List<? extends MediaChunk> r4) {
        return r4.size();
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.trackselection.TrackSelection
    public final Format getFormat(int r3) {
        return this.formats[r3];
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.trackselection.TrackSelection
    public final int getIndexInTrackGroup(int r3) {
        return this.tracks[r3];
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.trackselection.TrackSelection
    public final Format getSelectedFormat() {
        return this.formats[getSelectedIndex()];
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.trackselection.TrackSelection
    public final int getSelectedIndexInTrackGroup() {
        return this.tracks[getSelectedIndex()];
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.trackselection.TrackSelection
    public final TrackGroup getTrackGroup() {
        return this.group;
    }

    public int hashCode() {
        if (this.hashCode != 0) goto L6;
        this.hashCode = (System.identityHashCode(this.group) * 31) + Arrays.hashCode(this.tracks);
    L6:
        return this.hashCode;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.trackselection.TrackSelection
    public final int indexOf(Format r3) {
        int r4 = 0;
    L4:
        if (r4 >= this.length) goto L9;
        if (this.formats[r4] == r3) goto L7;
        r4 = r4 + 1;
        goto L4
    L7:
        return r4;
    L9:
        return -1;
    }

    protected final boolean isBlacklisted(int r4, long r5) {
        if (this.blacklistUntilTimes[r4] <= r5) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.trackselection.TrackSelection
    public final int length() {
        return this.tracks.length;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.trackselection.TrackSelection
    public void onPlaybackSpeed(float r3) {
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.trackselection.TrackSelection
    public final int indexOf(int r3) {
        int r4 = 0;
    L4:
        if (r4 >= this.length) goto L9;
        if (this.tracks[r4] == r3) goto L7;
        r4 = r4 + 1;
        goto L4
    L7:
        return r4;
    L9:
        return -1;
    }
}
