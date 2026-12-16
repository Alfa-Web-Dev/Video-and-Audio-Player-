package androidx.media3.effect;

import android.content.Context;
import android.opengl.GLES20;
import androidx.media3.common.VideoFrameProcessingException;
import androidx.media3.common.util.GlProgram;
import androidx.media3.common.util.GlUtil;
import androidx.media3.common.util.Size;

/* JADX INFO: loaded from: classes2.dex */
final class AlphaScaleShaderProgram extends BaseGlShaderProgram {
    private static final String FRAGMENT_SHADER_PATH = "shaders/fragment_shader_alpha_scale_es2.glsl";
    private static final String VERTEX_SHADER_PATH = "shaders/vertex_shader_transformation_es2.glsl";
    private final GlProgram glProgram;

    public AlphaScaleShaderProgram(Context r3, boolean r4, float r5) throws VideoFrameProcessingException {
        super(r4, 1);
        GlProgram r6 = new GlProgram(r3, VERTEX_SHADER_PATH, FRAGMENT_SHADER_PATH);     // Catch: GlUtil.GlException -> L6 Throwable -> L8
        this.glProgram = r6;     // Catch: GlUtil.GlException -> L6 Throwable -> L8
        r6.setBufferAttribute("aFramePosition", GlUtil.getNormalizedCoordinateBounds(), 4);
        float[] r7 = GlUtil.create4x4IdentityMatrix();
        r6.setFloatsUniform("uTransformationMatrix", r7);
        r6.setFloatsUniform("uTexTransformationMatrix", r7);
        r6.setFloatUniform("uAlphaScale", r5);
        return;
    L8:
        e = move-exception;
        throw new VideoFrameProcessingException(e);
    }

    @Override // androidx.media3.effect.BaseGlShaderProgram
    public Size configure(int r3, int r4) {
        return new Size(r3, r4);
    }

    @Override // androidx.media3.effect.BaseGlShaderProgram
    public void drawFrame(int r4, long r5) throws VideoFrameProcessingException {
        this.glProgram.use();     // Catch: GlUtil.GlException -> L4
        this.glProgram.setSamplerTexIdUniform("uTexSampler", r4, 0);     // Catch: GlUtil.GlException -> L4
        this.glProgram.bindAttributesAndUniforms();     // Catch: GlUtil.GlException -> L4
        GLES20.glDrawArrays(5, 0, 4);     // Catch: GlUtil.GlException -> L4
        return;
    L4:
        e = move-exception;
        throw new VideoFrameProcessingException(e, r5);
    }
}
