package com.mbridge.msdk.playercommon.exoplayer2;

import com.mbridge.msdk.playercommon.exoplayer2.source.TrackGroupArray;
import com.mbridge.msdk.playercommon.exoplayer2.trackselection.TrackSelectionArray;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.Allocator;

/* JADX INFO: loaded from: classes5.dex */
public interface LoadControl {
    Allocator getAllocator();

    long getBackBufferDurationUs();

    void onPrepared();

    void onReleased();

    void onStopped();

    void onTracksSelected(Renderer[] r3, TrackGroupArray r4, TrackSelectionArray r5);

    boolean retainBackBufferFromKeyframe();

    boolean shouldContinueLoading(long r3, float r4);

    boolean shouldStartPlayback(long r3, float r4, boolean r5);
}
