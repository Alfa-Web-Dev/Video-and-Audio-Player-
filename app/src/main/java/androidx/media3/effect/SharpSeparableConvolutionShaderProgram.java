package androidx.media3.effect;

import android.content.Context;
import android.graphics.Matrix;
import androidx.media3.common.GlTextureInfo;
import androidx.media3.common.VideoFrameProcessingException;
import androidx.media3.common.util.GlProgram;
import androidx.media3.common.util.GlUtil;

/* JADX INFO: loaded from: classes2.dex */
final class SharpSeparableConvolutionShaderProgram extends SeparableConvolutionShaderProgram {
    private final GlProgram sharpTransformGlProgram;
    private final float[] sharpTransformMatrixValues;

    public SharpSeparableConvolutionShaderProgram(Context r8, boolean r9, SeparableConvolution r10, float r11, float r12) throws VideoFrameProcessingException {
        super(r8, r9, r10, 1.0f / r11, 1.0f / r12);
        this.sharpTransformGlProgram = new GlProgram(r8, "shaders/vertex_shader_transformation_es2.glsl", "shaders/fragment_shader_copy_es2.glsl");     // Catch: GlUtil.GlException -> L6 Throwable -> L8
        Matrix r13 = new Matrix();
        r13.setScale(r11, r12);
        this.sharpTransformMatrixValues = MatrixUtils.getGlMatrixArray(r13);
        return;
    L8:
        e = move-exception;
        throw new VideoFrameProcessingException(e);
    }

    @Override // androidx.media3.effect.SeparableConvolutionShaderProgram
    protected void onBlurRendered(GlTextureInfo r5) throws GlUtil.GlException {
        float[] r3 = GlUtil.create4x4IdentityMatrix();
        this.sharpTransformGlProgram.use();
        this.sharpTransformGlProgram.setSamplerTexIdUniform("uTexSampler", r5.texId, 0);
        this.sharpTransformGlProgram.setFloatsUniform("uTexTransformationMatrix", r3);
        this.sharpTransformGlProgram.setFloatsUniform("uTransformationMatrix", this.sharpTransformMatrixValues);
        this.sharpTransformGlProgram.setBufferAttribute("aFramePosition", GlUtil.getNormalizedCoordinateBounds(), 4);
        this.sharpTransformGlProgram.bindAttributesAndUniforms();
    }

    @Override // androidx.media3.effect.SeparableConvolutionShaderProgram, androidx.media3.effect.GlShaderProgram
    public void release() throws VideoFrameProcessingException {
        super.release();
        this.sharpTransformGlProgram.delete();     // Catch: GlUtil.GlException -> L5
        return;
    L5:
        e = move-exception;
        throw new VideoFrameProcessingException(e);
    }
}
