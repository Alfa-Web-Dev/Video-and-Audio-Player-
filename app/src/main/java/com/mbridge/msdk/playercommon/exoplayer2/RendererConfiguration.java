package com.mbridge.msdk.playercommon.exoplayer2;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class RendererConfiguration {
    public static final RendererConfiguration DEFAULT = null;
    public final int tunnelingAudioSessionId;

    static {
        DEFAULT = new RendererConfiguration(0);
    }

    public RendererConfiguration(int r3) {
        this.tunnelingAudioSessionId = r3;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L13:
        return false;
    L8:
        if (RendererConfiguration.class != r5.getClass()) goto L13;
        if (this.tunnelingAudioSessionId != ((RendererConfiguration) r5).tunnelingAudioSessionId) goto L13;
        return true;
    }

    public int hashCode() {
        return this.tunnelingAudioSessionId;
    }
}
