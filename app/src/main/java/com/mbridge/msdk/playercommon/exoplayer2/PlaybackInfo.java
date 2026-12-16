package com.mbridge.msdk.playercommon.exoplayer2;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.source.MediaSource;
import com.mbridge.msdk.playercommon.exoplayer2.source.TrackGroupArray;
import com.mbridge.msdk.playercommon.exoplayer2.trackselection.TrackSelectorResult;

/* JADX INFO: loaded from: classes5.dex */
final class PlaybackInfo {
    public volatile long bufferedPositionUs;
    public final long contentPositionUs;
    public final boolean isLoading;

    @Nullable
    public final Object manifest;
    public final MediaSource.MediaPeriodId periodId;
    public final int playbackState;
    public volatile long positionUs;
    public final long startPositionUs;
    public final Timeline timeline;
    public final TrackGroupArray trackGroups;
    public final TrackSelectorResult trackSelectorResult;

    public PlaybackInfo(Timeline r13, long r14, TrackGroupArray r16, TrackSelectorResult r17) {
        this(r13, null, new MediaSource.MediaPeriodId(0), r14, -9223372036854775807L, 1, false, r16, r17);
    }

    private static void copyMutablePositions(PlaybackInfo r3, PlaybackInfo r4) {
        r4.positionUs = r3.positionUs;
        r4.bufferedPositionUs = r3.bufferedPositionUs;
    }

    public PlaybackInfo copyWithIsLoading(boolean r13) {
        PlaybackInfo r3 = new PlaybackInfo(this.timeline, this.manifest, this.periodId, this.startPositionUs, this.contentPositionUs, this.playbackState, r13, this.trackGroups, this.trackSelectorResult);
        copyMutablePositions(this, r3);
        return r3;
    }

    public PlaybackInfo copyWithPeriodIndex(int r13) {
        PlaybackInfo r3 = new PlaybackInfo(this.timeline, this.manifest, this.periodId.copyWithPeriodIndex(r13), this.startPositionUs, this.contentPositionUs, this.playbackState, this.isLoading, this.trackGroups, this.trackSelectorResult);
        copyMutablePositions(this, r3);
        return r3;
    }

    public PlaybackInfo copyWithPlaybackState(int r13) {
        PlaybackInfo r3 = new PlaybackInfo(this.timeline, this.manifest, this.periodId, this.startPositionUs, this.contentPositionUs, r13, this.isLoading, this.trackGroups, this.trackSelectorResult);
        copyMutablePositions(this, r3);
        return r3;
    }

    public PlaybackInfo copyWithTimeline(Timeline r13, Object r14) {
        PlaybackInfo r3 = new PlaybackInfo(r13, r14, this.periodId, this.startPositionUs, this.contentPositionUs, this.playbackState, this.isLoading, this.trackGroups, this.trackSelectorResult);
        copyMutablePositions(this, r3);
        return r3;
    }

    public PlaybackInfo copyWithTrackInfo(TrackGroupArray r13, TrackSelectorResult r14) {
        PlaybackInfo r3 = new PlaybackInfo(this.timeline, this.manifest, this.periodId, this.startPositionUs, this.contentPositionUs, this.playbackState, this.isLoading, r13, r14);
        copyMutablePositions(this, r3);
        return r3;
    }

    public PlaybackInfo fromNewPosition(MediaSource.MediaPeriodId r13, long r14, long r16) {
        Timeline r3 = this.timeline;
        Object r4 = this.manifest;
        if (r13.isAd() == false) goto L5;
        long r6 = r16;
    L7:
        return new PlaybackInfo(r3, r4, r13, r14, r6, this.playbackState, this.isLoading, this.trackGroups, this.trackSelectorResult);
    L5:
        r6 = -9223372036854775807L;
        goto L7
    }

    public PlaybackInfo(Timeline r3, @Nullable Object r4, MediaSource.MediaPeriodId r5, long r6, long r7, int r8, boolean r9, TrackGroupArray r10, TrackSelectorResult r11) {
        this.timeline = r3;
        this.manifest = r4;
        this.periodId = r5;
        this.startPositionUs = r6;
        this.contentPositionUs = r7;
        this.positionUs = r6;
        this.bufferedPositionUs = r6;
        this.playbackState = r8;
        this.isLoading = r9;
        this.trackGroups = r10;
        this.trackSelectorResult = r11;
    }
}
