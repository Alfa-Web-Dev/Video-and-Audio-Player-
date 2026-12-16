package androidx.media3.effect;

import android.content.Context;
import androidx.annotation.FloatRange;
import androidx.media3.common.VideoFrameProcessingException;
import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class GaussianBlurWithFrameOverlaid extends SeparableConvolution {
    private final float numStandardDeviations;
    private final float scaleSharpX;
    private final float scaleSharpY;
    private final float sigma;

    public GaussianBlurWithFrameOverlaid(@FloatRange(from = 0.0d, fromInclusive = false) float r3, @FloatRange(from = 0.0d, fromInclusive = false) float r4, float r5, float r6) {
        this.sigma = r3;
        this.numStandardDeviations = r4;
        this.scaleSharpX = r5;
        this.scaleSharpY = r6;
    }

    @Override // androidx.media3.effect.SeparableConvolution
    public ConvolutionFunction1D getConvolution(long r3) {
        return new GaussianFunction(this.sigma, this.numStandardDeviations);
    }

    @Override // androidx.media3.effect.SeparableConvolution, androidx.media3.effect.GlEffect
    public GlShaderProgram toGlShaderProgram(Context r7, boolean r8) throws VideoFrameProcessingException {
        return new SharpSeparableConvolutionShaderProgram(r7, r8, this, this.scaleSharpX, this.scaleSharpY);
    }

    public GaussianBlurWithFrameOverlaid(float r3, float r4, float r5) {
        this(r3, 2.0f, r4, r5);
    }
}
