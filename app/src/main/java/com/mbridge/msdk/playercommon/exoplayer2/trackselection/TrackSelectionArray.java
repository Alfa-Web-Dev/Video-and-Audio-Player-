package com.mbridge.msdk.playercommon.exoplayer2.trackselection;

import androidx.annotation.Nullable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public final class TrackSelectionArray {
    private int hashCode;
    public final int length;
    private final TrackSelection[] trackSelections;

    public TrackSelectionArray(TrackSelection... r3) {
        this.trackSelections = r3;
        this.length = r3.length;
    }

    public boolean equals(@Nullable Object r3) {
        if (this != r3) goto L5;
        return true;
    L5:
        if (r3 != null) goto L7;
        return false;
    L7:
        if (TrackSelectionArray.class == r3.getClass()) goto L10;
        return false;
    L10:
        return Arrays.equals(this.trackSelections, ((TrackSelectionArray) r3).trackSelections);
    }

    @Nullable
    public TrackSelection get(int r3) {
        return this.trackSelections[r3];
    }

    public TrackSelection[] getAll() {
        return (TrackSelection[]) this.trackSelections.clone();
    }

    public int hashCode() {
        if (this.hashCode != 0) goto L6;
        this.hashCode = Arrays.hashCode(this.trackSelections) + 527;
    L6:
        return this.hashCode;
    }
}
