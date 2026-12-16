package androidx.media3.effect;

import androidx.annotation.Nullable;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class ScaledLanczosFunction implements ConvolutionFunction1D {
    private final float radius;
    private final float scale;

    public ScaledLanczosFunction(float r3, float r4) {
        this.radius = r3;
        this.scale = r4;
    }

    @Override // androidx.media3.effect.ConvolutionFunction1D
    public float domainEnd() {
        return this.radius / this.scale;
    }

    @Override // androidx.media3.effect.ConvolutionFunction1D
    public float domainStart() {
        return (-this.radius) / this.scale;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof ScaledLanczosFunction) == true) goto L8;
        return false;
    L8:
        ScaledLanczosFunction r6 = (ScaledLanczosFunction) r5;
        if (Float.compare(r6.radius, this.radius) == 0) goto L11;
    L13:
        return false;
    L11:
        if (Float.compare(r6.scale, this.scale) != 0) goto L13;
        return true;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{Float.valueOf(this.radius), Float.valueOf(this.scale)});
    }

    @Override // androidx.media3.effect.ConvolutionFunction1D
    public float value(float r9) {
        float r10 = r9 * this.scale;
        if (Math.abs(r10) >= 1.0E-5d) goto L6;
        return 1.0f;
    L6:
        float r3 = Math.abs(r10);
        float r4 = this.radius;
        if (r3 <= r4) goto L10;
        return 0.0f;
    L10:
        double r5 = r10;
        double r6 = 3.141592653589793d * r5;
        return (float) (((((double) r4) * Math.sin(r6)) * Math.sin(r6 / ((double) this.radius))) / ((9.869604401089358d * r5) * r5));
    }
}
