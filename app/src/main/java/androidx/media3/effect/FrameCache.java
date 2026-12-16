package androidx.media3.effect;

import android.content.Context;
import androidx.annotation.IntRange;
import androidx.media3.common.VideoFrameProcessingException;
import androidx.media3.common.util.UnstableApi;
import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class FrameCache implements GlEffect {
    public final int capacity;

    public FrameCache(@IntRange(from = 1, to = 8) int r3) {
        if (r3 > 0) goto L5;
    L7:
        boolean r4 = false;
    L8:
        Preconditions.d(r4);
        this.capacity = r3;
        return;
    L5:
        if (r3 >= 9) goto L7;
        r4 = true;
        goto L8
    }

    @Override // androidx.media3.effect.GlEffect
    public GlShaderProgram toGlShaderProgram(Context r3, boolean r4) throws VideoFrameProcessingException {
        return new FrameCacheGlShaderProgram(r3, this.capacity, r4);
    }
}
