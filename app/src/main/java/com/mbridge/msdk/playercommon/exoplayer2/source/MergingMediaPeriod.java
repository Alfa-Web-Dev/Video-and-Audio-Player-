package com.mbridge.msdk.playercommon.exoplayer2.source;

import com.mbridge.msdk.playercommon.exoplayer2.SeekParameters;
import com.mbridge.msdk.playercommon.exoplayer2.trackselection.TrackSelection;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;

/* JADX INFO: loaded from: classes5.dex */
final class MergingMediaPeriod implements MediaPeriod, MediaPeriod.Callback {
    private MediaPeriod.Callback callback;
    private final ArrayList<MediaPeriod> childrenPendingPreparation;
    private SequenceableLoader compositeSequenceableLoader;
    private final CompositeSequenceableLoaderFactory compositeSequenceableLoaderFactory;
    private MediaPeriod[] enabledPeriods;
    public final MediaPeriod[] periods;
    private final IdentityHashMap<SampleStream, Integer> streamPeriodIndices;
    private TrackGroupArray trackGroups;

    public MergingMediaPeriod(CompositeSequenceableLoaderFactory r3, MediaPeriod... r4) {
        this.compositeSequenceableLoaderFactory = r3;
        this.periods = r4;
        this.childrenPendingPreparation = new ArrayList();
        this.compositeSequenceableLoader = r3.createCompositeSequenceableLoader(new SequenceableLoader[0]);
        this.streamPeriodIndices = new IdentityHashMap();
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.source.MediaPeriod, com.mbridge.msdk.playercommon.exoplayer2.source.SequenceableLoader
    public boolean continueLoading(long r5) {
        if (this.childrenPendingPreparation.isEmpty() == true) goto L9;
        int r3 = this.childrenPendingPreparation.size();
        int r4 = 0;
    L5:
        if (r4 >= r3) goto L7;
        this.childrenPendingPreparation.get(r4).continueLoading(r5);
        r4 = r4 + 1;
        goto L5
    L7:
        return false;
    L9:
        return this.compositeSequenceableLoader.continueLoading(r5);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.source.MediaPeriod
    public void discardBuffer(long r5, boolean r7) {
        MediaPeriod[] r3 = this.enabledPeriods;
        int r4 = r3.length;
        int r6 = 0;
    L3:
        if (r6 >= r4) goto L5;
        r3[r6].discardBuffer(r5, r7);
        r6 = r6 + 1;
        goto L3
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.source.MediaPeriod
    public long getAdjustedSeekPositionUs(long r3, SeekParameters r5) {
        return this.enabledPeriods[0].getAdjustedSeekPositionUs(r3, r5);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.source.MediaPeriod, com.mbridge.msdk.playercommon.exoplayer2.source.SequenceableLoader
    public long getBufferedPositionUs() {
        return this.compositeSequenceableLoader.getBufferedPositionUs();
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.source.MediaPeriod, com.mbridge.msdk.playercommon.exoplayer2.source.SequenceableLoader
    public long getNextLoadPositionUs() {
        return this.compositeSequenceableLoader.getNextLoadPositionUs();
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.source.MediaPeriod
    public TrackGroupArray getTrackGroups() {
        return this.trackGroups;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.source.MediaPeriod
    public void maybeThrowPrepareError() throws IOException {
        MediaPeriod[] r3 = this.periods;
        int r4 = r3.length;
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L5;
        r3[r5].maybeThrowPrepareError();
        r5 = r5 + 1;
        goto L3
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.source.SequenceableLoader.Callback
    public /* bridge */ /* synthetic */ void onContinueLoadingRequested(SequenceableLoader r3) {
        onContinueLoadingRequested((MediaPeriod) r3);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.source.MediaPeriod.Callback
    public void onPrepared(MediaPeriod r11) {
        this.childrenPendingPreparation.remove(r11);
        if (this.childrenPendingPreparation.isEmpty() == true) goto L5;
        return;
    L5:
        MediaPeriod[] r12 = this.periods;
        int r3 = r12.length;
        int r4 = 0;
        int r5 = 0;
    L6:
        if (r4 >= r3) goto L8;
        r5 = r5 + r12[r4].getTrackGroups().length;
        r4 = r4 + 1;
        goto L6
    L8:
        TrackGroup[] r13 = new TrackGroup[r5];
        MediaPeriod[] r6 = this.periods;
        int r7 = r6.length;
        int r8 = 0;
        int r9 = 0;
    L9:
        if (r8 >= r7) goto L14;
        TrackGroupArray r10 = r6[r8].getTrackGroups();
        int r14 = r10.length;
        int r15 = 0;
    L11:
        if (r15 >= r14) goto L13;
        r13[r9] = r10.get(r15);
        r15 = r15 + 1;
        r9 = r9 + 1;
        goto L11
    L13:
        r8 = r8 + 1;
        goto L9
    L14:
        this.trackGroups = new TrackGroupArray(r13);
        this.callback.onPrepared(this);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.source.MediaPeriod
    public void prepare(MediaPeriod.Callback r4, long r5) {
        this.callback = r4;
        Collections.addAll(this.childrenPendingPreparation, this.periods);
        MediaPeriod[] r6 = this.periods;
        int r3 = r6.length;
        int r7 = 0;
    L3:
        if (r7 >= r3) goto L5;
        r6[r7].prepare(this, r5);
        r7 = r7 + 1;
        goto L3
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.source.MediaPeriod
    public long readDiscontinuity() {
        long r3 = this.periods[0].readDiscontinuity();
        int r4 = 1;
    L3:
        MediaPeriod[] r5 = this.periods;
        if (r4 >= r5.length) goto L11;
        if (r5[r4].readDiscontinuity() != (-9223372036854775807L)) goto L9;
        r4 = r4 + 1;
        goto L3
    L9:
        throw new IllegalStateException("Child reported discontinuity.");
    L11:
        if (r3 == (-9223372036854775807L)) goto L22;
        MediaPeriod[] r6 = this.enabledPeriods;
        int r7 = r6.length;
        int r8 = 0;
    L13:
        if (r8 >= r7) goto L22;
        MediaPeriod r9 = r6[r8];
        if (r9 == this.periods[0]) goto L21;
        if (r9.seekToUs(r3) == r3) goto L21;
        throw new IllegalStateException("Unexpected child seekToUs result.");
    L21:
        r8 = r8 + 1;
    L22:
        return r3;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.source.MediaPeriod, com.mbridge.msdk.playercommon.exoplayer2.source.SequenceableLoader
    public void reevaluateBuffer(long r3) {
        this.compositeSequenceableLoader.reevaluateBuffer(r3);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.source.MediaPeriod
    public long seekToUs(long r4) {
        long r5 = this.enabledPeriods[0].seekToUs(r4);
        int r3 = 1;
    L3:
        MediaPeriod[] r6 = this.enabledPeriods;
        if (r3 >= r6.length) goto L10;
        if (r6[r3].seekToUs(r5) != r5) goto L9;
        r3 = r3 + 1;
        goto L3
    L9:
        throw new IllegalStateException("Unexpected child seekToUs result.");
    L10:
        return r5;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.source.MediaPeriod
    public long selectTracks(TrackSelection[] r20, boolean[] r21, SampleStream[] r22, boolean[] r23, long r24) {
        TrackSelection[] r3 = r20;
        int[] r4 = new int[r3.length];
        int[] r5 = new int[r3.length];
        int r6 = 0;
    L4:
        if (r6 >= r3.length) goto L19;
        SampleStream r7 = r22[r6];
        if (r7 != null) goto L8;
        int r8 = -1;
    L9:
        r4[r6] = r8;
        r5[r6] = -1;
        TrackSelection r9 = r3[r6];
        if (r9 == null) goto L18;
        TrackGroup r10 = r9.getTrackGroup();
        int r11 = 0;
    L12:
        MediaPeriod[] r12 = this.periods;
        if (r11 >= r12.length) goto L18;
        if (r12[r11].getTrackGroups().indexOf(r10) != (-1)) goto L16;
        r11 = r11 + 1;
        goto L12
    L16:
        r5[r6] = r11;
    L18:
        r6 = r6 + 1;
        goto L4
    L8:
        r8 = this.streamPeriodIndices.get(r7).intValue();
        goto L9
    L19:
        this.streamPeriodIndices.clear();
        int r13 = r3.length;
        SampleStream[] r14 = new SampleStream[r13];
        SampleStream[] r15 = new SampleStream[r3.length];
        TrackSelection[] r16 = new TrackSelection[r3.length];
        ArrayList r17 = new ArrayList(this.periods.length);
        long r18 = r24;
        int r19 = 0;
    L21:
        if (r19 >= this.periods.length) goto L61;
        int r110 = 0;
    L24:
        if (r110 >= r3.length) goto L33;
        TrackSelection r111 = null;
        if (r4[r110] != r19) goto L28;
        SampleStream r112 = r22[r110];
    L29:
        r15[r110] = r112;
        if (r5[r110] != r19) goto L32;
        r111 = r3[r110];
    L32:
        r16[r110] = r111;
        r110 = r110 + 1;
        goto L24
    L28:
        r112 = null;
        goto L29
    L33:
        int r25 = r19;
        long r113 = this.periods[r19].selectTracks(r16, r21, r15, r23, r18);
        if (r25 != 0) goto L37;
        r18 = r113;
    L38:
        int r26 = 0;
        boolean r114 = false;
    L40:
        if (r26 >= r3.length) goto L56;
        boolean r115 = true;
        if (r5[r26] != r25) goto L49;
        if (r15[r26] == null) goto L46;
        boolean r116 = true;
    L47:
        Assertions.checkState(r116);
        r14[r26] = r15[r26];
        this.streamPeriodIndices.put(r15[r26], Integer.valueOf(r25));
        r114 = true;
    L55:
        r26 = r26 + 1;
        r3 = r20;
        goto L40
    L46:
        r116 = false;
        goto L47
    L49:
        if (r4[r26] != r25) goto L55;
        if (r15[r26] == null) goto L54;
        r115 = false;
    L54:
        Assertions.checkState(r115);
        goto L55
    L56:
        if (r114 == false) goto L58;
        r17.add(this.periods[r25]);
    L58:
        r19 = r25 + 1;
        r3 = r20;
        goto L21
    L37:
        if (r113 == r18) goto L38;
        throw new IllegalStateException("Children enabled at different positions.");
    L61:
        System.arraycopy(r14, 0, r22, 0, r13);
        MediaPeriod[] r27 = new MediaPeriod[r17.size()];
        this.enabledPeriods = r27;
        r17.toArray(r27);
        this.compositeSequenceableLoader = this.compositeSequenceableLoaderFactory.createCompositeSequenceableLoader(this.enabledPeriods);
        return r18;
    }

    public void onContinueLoadingRequested(MediaPeriod r3) {
        this.callback.onContinueLoadingRequested(this);
    }
}
