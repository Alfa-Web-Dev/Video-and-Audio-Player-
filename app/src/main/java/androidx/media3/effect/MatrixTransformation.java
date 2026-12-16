package androidx.media3.effect;

import android.graphics.Matrix;
import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public interface MatrixTransformation extends GlMatrixTransformation {
    @Override // androidx.media3.effect.GlMatrixTransformation
    default float[] getGlMatrixArray(long r3) {
        return MatrixUtils.getGlMatrixArray(getMatrix(r3));
    }

    Matrix getMatrix(long r3);
}
