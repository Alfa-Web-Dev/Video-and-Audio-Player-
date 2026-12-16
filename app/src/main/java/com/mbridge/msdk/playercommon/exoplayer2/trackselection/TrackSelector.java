package com.mbridge.msdk.playercommon.exoplayer2.trackselection;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.ExoPlaybackException;
import com.mbridge.msdk.playercommon.exoplayer2.RendererCapabilities;
import com.mbridge.msdk.playercommon.exoplayer2.source.TrackGroupArray;

/* JADX INFO: loaded from: classes5.dex */
public abstract class TrackSelector {

    @Nullable
    private InvalidationListener listener;

    public interface InvalidationListener {
        void onTrackSelectionsInvalidated();
    }

    public TrackSelector() {
    }

    public final void init(InvalidationListener r3) {
        this.listener = r3;
    }

    protected final void invalidate() {
        InvalidationListener r3 = this.listener;
        if (r3 == null) goto L6;
        r3.onTrackSelectionsInvalidated();
        return;
    }

    public abstract void onSelectionActivated(Object r3);

    public abstract TrackSelectorResult selectTracks(RendererCapabilities[] r3, TrackGroupArray r4) throws ExoPlaybackException;
}
