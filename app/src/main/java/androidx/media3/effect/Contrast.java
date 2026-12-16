package androidx.media3.effect;

import androidx.annotation.FloatRange;
import androidx.media3.common.util.UnstableApi;
import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class Contrast implements RgbMatrix {
    private final float contrast;
    private final float[] contrastMatrix;

    public Contrast(@FloatRange(from = -1.0d, to = 1.0d) float r6) {
        if ((-1.0f) <= r6) goto L5;
    L7:
        boolean r3 = false;
    L8:
        Preconditions.e(r3, "Contrast needs to be in the interval [-1, 1].");
        this.contrast = r6;
        float r4 = (r6 + 1.0f) / (1.0001f - r6);
        float r7 = (1.0f - r4) * 0.5f;
        this.contrastMatrix = new float[]{r4, 0.0f, 0.0f, 0.0f, 0.0f, r4, 0.0f, 0.0f, 0.0f, 0.0f, r4, 0.0f, r7, r7, r7, 1.0f};
        return;
    L5:
        if (r6 > 1.0f) goto L7;
        r3 = true;
        goto L8
    }

    @Override // androidx.media3.effect.RgbMatrix
    public float[] getMatrix(long r3, boolean r4) {
        return this.contrastMatrix;
    }

    @Override // androidx.media3.effect.GlEffect
    public boolean isNoOp(int r3, int r4) {
        if (this.contrast != 0.0f) goto L6;
        return true;
    L6:
        return false;
    }
}
