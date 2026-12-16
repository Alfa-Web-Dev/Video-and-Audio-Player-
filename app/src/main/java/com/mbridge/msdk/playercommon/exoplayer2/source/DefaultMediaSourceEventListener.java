package com.mbridge.msdk.playercommon.exoplayer2.source;

import androidx.annotation.Nullable;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public abstract class DefaultMediaSourceEventListener implements MediaSourceEventListener {
    public DefaultMediaSourceEventListener() {
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.source.MediaSourceEventListener
    public void onDownstreamFormatChanged(int r3, @Nullable MediaSource.MediaPeriodId r4, MediaSourceEventListener.MediaLoadData r5) {
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.source.MediaSourceEventListener
    public void onLoadCanceled(int r3, @Nullable MediaSource.MediaPeriodId r4, MediaSourceEventListener.LoadEventInfo r5, MediaSourceEventListener.MediaLoadData r6) {
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.source.MediaSourceEventListener
    public void onLoadCompleted(int r3, @Nullable MediaSource.MediaPeriodId r4, MediaSourceEventListener.LoadEventInfo r5, MediaSourceEventListener.MediaLoadData r6) {
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.source.MediaSourceEventListener
    public void onLoadError(int r3, @Nullable MediaSource.MediaPeriodId r4, MediaSourceEventListener.LoadEventInfo r5, MediaSourceEventListener.MediaLoadData r6, IOException r7, boolean r8) {
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.source.MediaSourceEventListener
    public void onLoadStarted(int r3, @Nullable MediaSource.MediaPeriodId r4, MediaSourceEventListener.LoadEventInfo r5, MediaSourceEventListener.MediaLoadData r6) {
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.source.MediaSourceEventListener
    public void onMediaPeriodCreated(int r3, MediaSource.MediaPeriodId r4) {
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.source.MediaSourceEventListener
    public void onMediaPeriodReleased(int r3, MediaSource.MediaPeriodId r4) {
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.source.MediaSourceEventListener
    public void onReadingStarted(int r3, MediaSource.MediaPeriodId r4) {
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.source.MediaSourceEventListener
    public void onUpstreamDiscarded(int r3, @Nullable MediaSource.MediaPeriodId r4, MediaSourceEventListener.MediaLoadData r5) {
    }
}
