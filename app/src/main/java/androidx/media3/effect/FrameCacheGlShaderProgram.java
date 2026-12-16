package androidx.media3.effect;

import android.content.Context;
import android.opengl.GLES20;
import androidx.annotation.CallSuper;
import androidx.media3.common.VideoFrameProcessingException;
import androidx.media3.common.util.GlProgram;
import androidx.media3.common.util.GlUtil;
import androidx.media3.common.util.Size;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
class FrameCacheGlShaderProgram extends BaseGlShaderProgram {
    private static final String FRAGMENT_SHADER_TRANSFORMATION_ES2_PATH = "shaders/fragment_shader_transformation_es2.glsl";
    private static final String VERTEX_SHADER_TRANSFORMATION_ES2_PATH = "shaders/vertex_shader_transformation_es2.glsl";
    private final GlProgram copyProgram;

    public FrameCacheGlShaderProgram(Context r3, int r4, boolean r5) throws VideoFrameProcessingException {
        super(r5, r4);
        GlProgram r6 = new GlProgram(r3, VERTEX_SHADER_TRANSFORMATION_ES2_PATH, FRAGMENT_SHADER_TRANSFORMATION_ES2_PATH);     // Catch: Throwable -> L6 IOException -> L8
        this.copyProgram = r6;     // Catch: Throwable -> L6 IOException -> L8
        float[] r7 = GlUtil.create4x4IdentityMatrix();
        r6.setFloatsUniform("uTexTransformationMatrix", r7);
        r6.setFloatsUniform("uTransformationMatrix", r7);
        r6.setFloatsUniform("uRgbMatrix", r7);
        r6.setBufferAttribute("aFramePosition", GlUtil.getNormalizedCoordinateBounds(), 4);
        return;
    L6:
        e = move-exception;
        throw VideoFrameProcessingException.from(e);
    }

    @Override // androidx.media3.effect.BaseGlShaderProgram
    public Size configure(int r3, int r4) {
        return new Size(r3, r4);
    }

    @Override // androidx.media3.effect.BaseGlShaderProgram
    public void drawFrame(int r3, long r4) throws VideoFrameProcessingException {
        this.copyProgram.use();     // Catch: GlUtil.GlException -> L4
        this.copyProgram.setSamplerTexIdUniform("uTexSampler", r3, 0);     // Catch: GlUtil.GlException -> L4
        this.copyProgram.bindAttributesAndUniforms();     // Catch: GlUtil.GlException -> L4
        GLES20.glDrawArrays(5, 0, 4);     // Catch: GlUtil.GlException -> L4
        return;
    L4:
        e = move-exception;
        throw VideoFrameProcessingException.from(e);
    }

    @Override // androidx.media3.effect.BaseGlShaderProgram, androidx.media3.effect.GlShaderProgram
    @CallSuper
    public void release() throws VideoFrameProcessingException {
        super.release();
        this.copyProgram.delete();     // Catch: GlUtil.GlException -> L5
        return;
    L5:
        e = move-exception;
        throw new VideoFrameProcessingException(e);
    }
}
