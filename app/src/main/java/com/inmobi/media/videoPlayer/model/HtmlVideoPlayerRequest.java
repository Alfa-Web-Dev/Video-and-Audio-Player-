package com.inmobi.media.videoPlayer.model;

import androidx.annotation.Keep;
import androidx.media3.common.C;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR \u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\b\"\u0004\b\u001f\u0010\n¨\u0006 "}, d2 = {"Lcom/inmobi/media/videoPlayer/model/HtmlVideoPlayerRequest;", "", "<init>", "()V", "videoFiles", "", "Lcom/inmobi/media/videoPlayer/model/HtmlVideoFile;", "getVideoFiles", "()Ljava/util/List;", "setVideoFiles", "(Ljava/util/List;)V", "isCache", "", "()Z", "setCache", "(Z)V", "loadTimeout", "", "getLoadTimeout", "()J", "setLoadTimeout", "(J)V", "config", "Lcom/inmobi/media/videoPlayer/model/HtmlVideoPlayerConfig;", "getConfig", "()Lcom/inmobi/media/videoPlayer/model/HtmlVideoPlayerConfig;", "setConfig", "(Lcom/inmobi/media/videoPlayer/model/HtmlVideoPlayerConfig;)V", "omidTrackers", "Lcom/inmobi/media/videoPlayer/model/HtmlOmidTracker;", "getOmidTrackers", "setOmidTrackers", "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HtmlVideoPlayerRequest {

    @NotNull
    private HtmlVideoPlayerConfig config;
    private boolean isCache;
    private long loadTimeout;

    @NotNull
    private List<HtmlOmidTracker> omidTrackers;

    @NotNull
    private List<HtmlVideoFile> videoFiles;

    public HtmlVideoPlayerRequest() {
        this.videoFiles = CollectionsKt.n();
        this.loadTimeout = C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS;
        this.config = new HtmlVideoPlayerConfig();
        this.omidTrackers = CollectionsKt.n();
    }

    @NotNull
    public final HtmlVideoPlayerConfig getConfig() {
        return this.config;
    }

    public final long getLoadTimeout() {
        return this.loadTimeout;
    }

    @NotNull
    public final List<HtmlOmidTracker> getOmidTrackers() {
        return this.omidTrackers;
    }

    @NotNull
    public final List<HtmlVideoFile> getVideoFiles() {
        return this.videoFiles;
    }

    public final boolean isCache() {
        return this.isCache;
    }

    public final void setCache(boolean r3) {
        this.isCache = r3;
    }

    public final void setConfig(@NotNull HtmlVideoPlayerConfig r3) {
        Intrinsics.h(r3, "<set-?>");
        this.config = r3;
    }

    public final void setLoadTimeout(long r3) {
        this.loadTimeout = r3;
    }

    public final void setOmidTrackers(@NotNull List<HtmlOmidTracker> r3) {
        Intrinsics.h(r3, "<set-?>");
        this.omidTrackers = r3;
    }

    public final void setVideoFiles(@NotNull List<HtmlVideoFile> r3) {
        Intrinsics.h(r3, "<set-?>");
        this.videoFiles = r3;
    }
}
