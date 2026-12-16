package androidx.media3.effect;

import android.content.Context;
import android.opengl.GLES20;
import androidx.media3.common.VideoFrameProcessingException;
import androidx.media3.common.util.GlProgram;
import androidx.media3.common.util.GlUtil;
import androidx.media3.common.util.Size;
import com.google.common.base.Preconditions;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
final class ColorLutShaderProgram extends BaseGlShaderProgram {
    private static final String FRAGMENT_SHADER_PATH = "shaders/fragment_shader_lut_es2.glsl";
    private static final String VERTEX_SHADER_PATH = "shaders/vertex_shader_transformation_es2.glsl";
    private final ColorLut colorLut;
    private final GlProgram glProgram;

    public ColorLutShaderProgram(Context r3, ColorLut r4, boolean r5) throws VideoFrameProcessingException {
        super(r5, 1);
        Preconditions.e(!r5, "ColorLutShaderProgram does not support HDR colors.");
        this.colorLut = r4;
        GlProgram r6 = new GlProgram(r3, VERTEX_SHADER_PATH, FRAGMENT_SHADER_PATH);     // Catch: Throwable -> L6 IOException -> L8
        this.glProgram = r6;     // Catch: Throwable -> L6 IOException -> L8
        r6.setBufferAttribute("aFramePosition", GlUtil.getNormalizedCoordinateBounds(), 4);
        float[] r7 = GlUtil.create4x4IdentityMatrix();
        r6.setFloatsUniform("uTransformationMatrix", r7);
        r6.setFloatsUniform("uTexTransformationMatrix", r7);
        return;
    L6:
        e = move-exception;
        throw new VideoFrameProcessingException(e);
    }

    @Override // androidx.media3.effect.BaseGlShaderProgram
    public Size configure(int r3, int r4) {
        return new Size(r3, r4);
    }

    @Override // androidx.media3.effect.BaseGlShaderProgram
    public void drawFrame(int r5, long r6) throws VideoFrameProcessingException {
        this.glProgram.use();     // Catch: GlUtil.GlException -> L4
        this.glProgram.setSamplerTexIdUniform("uTexSampler", r5, 0);     // Catch: GlUtil.GlException -> L4
        this.glProgram.setSamplerTexIdUniform("uColorLut", this.colorLut.getLutTextureId(r6), 1);     // Catch: GlUtil.GlException -> L4
        this.glProgram.setFloatUniform("uColorLutLength", this.colorLut.getLength(r6));     // Catch: GlUtil.GlException -> L4
        this.glProgram.bindAttributesAndUniforms();     // Catch: GlUtil.GlException -> L4
        GLES20.glDrawArrays(5, 0, 4);     // Catch: GlUtil.GlException -> L4
        return;
    L4:
        e = move-exception;
        throw new VideoFrameProcessingException(e);
    }

    @Override // androidx.media3.effect.BaseGlShaderProgram, androidx.media3.effect.GlShaderProgram
    public void release() throws VideoFrameProcessingException {
        super.release();
        this.colorLut.release();     // Catch: GlUtil.GlException -> L5
        this.glProgram.delete();     // Catch: GlUtil.GlException -> L5
        return;
    L5:
        e = move-exception;
        throw new VideoFrameProcessingException(e);
    }
}
