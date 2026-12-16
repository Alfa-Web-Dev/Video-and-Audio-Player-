package androidx.media3.effect;

import android.graphics.Matrix;
import androidx.media3.common.util.Size;
import androidx.media3.common.util.UnstableApi;
import com.google.common.base.Preconditions;
import com.google.errorprone.annotations.CanIgnoreReturnValue;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class ScaleAndRotateTransformation implements MatrixTransformation {
    private Matrix adjustedTransformationMatrix;
    public final float rotationDegrees;
    public final float scaleX;
    public final float scaleY;
    private final Matrix transformationMatrix;

    /* JADX INFO: renamed from: androidx.media3.effect.ScaleAndRotateTransformation$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static final class Builder {
        private float rotationDegrees;
        private float scaleX;
        private float scaleY;

        public Builder() {
            this.scaleX = 1.0f;
            this.scaleY = 1.0f;
            this.rotationDegrees = 0.0f;
        }

        public ScaleAndRotateTransformation build() {
            return new ScaleAndRotateTransformation(this.scaleX, this.scaleY, this.rotationDegrees, null);
        }

        @CanIgnoreReturnValue
        public Builder setRotationDegrees(float r3) {
            float r4 = r3 % 360.0f;
            this.rotationDegrees = r4;
            if (r4 >= 0.0f) goto L5;
            this.rotationDegrees = r4 + 360.0f;
        L5:
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setScale(float r3, float r4) {
            this.scaleX = r3;
            this.scaleY = r4;
            return this;
        }
    }

    /* synthetic */ ScaleAndRotateTransformation(float r3, float r4, float r5, AnonymousClass1 r6) {
        this(r3, r4, r5);
    }

    @Override // androidx.media3.effect.GlMatrixTransformation
    public Size configure(int r13, int r14) {
        if (r13 <= 0) goto L5;
        boolean r3 = true;
    L6:
        Preconditions.e(r3, "inputWidth must be positive");
        if (r14 <= 0) goto L9;
        boolean r4 = true;
    L10:
        Preconditions.e(r4, "inputHeight must be positive");
        this.adjustedTransformationMatrix = new Matrix(this.transformationMatrix);
        if (this.transformationMatrix.isIdentity() == true) goto L13;
        float r15 = r13;
        float r16 = r14;
        float r5 = r15 / r16;
        this.adjustedTransformationMatrix.preScale(r5, 1.0f);
        this.adjustedTransformationMatrix.postScale(1.0f / r5, 1.0f);
        float[][] r6 = {new float[]{-1.0f, -1.0f, 0.0f, 1.0f}, new float[]{-1.0f, 1.0f, 0.0f, 1.0f}, new float[]{1.0f, -1.0f, 0.0f, 1.0f}, new float[]{1.0f, 1.0f, 0.0f, 1.0f}};
        float r7 = Float.MIN_VALUE;
        int r9 = 0;
        float r8 = Float.MAX_VALUE;
        float r10 = Float.MAX_VALUE;
        float r11 = Float.MIN_VALUE;
    L15:
        if (r9 >= 4) goto L17;
        float[] r12 = r6[r9];
        this.adjustedTransformationMatrix.mapPoints(r12);
        r8 = Math.min(r8, r12[0]);
        r7 = Math.max(r7, r12[0]);
        r10 = Math.min(r10, r12[1]);
        r11 = Math.max(r11, r12[1]);
        r9 = r9 + 1;
        goto L15
    L17:
        float r17 = (r7 - r8) / 2.0f;
        float r18 = (r11 - r10) / 2.0f;
        this.adjustedTransformationMatrix.postScale(1.0f / r17, 1.0f / r18);
        return new Size(Math.round(r15 * r17), Math.round(r16 * r18));
    L13:
        return new Size(r13, r14);
    L9:
        r4 = false;
        goto L10
    L5:
        r3 = false;
        goto L6
    }

    @Override // androidx.media3.effect.MatrixTransformation
    public Matrix getMatrix(long r3) {
        return (Matrix) Preconditions.u(this.adjustedTransformationMatrix, "configure must be called first");
    }

    @Override // androidx.media3.effect.GlEffect
    public boolean isNoOp(int r3, int r4) {
        Size r5 = configure(r3, r4);
        if (((Matrix) Preconditions.t(this.adjustedTransformationMatrix)).isIdentity() == true) goto L5;
        return false;
    L5:
        if (r3 == r5.getWidth()) goto L7;
        return false;
    L7:
        if (r4 != r5.getHeight()) goto L13;
        return true;
    L13:
        return false;
    }

    private ScaleAndRotateTransformation(float r3, float r4, float r5) {
        this.scaleX = r3;
        this.scaleY = r4;
        this.rotationDegrees = r5;
        Matrix r6 = new Matrix();
        this.transformationMatrix = r6;
        r6.postScale(r3, r4);
        r6.postRotate(r5);
    }
}
