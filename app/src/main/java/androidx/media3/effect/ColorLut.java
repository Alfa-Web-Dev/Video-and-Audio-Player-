package androidx.media3.effect;

import android.content.Context;
import androidx.media3.common.VideoFrameProcessingException;
import androidx.media3.common.util.GlUtil;
import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public interface ColorLut extends GlEffect {
    int getLength(long r3);

    int getLutTextureId(long r3);

    void release() throws GlUtil.GlException;

    @Override // androidx.media3.effect.GlEffect
    default GlShaderProgram toGlShaderProgram(Context r3, boolean r4) throws VideoFrameProcessingException {
        return new ColorLutShaderProgram(r3, this, r4);
    }
}
