package com.inmobi.media.videoPlayer.model;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR\u001a\u0010\u0013\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u000fR\u001a\u0010\u0016\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001c\u001a\u00020\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001a\u0010\"\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\r\"\u0004\b$\u0010\u000fR\u001a\u0010%\u001a\u00020&X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*¨\u0006+"}, d2 = {"Lcom/inmobi/media/videoPlayer/model/HtmlVideoPlayerConfig;", "", "<init>", "()V", "videoViewPosition", "Lcom/inmobi/media/videoPlayer/model/VideoViewPosition;", "getVideoViewPosition", "()Lcom/inmobi/media/videoPlayer/model/VideoViewPosition;", "setVideoViewPosition", "(Lcom/inmobi/media/videoPlayer/model/VideoViewPosition;)V", "fullscreenEnabled", "", "getFullscreenEnabled", "()Z", "setFullscreenEnabled", "(Z)V", "muted", "getMuted", "setMuted", "autoplay", "getAutoplay", "setAutoplay", "trackPercentages", "Lcom/inmobi/media/videoPlayer/model/TrackPercentage;", "getTrackPercentages", "()Lcom/inmobi/media/videoPlayer/model/TrackPercentage;", "setTrackPercentages", "(Lcom/inmobi/media/videoPlayer/model/TrackPercentage;)V", "playbackInterval", "", "getPlaybackInterval", "()J", "setPlaybackInterval", "(J)V", "skippable", "getSkippable", "setSkippable", "skipOffset", "", "getSkipOffset", "()F", "setSkipOffset", "(F)V", "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HtmlVideoPlayerConfig {
    private boolean autoplay;
    private boolean fullscreenEnabled;
    private boolean muted;
    private long playbackInterval;
    private float skipOffset;
    private boolean skippable;

    @NotNull
    private TrackPercentage trackPercentages;

    @Nullable
    private VideoViewPosition videoViewPosition;

    public HtmlVideoPlayerConfig() {
        this.fullscreenEnabled = true;
        this.trackPercentages = new TrackPercentage();
        this.playbackInterval = 1000;
    }

    public final boolean getAutoplay() {
        return this.autoplay;
    }

    public final boolean getFullscreenEnabled() {
        return this.fullscreenEnabled;
    }

    public final boolean getMuted() {
        return this.muted;
    }

    public final long getPlaybackInterval() {
        return this.playbackInterval;
    }

    public final float getSkipOffset() {
        return this.skipOffset;
    }

    public final boolean getSkippable() {
        return this.skippable;
    }

    @NotNull
    public final TrackPercentage getTrackPercentages() {
        return this.trackPercentages;
    }

    @Nullable
    public final VideoViewPosition getVideoViewPosition() {
        return this.videoViewPosition;
    }

    public final void setAutoplay(boolean r3) {
        this.autoplay = r3;
    }

    public final void setFullscreenEnabled(boolean r3) {
        this.fullscreenEnabled = r3;
    }

    public final void setMuted(boolean r3) {
        this.muted = r3;
    }

    public final void setPlaybackInterval(long r3) {
        this.playbackInterval = r3;
    }

    public final void setSkipOffset(float r3) {
        this.skipOffset = r3;
    }

    public final void setSkippable(boolean r3) {
        this.skippable = r3;
    }

    public final void setTrackPercentages(@NotNull TrackPercentage r3) {
        Intrinsics.h(r3, "<set-?>");
        this.trackPercentages = r3;
    }

    public final void setVideoViewPosition(@Nullable VideoViewPosition r3) {
        this.videoViewPosition = r3;
    }
}
