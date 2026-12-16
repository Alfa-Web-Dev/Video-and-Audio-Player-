package androidx.media3.effect;

import android.opengl.Matrix;
import androidx.media3.common.OverlaySettings;
import androidx.media3.common.util.GlUtil;
import androidx.media3.common.util.Size;

/* JADX INFO: loaded from: classes2.dex */
final class SamplerOverlayMatrixProvider extends OverlayMatrixProvider {
    private final float[] transformationMatrixInv;

    public SamplerOverlayMatrixProvider() {
        this.transformationMatrixInv = GlUtil.create4x4IdentityMatrix();
    }

    @Override // androidx.media3.effect.OverlayMatrixProvider
    public float[] getTransformationMatrix(Size r3, OverlaySettings r4) {
        Matrix.invertM(this.transformationMatrixInv, 0, super.getTransformationMatrix(r3, r4), 0);
        return this.transformationMatrixInv;
    }
}
