package com.inmobi.media.videoPlayer.model;

import androidx.annotation.Keep;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.inmobi.media.EnumC3007j8;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001e\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0013\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001a\u0010\u001f\u001a\u00020\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0017\"\u0004\b!\u0010\u0019¨\u0006\""}, d2 = {"Lcom/inmobi/media/videoPlayer/model/HtmlVideoPlaybackState;", "", "<init>", "()V", TypedValues.TransitionType.S_DURATION, "", "getDuration", "()F", "setDuration", "(F)V", "time", "getTime", "setTime", "latency", "", "getLatency", "()Ljava/lang/Long;", "setLatency", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "videoUrl", "", "getVideoUrl", "()Ljava/lang/String;", "setVideoUrl", "(Ljava/lang/String;)V", "isMuted", "", "()Z", "setMuted", "(Z)V", "state", "getState", "setState", "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HtmlVideoPlaybackState {
    private float duration;
    private boolean isMuted;

    @Nullable
    private Long latency;

    @NotNull
    private String state;
    private float time;

    @Nullable
    private String videoUrl;

    public HtmlVideoPlaybackState() {
        EnumC3007j8[] r3 = EnumC3007j8.f48503a;
        this.state = "loading";
    }

    public final float getDuration() {
        return this.duration;
    }

    @Nullable
    public final Long getLatency() {
        return this.latency;
    }

    @NotNull
    public final String getState() {
        return this.state;
    }

    public final float getTime() {
        return this.time;
    }

    @Nullable
    public final String getVideoUrl() {
        return this.videoUrl;
    }

    public final boolean isMuted() {
        return this.isMuted;
    }

    public final void setDuration(float r3) {
        this.duration = r3;
    }

    public final void setLatency(@Nullable Long r3) {
        this.latency = r3;
    }

    public final void setMuted(boolean r3) {
        this.isMuted = r3;
    }

    public final void setState(@NotNull String r3) {
        Intrinsics.h(r3, "<set-?>");
        this.state = r3;
    }

    public final void setTime(float r3) {
        this.time = r3;
    }

    public final void setVideoUrl(@Nullable String r3) {
        this.videoUrl = r3;
    }
}
