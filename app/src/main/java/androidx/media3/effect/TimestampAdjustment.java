package androidx.media3.effect;

import android.content.Context;
import androidx.media3.common.audio.SpeedProvider;
import androidx.media3.common.util.SpeedProviderUtil;
import androidx.media3.common.util.TimestampConsumer;
import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class TimestampAdjustment implements GlEffect {
    public final SpeedProvider speedProvider;
    public final TimestampMap timestampMap;

    public interface TimestampMap {
        void calculateOutputTimeUs(long r3, TimestampConsumer r4);
    }

    public TimestampAdjustment(TimestampMap r3, SpeedProvider r4) {
        this.timestampMap = r3;
        this.speedProvider = r4;
    }

    @Override // androidx.media3.common.Effect
    public long getDurationAfterEffectApplied(long r3) {
        return SpeedProviderUtil.getDurationAfterSpeedProviderApplied(this.speedProvider, r3);
    }

    @Override // androidx.media3.effect.GlEffect
    public GlShaderProgram toGlShaderProgram(Context r3, boolean r4) {
        return new TimestampAdjustmentShaderProgram(this.timestampMap);
    }
}
