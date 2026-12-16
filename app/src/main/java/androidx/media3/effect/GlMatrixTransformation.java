package androidx.media3.effect;

import android.content.Context;
import androidx.media3.common.C;
import androidx.media3.common.VideoFrameProcessingException;
import androidx.media3.common.util.Size;
import androidx.media3.common.util.UnstableApi;
import com.google.common.collect.ImmutableList;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public interface GlMatrixTransformation extends GlEffect {
    default Size configure(int r3, int r4) {
        return new Size(r3, r4);
    }

    float[] getGlMatrixArray(long r3);

    default int getGlTextureMinFilter() {
        return C.TEXTURE_MIN_FILTER_LINEAR;
    }

    @Override // androidx.media3.effect.GlEffect
    /* bridge */ /* synthetic */ default GlShaderProgram toGlShaderProgram(Context r3, boolean r4) throws VideoFrameProcessingException {
        return toGlShaderProgram(r3, r4);
    }

    @Override // androidx.media3.effect.GlEffect
    default BaseGlShaderProgram toGlShaderProgram(Context r3, boolean r4) throws VideoFrameProcessingException {
        return DefaultShaderProgram.create(r3, ImmutableList.G(this), ImmutableList.F(), r4);
    }
}
