package androidx.media3.effect;

import android.content.Context;
import android.opengl.GLES20;
import androidx.media3.common.VideoFrameProcessingException;
import androidx.media3.common.util.GlProgram;
import androidx.media3.common.util.GlUtil;
import androidx.media3.common.util.Size;
import androidx.media3.common.util.Util;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
final class ThumbnailStripShaderProgram extends BaseGlShaderProgram {
    private static final String FRAGMENT_SHADER_PATH = "shaders/fragment_shader_copy_es2.glsl";
    private static final String VERTEX_SHADER_PATH = "shaders/vertex_shader_thumbnail_strip_es2.glsl";
    private boolean clearedGlBuffer;
    private final GlProgram glProgram;
    private final ThumbnailStripEffect thumbnailStripEffect;

    public ThumbnailStripShaderProgram(Context r3, boolean r4, ThumbnailStripEffect r5) throws VideoFrameProcessingException {
        super(r4, 1);
        this.thumbnailStripEffect = r5;
        GlProgram r6 = new GlProgram(r3, VERTEX_SHADER_PATH, FRAGMENT_SHADER_PATH);     // Catch: Throwable -> L6 IOException -> L8
        this.glProgram = r6;     // Catch: Throwable -> L6 IOException -> L8
        r6.setBufferAttribute("aFramePosition", GlUtil.getNormalizedCoordinateBounds(), 4);
        return;
    L6:
        e = move-exception;
        throw VideoFrameProcessingException.from(e);
    }

    @Override // androidx.media3.effect.BaseGlShaderProgram
    public Size configure(int r3, int r4) {
        ThumbnailStripEffect r5 = this.thumbnailStripEffect;
        return new Size(r5.stripWidth, r5.stripHeight);
    }

    @Override // androidx.media3.effect.BaseGlShaderProgram
    public void drawFrame(int r4, long r5) throws VideoFrameProcessingException {
        if (this.clearedGlBuffer == false) goto L22;
    L9:
        long r3 = Util.msToUs(this.thumbnailStripEffect.getNextTimestampMs());
        if (this.thumbnailStripEffect.isDone() == false) goto L12;
        return;
    L12:
        if (r5 < r3) goto L24;
        this.glProgram.use();     // Catch: GlUtil.GlException -> L16
        this.glProgram.setSamplerTexIdUniform("uTexSampler", r4, 0);     // Catch: GlUtil.GlException -> L16
        this.glProgram.setIntUniform("uIndex", this.thumbnailStripEffect.getNextThumbnailIndex());     // Catch: GlUtil.GlException -> L16
        this.glProgram.setIntUniform("uCount", this.thumbnailStripEffect.getNumberOfThumbnails());     // Catch: GlUtil.GlException -> L16
        this.glProgram.bindAttributesAndUniforms();     // Catch: GlUtil.GlException -> L16
        GLES20.glDrawArrays(5, 0, 4);     // Catch: GlUtil.GlException -> L16
        this.thumbnailStripEffect.onThumbnailDrawn();     // Catch: GlUtil.GlException -> L16
        return;
    L16:
        e = move-exception;
        throw new VideoFrameProcessingException(e, r5);
    L24:
        return;
    L22:
        GlUtil.clearFocusedBuffers();     // Catch: GlUtil.GlException -> L6
        this.clearedGlBuffer = true;
    L6:
        e = move-exception;
        throw new VideoFrameProcessingException(e, r5);
    }

    @Override // androidx.media3.effect.BaseGlShaderProgram, androidx.media3.effect.GlShaderProgram
    public void release() throws VideoFrameProcessingException {
        super.release();
        this.glProgram.delete();     // Catch: GlUtil.GlException -> L5
        return;
    L5:
        e = move-exception;
        throw new VideoFrameProcessingException(e);
    }

    @Override // androidx.media3.effect.BaseGlShaderProgram
    public boolean shouldClearTextureBuffer() {
        return false;
    }
}
