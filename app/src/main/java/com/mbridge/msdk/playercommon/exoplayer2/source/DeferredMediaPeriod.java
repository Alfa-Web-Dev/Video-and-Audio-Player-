package com.mbridge.msdk.playercommon.exoplayer2.source;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.SeekParameters;
import com.mbridge.msdk.playercommon.exoplayer2.trackselection.TrackSelection;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.Allocator;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public final class DeferredMediaPeriod implements MediaPeriod, MediaPeriod.Callback {
    private final Allocator allocator;
    private MediaPeriod.Callback callback;
    public final MediaSource.MediaPeriodId id;

    @Nullable
    private PrepareErrorListener listener;
    private MediaPeriod mediaPeriod;
    public final MediaSource mediaSource;
    private boolean notifiedPrepareError;
    private long preparePositionOverrideUs;
    private long preparePositionUs;

    public interface PrepareErrorListener {
        void onPrepareError(MediaSource.MediaPeriodId r3, IOException r4);
    }

    public DeferredMediaPeriod(MediaSource r3, MediaSource.MediaPeriodId r4, Allocator r5) {
        this.id = r4;
        this.allocator = r5;
        this.mediaSource = r3;
        this.preparePositionOverrideUs = -9223372036854775807L;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.source.MediaPeriod, com.mbridge.msdk.playercommon.exoplayer2.source.SequenceableLoader
    public boolean continueLoading(long r3) {
        MediaPeriod r4 = this.mediaPeriod;
        if (r4 != null) goto L5;
        return false;
    L5:
        if (r4.continueLoading(r3) == false) goto L10;
        return true;
    L10:
        return false;
    }

    public void createPeriod() {
        MediaPeriod r3 = this.mediaSource.createPeriod(this.id, this.allocator);
        this.mediaPeriod = r3;
        if (this.callback == null) goto L6;
        r3.prepare(this, this.preparePositionUs);
        return;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.source.MediaPeriod
    public void discardBuffer(long r3, boolean r4) {
        this.mediaPeriod.discardBuffer(r3, r4);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.source.MediaPeriod
    public long getAdjustedSeekPositionUs(long r3, SeekParameters r4) {
        return this.mediaPeriod.getAdjustedSeekPositionUs(r3, r4);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.source.MediaPeriod, com.mbridge.msdk.playercommon.exoplayer2.source.SequenceableLoader
    public long getBufferedPositionUs() {
        return this.mediaPeriod.getBufferedPositionUs();
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.source.MediaPeriod, com.mbridge.msdk.playercommon.exoplayer2.source.SequenceableLoader
    public long getNextLoadPositionUs() {
        return this.mediaPeriod.getNextLoadPositionUs();
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.source.MediaPeriod
    public TrackGroupArray getTrackGroups() {
        return this.mediaPeriod.getTrackGroups();
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.source.MediaPeriod
    public void maybeThrowPrepareError() throws IOException {
        MediaPeriod r3 = this.mediaPeriod;     // Catch: IOException -> L6
        if (r3 == null) goto L8;
        r3.maybeThrowPrepareError();     // Catch: IOException -> L6
        return;
    L8:
        this.mediaSource.maybeThrowSourceInfoRefreshError();     // Catch: IOException -> L6
        return;
    L6:
        e = move-exception;
        PrepareErrorListener r4 = this.listener;
        if (r4 != null) goto L13;
        throw e;
    L13:
        if (this.notifiedPrepareError == true) goto L18;
        this.notifiedPrepareError = true;
        r4.onPrepareError(this.id, e);
        return;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.source.SequenceableLoader.Callback
    public /* bridge */ /* synthetic */ void onContinueLoadingRequested(SequenceableLoader r3) {
        onContinueLoadingRequested((MediaPeriod) r3);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.source.MediaPeriod.Callback
    public void onPrepared(MediaPeriod r3) {
        this.callback.onPrepared(this);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.source.MediaPeriod
    public void prepare(MediaPeriod.Callback r3, long r4) {
        this.callback = r3;
        this.preparePositionUs = r4;
        MediaPeriod r5 = this.mediaPeriod;
        if (r5 == null) goto L6;
        r5.prepare(this, r4);
        return;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.source.MediaPeriod
    public long readDiscontinuity() {
        return this.mediaPeriod.readDiscontinuity();
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.source.MediaPeriod, com.mbridge.msdk.playercommon.exoplayer2.source.SequenceableLoader
    public void reevaluateBuffer(long r3) {
        this.mediaPeriod.reevaluateBuffer(r3);
    }

    public void releasePeriod() {
        MediaPeriod r3 = this.mediaPeriod;
        if (r3 == null) goto L6;
        this.mediaSource.releasePeriod(r3);
        return;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.source.MediaPeriod
    public long seekToUs(long r3) {
        return this.mediaPeriod.seekToUs(r3);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.source.MediaPeriod
    public long selectTracks(TrackSelection[] r13, boolean[] r14, SampleStream[] r15, boolean[] r16, long r17) {
        long r3 = this.preparePositionOverrideUs;
        if (r3 != (-9223372036854775807L)) goto L5;
    L7:
        long r10 = r17;
    L9:
        return this.mediaPeriod.selectTracks(r13, r14, r15, r16, r10);
    L5:
        if (r17 != 0) goto L7;
        this.preparePositionOverrideUs = -9223372036854775807L;
        r10 = r3;
        goto L9
    }

    public void setDefaultPreparePositionUs(long r5) {
        if (this.preparePositionUs == 0) goto L5;
        return;
    L5:
        if (r5 == 0) goto L9;
        this.preparePositionOverrideUs = r5;
        this.preparePositionUs = r5;
        return;
    }

    public void setPrepareErrorListener(PrepareErrorListener r3) {
        this.listener = r3;
    }

    public void onContinueLoadingRequested(MediaPeriod r3) {
        this.callback.onContinueLoadingRequested(this);
    }
}
