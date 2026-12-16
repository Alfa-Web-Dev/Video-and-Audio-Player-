package com.mbridge.msdk.playercommon.exoplayer2.util;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.PlaybackParameters;

/* JADX INFO: loaded from: classes5.dex */
public final class StandaloneMediaClock implements MediaClock {
    private long baseElapsedMs;
    private long baseUs;
    private final Clock clock;
    private PlaybackParameters playbackParameters;
    private boolean started;

    public StandaloneMediaClock(Clock r3) {
        this.clock = r3;
        this.playbackParameters = PlaybackParameters.DEFAULT;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.util.MediaClock
    public PlaybackParameters getPlaybackParameters() {
        return this.playbackParameters;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.util.MediaClock
    public long getPositionUs() {
        long r3 = this.baseUs;
        if (this.started == false) goto L10;
        long r4 = this.clock.elapsedRealtime() - this.baseElapsedMs;
        PlaybackParameters r5 = this.playbackParameters;
        if (r5.speed != 1.0f) goto L9;
        long r6 = C.msToUs(r4);
    L8:
        return r3 + r6;
    L9:
        r6 = r5.getMediaTimeUsForPlayoutTimeMs(r4);
        goto L8
    L10:
        return r3;
    }

    public void resetPosition(long r3) {
        this.baseUs = r3;
        if (this.started == false) goto L6;
        this.baseElapsedMs = this.clock.elapsedRealtime();
        return;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.util.MediaClock
    public PlaybackParameters setPlaybackParameters(PlaybackParameters r3) {
        if (this.started == false) goto L5;
        resetPosition(getPositionUs());
    L5:
        this.playbackParameters = r3;
        return r3;
    }

    public void start() {
        if (this.started == true) goto L6;
        this.baseElapsedMs = this.clock.elapsedRealtime();
        this.started = true;
        return;
    }

    public void stop() {
        if (this.started == false) goto L6;
        resetPosition(getPositionUs());
        this.started = false;
        return;
    }
}
