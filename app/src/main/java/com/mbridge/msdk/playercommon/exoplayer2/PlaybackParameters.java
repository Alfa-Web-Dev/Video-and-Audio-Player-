package com.mbridge.msdk.playercommon.exoplayer2;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;

/* JADX INFO: loaded from: classes5.dex */
public final class PlaybackParameters {
    public static final PlaybackParameters DEFAULT = null;
    public final float pitch;
    private final int scaledUsPerMs;
    public final boolean skipSilence;
    public final float speed;

    static {
        DEFAULT = new PlaybackParameters(1.0f);
    }

    public PlaybackParameters(float r3) {
        this(r3, 1.0f, false);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L17:
        return false;
    L8:
        if (PlaybackParameters.class != r5.getClass()) goto L17;
        PlaybackParameters r6 = (PlaybackParameters) r5;
        if (this.speed != r6.speed) goto L17;
        if (this.pitch != r6.pitch) goto L17;
        if (this.skipSilence != r6.skipSilence) goto L17;
        return true;
    }

    public long getMediaTimeUsForPlayoutTimeMs(long r3) {
        return r3 * ((long) this.scaledUsPerMs);
    }

    public int hashCode() {
        return ((((Float.floatToRawIntBits(this.speed) + 527) * 31) + Float.floatToRawIntBits(this.pitch)) * 31) + (this.skipSilence ? 1 : 0);
    }

    public PlaybackParameters(float r3, float r4) {
        this(r3, r4, false);
    }

    public PlaybackParameters(float r5, float r6, boolean r7) {
        boolean r3 = false;
        if (r5 <= 0.0f) goto L5;
        boolean r4 = true;
    L6:
        Assertions.checkArgument(r4);
        if (r6 <= 0.0f) goto L9;
        r3 = true;
    L9:
        Assertions.checkArgument(r3);
        this.speed = r5;
        this.pitch = r6;
        this.skipSilence = r7;
        this.scaledUsPerMs = Math.round(r5 * 1000.0f);
        return;
    L5:
        r4 = false;
        goto L6
    }
}
