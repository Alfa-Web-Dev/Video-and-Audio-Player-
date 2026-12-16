package androidx.media3.effect;

import android.content.Context;
import androidx.annotation.FloatRange;
import androidx.media3.common.VideoFrameProcessingException;
import androidx.media3.common.util.UnstableApi;
import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class AlphaScale implements GlEffect {
    private final float alphaScale;

    public AlphaScale(@FloatRange(from = 0.0d) float r3) {
        if (0.0f > r3) goto L5;
        boolean r4 = true;
    L6:
        Preconditions.d(r4);
        this.alphaScale = r3;
        return;
    L5:
        r4 = false;
        goto L6
    }

    @Override // androidx.media3.effect.GlEffect
    public boolean isNoOp(int r3, int r4) {
        if (this.alphaScale != 1.0f) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // androidx.media3.effect.GlEffect
    public /* bridge */ /* synthetic */ GlShaderProgram toGlShaderProgram(Context r3, boolean r4) throws VideoFrameProcessingException {
        return toGlShaderProgram(r3, r4);
    }

    @Override // androidx.media3.effect.GlEffect
    public AlphaScaleShaderProgram toGlShaderProgram(Context r3, boolean r4) throws VideoFrameProcessingException {
        return new AlphaScaleShaderProgram(r3, r4, this.alphaScale);
    }
}
