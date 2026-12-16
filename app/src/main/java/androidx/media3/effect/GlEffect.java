package androidx.media3.effect;

import android.content.Context;
import androidx.media3.common.Effect;
import androidx.media3.common.VideoFrameProcessingException;
import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public interface GlEffect extends Effect {
    default boolean isNoOp(int r3, int r4) {
        return false;
    }

    GlShaderProgram toGlShaderProgram(Context r3, boolean r4) throws VideoFrameProcessingException;
}
