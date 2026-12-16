package androidx.media3.transformer;

import android.content.Context;
import androidx.annotation.Nullable;
import androidx.media3.common.audio.SpeedProvider;
import androidx.media3.common.util.SpeedProviderUtil;
import androidx.media3.effect.GlEffect;
import androidx.media3.effect.GlShaderProgram;
import androidx.media3.effect.PassthroughShaderProgram;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
class InactiveTimestampAdjustment implements GlEffect {
    public final SpeedProvider speedProvider;

    public InactiveTimestampAdjustment(SpeedProvider r3) {
        this.speedProvider = r3;
    }

    public boolean equals(@Nullable Object r3) {
        if ((r3 instanceof InactiveTimestampAdjustment) == true) goto L7;
        return false;
    L7:
        return Objects.equals(this.speedProvider, ((InactiveTimestampAdjustment) r3).speedProvider);
    }

    @Override // androidx.media3.common.Effect
    public long getDurationAfterEffectApplied(long r3) {
        return SpeedProviderUtil.getDurationAfterSpeedProviderApplied(this.speedProvider, r3);
    }

    public int hashCode() {
        return this.speedProvider.hashCode() + 17;
    }

    @Override // androidx.media3.effect.GlEffect
    public boolean isNoOp(int r3, int r4) {
        return true;
    }

    @Override // androidx.media3.effect.GlEffect
    public GlShaderProgram toGlShaderProgram(Context r3, boolean r4) {
        return new PassthroughShaderProgram();
    }
}
