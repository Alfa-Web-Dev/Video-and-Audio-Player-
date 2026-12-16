package androidx.media3.effect;

import android.opengl.Matrix;
import androidx.annotation.FloatRange;
import androidx.media3.common.util.GlUtil;
import androidx.media3.common.util.UnstableApi;
import com.google.common.base.Preconditions;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class RgbAdjustment implements RgbMatrix {
    private final float[] rgbMatrix;

    /* JADX INFO: renamed from: androidx.media3.effect.RgbAdjustment$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static final class Builder {
        private float blueScale;
        private float greenScale;
        private float redScale;

        public Builder() {
            this.redScale = 1.0f;
            this.greenScale = 1.0f;
            this.blueScale = 1.0f;
        }

        public RgbAdjustment build() {
            float[] r3 = GlUtil.create4x4IdentityMatrix();
            Matrix.scaleM(r3, 0, this.redScale, this.greenScale, this.blueScale);
            return new RgbAdjustment(r3, null);
        }

        @CanIgnoreReturnValue
        public Builder setBlueScale(@FloatRange(from = 0.0d) float r3) {
            if (0.0f > r3) goto L5;
            boolean r4 = true;
        L6:
            Preconditions.e(r4, "Blue scale needs to be non-negative.");
            this.blueScale = r3;
            return this;
        L5:
            r4 = false;
            goto L6
        }

        @CanIgnoreReturnValue
        public Builder setGreenScale(@FloatRange(from = 0.0d) float r3) {
            if (0.0f > r3) goto L5;
            boolean r4 = true;
        L6:
            Preconditions.e(r4, "Green scale needs to be non-negative.");
            this.greenScale = r3;
            return this;
        L5:
            r4 = false;
            goto L6
        }

        @CanIgnoreReturnValue
        public Builder setRedScale(@FloatRange(from = 0.0d) float r3) {
            if (0.0f > r3) goto L5;
            boolean r4 = true;
        L6:
            Preconditions.e(r4, "Red scale needs to be non-negative.");
            this.redScale = r3;
            return this;
        L5:
            r4 = false;
            goto L6
        }
    }

    /* synthetic */ RgbAdjustment(float[] r3, AnonymousClass1 r4) {
        this(r3);
    }

    @Override // androidx.media3.effect.RgbMatrix
    public float[] getMatrix(long r3, boolean r4) {
        return this.rgbMatrix;
    }

    @Override // androidx.media3.effect.GlEffect
    public boolean isNoOp(int r3, int r4) {
        return Arrays.equals(this.rgbMatrix, GlUtil.create4x4IdentityMatrix());
    }

    private RgbAdjustment(float[] r3) {
        this.rgbMatrix = r3;
    }
}
