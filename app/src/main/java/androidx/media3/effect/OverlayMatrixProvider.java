package androidx.media3.effect;

import android.opengl.Matrix;
import android.util.Pair;
import androidx.media3.common.OverlaySettings;
import androidx.media3.common.util.GlUtil;
import androidx.media3.common.util.Size;
import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
class OverlayMatrixProvider {
    protected static final int MATRIX_OFFSET = 0;
    private final float[] aspectRatioMatrix;
    private final float[] backgroundFrameAnchorMatrix;
    private Size backgroundSize;
    private final float[] overlayAspectRatioMatrix;
    private final float[] overlayAspectRatioMatrixInv;
    private final float[] overlayFrameAnchorMatrix;
    private final float[] rotateMatrix;
    private final float[] scaleMatrix;
    private final float[] scaleMatrixInv;
    private final float[] transformationMatrix;

    public OverlayMatrixProvider() {
        this.aspectRatioMatrix = GlUtil.create4x4IdentityMatrix();
        this.backgroundFrameAnchorMatrix = GlUtil.create4x4IdentityMatrix();
        this.overlayFrameAnchorMatrix = GlUtil.create4x4IdentityMatrix();
        this.rotateMatrix = GlUtil.create4x4IdentityMatrix();
        this.scaleMatrix = GlUtil.create4x4IdentityMatrix();
        this.scaleMatrixInv = GlUtil.create4x4IdentityMatrix();
        this.overlayAspectRatioMatrix = GlUtil.create4x4IdentityMatrix();
        this.overlayAspectRatioMatrixInv = GlUtil.create4x4IdentityMatrix();
        this.transformationMatrix = GlUtil.create4x4IdentityMatrix();
    }

    private void reset() {
        GlUtil.setToIdentity(this.aspectRatioMatrix);
        GlUtil.setToIdentity(this.backgroundFrameAnchorMatrix);
        GlUtil.setToIdentity(this.overlayFrameAnchorMatrix);
        GlUtil.setToIdentity(this.scaleMatrix);
        GlUtil.setToIdentity(this.scaleMatrixInv);
        GlUtil.setToIdentity(this.rotateMatrix);
        GlUtil.setToIdentity(this.overlayAspectRatioMatrix);
        GlUtil.setToIdentity(this.overlayAspectRatioMatrixInv);
        GlUtil.setToIdentity(this.transformationMatrix);
    }

    public void configure(Size r3) {
        this.backgroundSize = r3;
    }

    public float[] getTransformationMatrix(Size r18, OverlaySettings r19) {
        reset();
        Pair<Float, Float> r3 = r19.getBackgroundFrameAnchor();
        Matrix.translateM(this.backgroundFrameAnchorMatrix, 0, ((Float) r3.first).floatValue(), ((Float) r3.second).floatValue(), 0.0f);
        Preconditions.t(this.backgroundSize);
        Matrix.scaleM(this.aspectRatioMatrix, 0, r18.getWidth() / this.backgroundSize.getWidth(), r18.getHeight() / this.backgroundSize.getHeight(), 1.0f);
        Pair<Float, Float> r4 = r19.getScale();
        Matrix.scaleM(this.scaleMatrix, 0, ((Float) r4.first).floatValue(), ((Float) r4.second).floatValue(), 1.0f);
        Matrix.invertM(this.scaleMatrixInv, 0, this.scaleMatrix, 0);
        Pair<Float, Float> r5 = r19.getOverlayFrameAnchor();
        Matrix.translateM(this.overlayFrameAnchorMatrix, 0, ((Float) r5.first).floatValue() * (-1.0f), ((Float) r5.second).floatValue() * (-1.0f), 0.0f);
        Matrix.rotateM(this.rotateMatrix, 0, r19.getRotationDegrees(), 0.0f, 0.0f, 1.0f);
        Matrix.scaleM(this.overlayAspectRatioMatrix, 0, r18.getHeight() / r18.getWidth(), 1.0f, 1.0f);
        Matrix.invertM(this.overlayAspectRatioMatrixInv, 0, this.overlayAspectRatioMatrix, 0);
        float[] r6 = this.transformationMatrix;
        Matrix.multiplyMM(r6, 0, r6, 0, this.backgroundFrameAnchorMatrix, 0);
        float[] r11 = this.transformationMatrix;
        Matrix.multiplyMM(r11, 0, r11, 0, this.aspectRatioMatrix, 0);
        float[] r7 = this.transformationMatrix;
        Matrix.multiplyMM(r7, 0, r7, 0, this.scaleMatrix, 0);
        float[] r8 = this.transformationMatrix;
        Matrix.multiplyMM(r8, 0, r8, 0, this.overlayFrameAnchorMatrix, 0);
        float[] r9 = this.transformationMatrix;
        Matrix.multiplyMM(r9, 0, r9, 0, this.scaleMatrixInv, 0);
        float[] r10 = this.transformationMatrix;
        Matrix.multiplyMM(r10, 0, r10, 0, this.overlayAspectRatioMatrix, 0);
        float[] r12 = this.transformationMatrix;
        Matrix.multiplyMM(r12, 0, r12, 0, this.rotateMatrix, 0);
        float[] r13 = this.transformationMatrix;
        Matrix.multiplyMM(r13, 0, r13, 0, this.overlayAspectRatioMatrixInv, 0);
        float[] r14 = this.transformationMatrix;
        Matrix.multiplyMM(r14, 0, r14, 0, this.scaleMatrix, 0);
        return this.transformationMatrix;
    }
}
