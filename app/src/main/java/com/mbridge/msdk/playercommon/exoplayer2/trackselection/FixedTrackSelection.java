package com.mbridge.msdk.playercommon.exoplayer2.trackselection;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.source.TrackGroup;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;

/* JADX INFO: loaded from: classes5.dex */
public final class FixedTrackSelection extends BaseTrackSelection {

    @Nullable
    private final Object data;
    private final int reason;

    public static final class Factory implements TrackSelection.Factory {

        @Nullable
        private final Object data;
        private final int reason;

        public Factory() {
            this.reason = 0;
            this.data = null;
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.trackselection.TrackSelection.Factory
        public /* bridge */ /* synthetic */ TrackSelection createTrackSelection(TrackGroup r3, int[] r4) {
            return createTrackSelection(r3, r4);
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.trackselection.TrackSelection.Factory
        public FixedTrackSelection createTrackSelection(TrackGroup r4, int... r5) {
            boolean r3 = true;
            if (r5.length == 1) goto L6;
            r3 = false;
        L6:
            Assertions.checkArgument(r3);
            return new FixedTrackSelection(r4, r5[0], this.reason, this.data);
        }

        public Factory(int r3, @Nullable Object r4) {
            this.reason = r3;
            this.data = r4;
        }
    }

    public FixedTrackSelection(TrackGroup r3, int r4) {
        this(r3, r4, 0, null);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.trackselection.TrackSelection
    public int getSelectedIndex() {
        return 0;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.trackselection.TrackSelection
    @Nullable
    public Object getSelectionData() {
        return this.data;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.trackselection.TrackSelection
    public int getSelectionReason() {
        return this.reason;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.trackselection.TrackSelection
    public void updateSelectedTrack(long r3, long r4, long r5) {
    }

    public FixedTrackSelection(TrackGroup r3, int r4, int r5, @Nullable Object r6) {
        super(r3, new int[]{r4});
        this.reason = r5;
        this.data = r6;
    }
}
