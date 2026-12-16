package androidx.media3.effect;

import android.content.Context;
import androidx.annotation.FloatRange;
import androidx.media3.common.audio.SpeedProvider;
import androidx.media3.common.util.SpeedProviderUtil;
import androidx.media3.common.util.UnstableApi;
import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class SpeedChangeEffect implements GlEffect {
    private final SpeedProvider speedProvider;

    public SpeedChangeEffect(@FloatRange(from = 0.0d, fromInclusive = false) final float r3) {
        if (r3 <= 0.0f) goto L5;
        boolean r4 = true;
    L6:
        Preconditions.d(r4);
        this.speedProvider = new AnonymousClass1(this, r3);
        return;
    L5:
        r4 = false;
        goto L6
    }

    @Override // androidx.media3.common.Effect
    public long getDurationAfterEffectApplied(long r3) {
        return SpeedProviderUtil.getDurationAfterSpeedProviderApplied(this.speedProvider, r3);
    }

    @Override // androidx.media3.effect.GlEffect
    public boolean isNoOp(int r3, int r4) {
        if (this.speedProvider.getSpeed(0) == 1.0f) goto L5;
        return false;
    L5:
        if (this.speedProvider.getNextSpeedChangeTimeUs(0) != (-9223372036854775807L)) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // androidx.media3.effect.GlEffect
    public GlShaderProgram toGlShaderProgram(Context r3, boolean r4) {
        return new SpeedChangeShaderProgram(this.speedProvider);
    }

    public SpeedChangeEffect(SpeedProvider r3) {
        this.speedProvider = r3;
    }
}
