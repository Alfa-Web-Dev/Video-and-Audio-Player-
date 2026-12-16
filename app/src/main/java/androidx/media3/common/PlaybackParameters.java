package androidx.media3.common;

import android.os.Bundle;
import androidx.annotation.CheckResult;
import androidx.annotation.FloatRange;
import androidx.annotation.Nullable;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
public final class PlaybackParameters {
    public static final PlaybackParameters DEFAULT = null;
    private static final String FIELD_PITCH = null;
    private static final String FIELD_SPEED = null;
    public final float pitch;
    private final int scaledUsPerMs;
    public final float speed;

    static {
        DEFAULT = new PlaybackParameters(1.0f);
        FIELD_SPEED = Util.intToStringMaxRadix(0);
        FIELD_PITCH = Util.intToStringMaxRadix(1);
    }

    public PlaybackParameters(@FloatRange(from = 0.0d, fromInclusive = false) float r3) {
        this(r3, 1.0f);
    }

    @UnstableApi
    public static PlaybackParameters fromBundle(Bundle r3) {
        return new PlaybackParameters(r3.getFloat(FIELD_SPEED, 1.0f), r3.getFloat(FIELD_PITCH, 1.0f));
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L15:
        return false;
    L8:
        if (PlaybackParameters.class != r5.getClass()) goto L15;
        PlaybackParameters r6 = (PlaybackParameters) r5;
        if (this.speed != r6.speed) goto L15;
        if (this.pitch != r6.pitch) goto L15;
        return true;
    }

    @UnstableApi
    public long getMediaTimeUsForPlayoutTimeMs(long r3) {
        return r3 * ((long) this.scaledUsPerMs);
    }

    public int hashCode() {
        return ((527 + Float.floatToRawIntBits(this.speed)) * 31) + Float.floatToRawIntBits(this.pitch);
    }

    @UnstableApi
    public Bundle toBundle() {
        Bundle r3 = new Bundle();
        r3.putFloat(FIELD_SPEED, this.speed);
        r3.putFloat(FIELD_PITCH, this.pitch);
        return r3;
    }

    public String toString() {
        return Util.formatInvariant("PlaybackParameters(speed=%.2f, pitch=%.2f)", new Object[]{Float.valueOf(this.speed), Float.valueOf(this.pitch)});
    }

    @CheckResult
    @UnstableApi
    public PlaybackParameters withPitch(@FloatRange(from = 0.0d, fromInclusive = false) float r3) {
        return new PlaybackParameters(this.speed, r3);
    }

    @CheckResult
    public PlaybackParameters withSpeed(@FloatRange(from = 0.0d, fromInclusive = false) float r3) {
        return new PlaybackParameters(r3, this.pitch);
    }

    public PlaybackParameters(@FloatRange(from = 0.0d, fromInclusive = false) float r5, @FloatRange(from = 0.0d, fromInclusive = false) float r6) {
        boolean r3 = false;
        if (r5 <= 0.0f) goto L5;
        boolean r4 = true;
    L6:
        Preconditions.d(r4);
        if (r6 <= 0.0f) goto L9;
        r3 = true;
    L9:
        Preconditions.d(r3);
        this.speed = r5;
        this.pitch = r6;
        this.scaledUsPerMs = Math.round(r5 * 1000.0f);
        return;
    L5:
        r4 = false;
        goto L6
    }
}
