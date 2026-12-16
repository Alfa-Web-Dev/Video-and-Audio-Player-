package com.mbridge.msdk.playercommon.exoplayer2;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.util.Clock;
import com.mbridge.msdk.playercommon.exoplayer2.util.MediaClock;
import com.mbridge.msdk.playercommon.exoplayer2.util.StandaloneMediaClock;

/* JADX INFO: loaded from: classes5.dex */
final class DefaultMediaClock implements MediaClock {
    private final PlaybackParameterListener listener;

    @Nullable
    private MediaClock rendererClock;

    @Nullable
    private Renderer rendererClockSource;
    private final StandaloneMediaClock standaloneMediaClock;

    public interface PlaybackParameterListener {
        void onPlaybackParametersChanged(PlaybackParameters r3);
    }

    public DefaultMediaClock(PlaybackParameterListener r3, Clock r4) {
        this.listener = r3;
        this.standaloneMediaClock = new StandaloneMediaClock(r4);
    }

    private void ensureSynced() {
        long r3 = this.rendererClock.getPositionUs();
        this.standaloneMediaClock.resetPosition(r3);
        PlaybackParameters r4 = this.rendererClock.getPlaybackParameters();
        if (r4.equals(this.standaloneMediaClock.getPlaybackParameters()) == true) goto L6;
        this.standaloneMediaClock.setPlaybackParameters(r4);
        this.listener.onPlaybackParametersChanged(r4);
        return;
    }

    private boolean isUsingRendererClock() {
        Renderer r3 = this.rendererClockSource;
        if (r3 != null) goto L5;
        return false;
    L5:
        if (r3.isEnded() == false) goto L7;
        return false;
    L7:
        if (this.rendererClockSource.isReady() == false) goto L9;
        return true;
    L9:
        if (this.rendererClockSource.hasReadStreamToEnd() == true) goto L16;
        return true;
    L16:
        return false;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.util.MediaClock
    public PlaybackParameters getPlaybackParameters() {
        MediaClock r3 = this.rendererClock;
        if (r3 == null) goto L7;
        return r3.getPlaybackParameters();
    L7:
        return this.standaloneMediaClock.getPlaybackParameters();
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.util.MediaClock
    public long getPositionUs() {
        if (isUsingRendererClock() == false) goto L7;
        return this.rendererClock.getPositionUs();
    L7:
        return this.standaloneMediaClock.getPositionUs();
    }

    public void onRendererDisabled(Renderer r3) {
        if (r3 != this.rendererClockSource) goto L6;
        this.rendererClock = null;
        this.rendererClockSource = null;
        return;
    }

    public void onRendererEnabled(Renderer r3) throws ExoPlaybackException {
        MediaClock r4 = r3.getMediaClock();
        if (r4 == null) goto L11;
        MediaClock r5 = this.rendererClock;
        if (r4 == r5) goto L12;
        if (r5 != null) goto L10;
        this.rendererClock = r4;
        this.rendererClockSource = r3;
        r4.setPlaybackParameters(this.standaloneMediaClock.getPlaybackParameters());
        ensureSynced();
        return;
    L10:
        throw ExoPlaybackException.createForUnexpected(new IllegalStateException("Multiple renderer media clocks enabled."));
    L12:
        return;
    }

    public void resetPosition(long r3) {
        this.standaloneMediaClock.resetPosition(r3);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.util.MediaClock
    public PlaybackParameters setPlaybackParameters(PlaybackParameters r3) {
        MediaClock r4 = this.rendererClock;
        if (r4 == null) goto L5;
        r3 = r4.setPlaybackParameters(r3);
    L5:
        this.standaloneMediaClock.setPlaybackParameters(r3);
        this.listener.onPlaybackParametersChanged(r3);
        return r3;
    }

    public void start() {
        this.standaloneMediaClock.start();
    }

    public void stop() {
        this.standaloneMediaClock.stop();
    }

    public long syncAndGetPositionUs() {
        if (isUsingRendererClock() == false) goto L7;
        ensureSynced();
        return this.rendererClock.getPositionUs();
    L7:
        return this.standaloneMediaClock.getPositionUs();
    }
}
