package androidx.media3.effect;

import androidx.annotation.FloatRange;
import androidx.annotation.Nullable;
import androidx.media3.common.util.UnstableApi;
import com.google.common.base.Preconditions;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class GaussianFunction implements ConvolutionFunction1D {
    private final float numStdDev;
    private final float sigma;

    public GaussianFunction(@FloatRange(from = 0.0d, fromInclusive = false) float r3, @FloatRange(from = 0.0d, fromInclusive = false) float r4) {
        if (r3 > 0.0f) goto L5;
    L7:
        boolean r5 = false;
    L8:
        Preconditions.d(r5);
        this.sigma = r3;
        this.numStdDev = r4;
        return;
    L5:
        if (r4 <= 0.0f) goto L7;
        r5 = true;
        goto L8
    }

    @Override // androidx.media3.effect.ConvolutionFunction1D
    public float domainEnd() {
        return this.numStdDev * this.sigma;
    }

    @Override // androidx.media3.effect.ConvolutionFunction1D
    public float domainStart() {
        return (-this.numStdDev) * this.sigma;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof GaussianFunction) == true) goto L8;
        return false;
    L8:
        GaussianFunction r6 = (GaussianFunction) r5;
        if (Float.compare(r6.sigma, this.sigma) == 0) goto L11;
    L13:
        return false;
    L11:
        if (Float.compare(r6.numStdDev, this.numStdDev) != 0) goto L13;
        return true;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{Float.valueOf(this.sigma), Float.valueOf(this.numStdDev)});
    }

    @Override // androidx.media3.effect.ConvolutionFunction1D
    public float value(float r5) {
        float r3 = Math.abs(r5);
        float r4 = this.numStdDev;
        float r6 = this.sigma;
        if (r3 <= (r4 * r6)) goto L6;
        return 0.0f;
    L6:
        float r7 = r5 / r6;
        return (float) ((Math.exp(((-r7) * r7) / 2.0f) / Math.sqrt(6.283185307179586d)) / ((double) this.sigma));
    }
}
