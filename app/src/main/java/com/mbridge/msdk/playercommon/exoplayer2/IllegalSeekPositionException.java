package com.mbridge.msdk.playercommon.exoplayer2;

/* JADX INFO: loaded from: classes5.dex */
public final class IllegalSeekPositionException extends IllegalStateException {
    public final long positionMs;
    public final Timeline timeline;
    public final int windowIndex;

    public IllegalSeekPositionException(Timeline r3, int r4, long r5) {
        this.timeline = r3;
        this.windowIndex = r4;
        this.positionMs = r5;
    }
}
