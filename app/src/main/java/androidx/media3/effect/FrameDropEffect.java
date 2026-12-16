package androidx.media3.effect;

import android.content.Context;
import androidx.media3.common.VideoFrameProcessingException;
import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class FrameDropEffect implements GlEffect {
    private final float inputFrameRate;
    private final float targetFrameRate;

    private FrameDropEffect(float r3, float r4) {
        this.inputFrameRate = r3;
        this.targetFrameRate = r4;
    }

    public static FrameDropEffect createDefaultFrameDropEffect(float r3) {
        return new FrameDropEffect(-3.4028235E38f, r3);
    }

    public static FrameDropEffect createSimpleFrameDropEffect(float r3, float r4) {
        return new FrameDropEffect(r3, r4);
    }

    @Override // androidx.media3.effect.GlEffect
    public GlShaderProgram toGlShaderProgram(Context r3, boolean r4) throws VideoFrameProcessingException {
        float r5 = this.inputFrameRate;
        if (r5 != (-3.4028235E38f)) goto L7;
        return new DefaultFrameDroppingShaderProgram(r3, r4, this.targetFrameRate);
    L7:
        return new SimpleFrameDroppingShaderProgram(r5, this.targetFrameRate);
    }
}
