package androidx.media3.effect;

import android.graphics.Matrix;
import androidx.media3.common.util.Size;
import androidx.media3.common.util.UnstableApi;
import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class Crop implements MatrixTransformation {
    private final float bottom;
    private final float left;
    private final float right;
    private final float top;
    private Matrix transformationMatrix;

    public Crop(float r7, float r8, float r9, float r10) {
        boolean r3 = false;
        if (r8 <= r7) goto L5;
        boolean r4 = true;
    L6:
        Preconditions.n(r4, "right value %s should be greater than left value %s", Float.valueOf(r8), Float.valueOf(r7));
        if (r10 <= r9) goto L9;
        r3 = true;
    L9:
        Preconditions.n(r3, "top value %s should be greater than bottom value %s", Float.valueOf(r10), Float.valueOf(r9));
        this.left = r7;
        this.right = r8;
        this.bottom = r9;
        this.top = r10;
        this.transformationMatrix = new Matrix();
        return;
    L5:
        r4 = false;
        goto L6
    }

    @Override // androidx.media3.effect.GlMatrixTransformation
    public Size configure(int r10, int r11) {
        boolean r3 = false;
        if (r10 <= 0) goto L5;
        boolean r4 = true;
    L6:
        Preconditions.e(r4, "inputWidth must be positive");
        if (r11 <= 0) goto L9;
        r3 = true;
    L9:
        Preconditions.e(r3, "inputHeight must be positive");
        Matrix r5 = new Matrix();
        this.transformationMatrix = r5;
        float r6 = this.left;
        if (r6 == (-1.0f)) goto L12;
    L19:
        float r7 = this.right;
        float r8 = (r7 - r6) / 2.0f;
        float r9 = this.top;
        float r12 = this.bottom;
        float r13 = (r9 - r12) / 2.0f;
        r5.postTranslate(-((r6 + r7) / 2.0f), -((r12 + r9) / 2.0f));
        this.transformationMatrix.postScale(1.0f / r8, 1.0f / r13);
        return new Size(Math.round(r10 * r8), Math.round(r11 * r13));
    L12:
        if (this.right != 1.0f) goto L19;
        if (this.bottom != (-1.0f)) goto L19;
        if (this.top != 1.0f) goto L19;
        return new Size(r10, r11);
    L5:
        r4 = false;
        goto L6
    }

    @Override // androidx.media3.effect.MatrixTransformation
    public Matrix getMatrix(long r3) {
        return (Matrix) Preconditions.u(this.transformationMatrix, "configure must be called first");
    }

    @Override // androidx.media3.effect.GlEffect
    public boolean isNoOp(int r3, int r4) {
        Size r5 = configure(r3, r4);
        if (((Matrix) Preconditions.t(this.transformationMatrix)).isIdentity() == true) goto L5;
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
}
