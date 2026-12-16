package com.mbridge.msdk.playercommon.exoplayer2.source;

import android.os.Handler;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.ExoPlayer;
import com.mbridge.msdk.playercommon.exoplayer2.Timeline;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
public abstract class BaseMediaSource implements MediaSource {
    private final MediaSourceEventListener.EventDispatcher eventDispatcher;
    private Object manifest;
    private ExoPlayer player;
    private final ArrayList<MediaSource.SourceInfoRefreshListener> sourceInfoListeners;
    private Timeline timeline;

    public BaseMediaSource() {
        this.sourceInfoListeners = new ArrayList(1);
        this.eventDispatcher = new MediaSourceEventListener.EventDispatcher();
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.source.MediaSource
    public final void addEventListener(Handler r3, MediaSourceEventListener r4) {
        this.eventDispatcher.addEventListener(r3, r4);
    }

    protected final MediaSourceEventListener.EventDispatcher createEventDispatcher(@Nullable MediaSource.MediaPeriodId r5) {
        return this.eventDispatcher.withParameters(0, r5, 0);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.source.MediaSource
    public final void prepareSource(ExoPlayer r3, boolean r4, MediaSource.SourceInfoRefreshListener r5) {
        ExoPlayer r6 = this.player;
        if (r6 == null) goto L7;
        if (r6 == r3) goto L7;
        boolean r7 = false;
    L8:
        Assertions.checkArgument(r7);
        this.sourceInfoListeners.add(r5);
        if (this.player != null) goto L12;
        this.player = r3;
        prepareSourceInternal(r3, r4);
        return;
    L12:
        Timeline r8 = this.timeline;
        if (r8 == null) goto L16;
        r5.onSourceInfoRefreshed(this, r8, this.manifest);
        return;
    L16:
        return;
    L7:
        r7 = true;
        goto L8
    }

    protected abstract void prepareSourceInternal(ExoPlayer r3, boolean r4);

    protected final void refreshSourceInfo(Timeline r3, @Nullable Object r4) {
        this.timeline = r3;
        this.manifest = r4;
        Iterator<MediaSource.SourceInfoRefreshListener> r5 = this.sourceInfoListeners.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        r5.next().onSourceInfoRefreshed(this, r3, r4);
        goto L4
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.source.MediaSource
    public final void releaseSource(MediaSource.SourceInfoRefreshListener r3) {
        this.sourceInfoListeners.remove(r3);
        if (this.sourceInfoListeners.isEmpty() == false) goto L6;
        this.player = null;
        this.timeline = null;
        this.manifest = null;
        releaseSourceInternal();
        return;
    }

    protected abstract void releaseSourceInternal();

    @Override // com.mbridge.msdk.playercommon.exoplayer2.source.MediaSource
    public final void removeEventListener(MediaSourceEventListener r3) {
        this.eventDispatcher.removeEventListener(r3);
    }

    protected final MediaSourceEventListener.EventDispatcher createEventDispatcher(MediaSource.MediaPeriodId r3, long r4) {
        if (r3 == null) goto L5;
        boolean r5 = true;
    L6:
        Assertions.checkArgument(r5);
        return this.eventDispatcher.withParameters(0, r3, r4);
    L5:
        r5 = false;
        goto L6
    }

    protected final MediaSourceEventListener.EventDispatcher createEventDispatcher(int r3, @Nullable MediaSource.MediaPeriodId r4, long r5) {
        return this.eventDispatcher.withParameters(r3, r4, r5);
    }
}
