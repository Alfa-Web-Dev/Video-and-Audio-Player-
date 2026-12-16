package androidx.media3.effect;

import android.content.Context;
import androidx.media3.common.VideoFrameProcessingException;
import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public abstract class SeparableConvolution implements GlEffect {
    private final float scaleHeight;
    private final float scaleWidth;

    public SeparableConvolution() {
        this(1.0f, 1.0f);
    }

    public abstract ConvolutionFunction1D getConvolution(long r3);

    @Override // androidx.media3.effect.GlEffect
    public GlShaderProgram toGlShaderProgram(Context r7, boolean r8) throws VideoFrameProcessingException {
        return new SeparableConvolutionShaderProgram(r7, r8, this, this.scaleWidth, this.scaleHeight);
    }

    public SeparableConvolution(float r3, float r4) {
        this.scaleWidth = r3;
        this.scaleHeight = r4;
    }
}
