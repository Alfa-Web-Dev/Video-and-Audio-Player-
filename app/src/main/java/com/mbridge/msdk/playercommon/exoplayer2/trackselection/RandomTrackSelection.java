package com.mbridge.msdk.playercommon.exoplayer2.trackselection;

import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.source.TrackGroup;
import java.util.Random;

/* JADX INFO: loaded from: classes5.dex */
public final class RandomTrackSelection extends BaseTrackSelection {
    private final Random random;
    private int selectedIndex;

    public static final class Factory implements TrackSelection.Factory {
        private final Random random;

        public Factory() {
            this.random = new Random();
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.trackselection.TrackSelection.Factory
        public /* bridge */ /* synthetic */ TrackSelection createTrackSelection(TrackGroup r3, int[] r4) {
            return createTrackSelection(r3, r4);
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.trackselection.TrackSelection.Factory
        public RandomTrackSelection createTrackSelection(TrackGroup r3, int... r4) {
            return new RandomTrackSelection(r3, r4, this.random);
        }

        public Factory(int r4) {
            this.random = new Random(r4);
        }
    }

    public RandomTrackSelection(TrackGroup r3, int... r4) {
        super(r3, r4);
        Random r5 = new Random();
        this.random = r5;
        this.selectedIndex = r5.nextInt(this.length);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.trackselection.TrackSelection
    public int getSelectedIndex() {
        return this.selectedIndex;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.trackselection.TrackSelection
    @Nullable
    public Object getSelectionData() {
        return null;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.trackselection.TrackSelection
    public int getSelectionReason() {
        return 3;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.trackselection.TrackSelection
    public void updateSelectedTrack(long r3, long r4, long r5) {
        long r6 = SystemClock.elapsedRealtime();
        int r7 = 0;
        int r8 = 0;
        int r9 = 0;
    L4:
        if (r8 >= this.length) goto L9;
        if (isBlacklisted(r8, r6) == true) goto L8;
        r9 = r9 + 1;
    L8:
        r8 = r8 + 1;
        goto L4
    L9:
        this.selectedIndex = this.random.nextInt(r9);
        if (r9 == this.length) goto L22;
        int r10 = 0;
    L13:
        if (r7 >= this.length) goto L30;
        if (isBlacklisted(r7, r6) == true) goto L21;
        int r11 = r10 + 1;
        if (this.selectedIndex == r10) goto L18;
        r10 = r11;
        goto L21
    L18:
        this.selectedIndex = r7;
        return;
    L21:
        r7 = r7 + 1;
        goto L13
    L30:
        return;
    }

    public RandomTrackSelection(TrackGroup r3, int[] r4, long r5) {
        this(r3, r4, new Random(r5));
    }

    public RandomTrackSelection(TrackGroup r3, int[] r4, Random r5) {
        super(r3, r4);
        this.random = r5;
        this.selectedIndex = r5.nextInt(this.length);
    }
}
