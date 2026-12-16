package androidx.media3.effect;

import android.opengl.Matrix;
import androidx.annotation.FloatRange;
import androidx.media3.common.util.GlUtil;
import androidx.media3.common.util.UnstableApi;
import com.google.common.base.Preconditions;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class Brightness implements RgbMatrix {
    private final float[] rgbMatrix;

    public Brightness(@FloatRange(from = -1.0d, to = 1.0d) float r4) {
        if (r4 >= (-1.0f)) goto L5;
    L7:
        boolean r3 = false;
    L8:
        Preconditions.e(r3, "brightness value outside of range from -1f to 1f, inclusive");
        float[] r5 = GlUtil.create4x4IdentityMatrix();
        this.rgbMatrix = r5;
        Matrix.translateM(r5, 0, r4, r4, r4);
        return;
    L5:
        if (r4 > 1.0f) goto L7;
        r3 = true;
        goto L8
    }

    @Override // androidx.media3.effect.RgbMatrix
    public float[] getMatrix(long r3, boolean r4) {
        Preconditions.e(!r4, "HDR is not supported.");
        return this.rgbMatrix;
    }

    @Override // androidx.media3.effect.GlEffect
    public boolean isNoOp(int r3, int r4) {
        return Arrays.equals(this.rgbMatrix, GlUtil.create4x4IdentityMatrix());
    }
}
