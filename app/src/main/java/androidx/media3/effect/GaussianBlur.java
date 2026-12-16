package androidx.media3.effect;

import androidx.annotation.FloatRange;
import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class GaussianBlur extends SeparableConvolution {
    private final float numStandardDeviations;
    private final float sigma;

    public GaussianBlur(@FloatRange(from = 0.0d, fromInclusive = false) float r3, @FloatRange(from = 0.0d, fromInclusive = false) float r4) {
        this.sigma = r3;
        this.numStandardDeviations = r4;
    }

    @Override // androidx.media3.effect.SeparableConvolution
    public ConvolutionFunction1D getConvolution(long r3) {
        return new GaussianFunction(this.sigma, this.numStandardDeviations);
    }

    public GaussianBlur(float r3) {
        this(r3, 2.0f);
    }
}
