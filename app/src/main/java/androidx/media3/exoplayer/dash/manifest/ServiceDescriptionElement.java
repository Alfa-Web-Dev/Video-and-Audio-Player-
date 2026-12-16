package androidx.media3.exoplayer.dash.manifest;

import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class ServiceDescriptionElement {
    public final long maxOffsetMs;
    public final float maxPlaybackSpeed;
    public final long minOffsetMs;
    public final float minPlaybackSpeed;
    public final long targetOffsetMs;

    public ServiceDescriptionElement(long r3, long r4, long r5, float r7, float r8) {
        this.targetOffsetMs = r3;
        this.minOffsetMs = r4;
        this.maxOffsetMs = r5;
        this.minPlaybackSpeed = r7;
        this.maxPlaybackSpeed = r8;
    }
}
