package com.mbridge.msdk.playercommon.exoplayer2.trackselection;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.Format;
import com.mbridge.msdk.playercommon.exoplayer2.source.TrackGroup;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.MediaChunk;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface TrackSelection {

    public interface Factory {
        TrackSelection createTrackSelection(TrackGroup r3, int... r4);
    }

    boolean blacklist(int r3, long r4);

    void disable();

    void enable();

    int evaluateQueueSize(long r3, List<? extends MediaChunk> r4);

    Format getFormat(int r3);

    int getIndexInTrackGroup(int r3);

    Format getSelectedFormat();

    int getSelectedIndex();

    int getSelectedIndexInTrackGroup();

    @Nullable
    Object getSelectionData();

    int getSelectionReason();

    TrackGroup getTrackGroup();

    int indexOf(int r3);

    int indexOf(Format r3);

    int length();

    void onPlaybackSpeed(float r3);

    void updateSelectedTrack(long r3, long r4, long r5);
}
