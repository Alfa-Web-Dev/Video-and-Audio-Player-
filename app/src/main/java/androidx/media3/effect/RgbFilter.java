package androidx.media3.effect;

import android.content.Context;
import androidx.media3.common.VideoFrameProcessingException;
import androidx.media3.common.util.UnstableApi;
import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class RgbFilter implements RgbMatrix {
    private static final int COLOR_FILTER_GRAYSCALE_INDEX = 1;
    private static final int COLOR_FILTER_INVERTED_INDEX = 2;
    private static final float[] FILTER_MATRIX_GRAYSCALE_HDR = null;
    private static final float[] FILTER_MATRIX_GRAYSCALE_SDR = null;
    private static final float[] FILTER_MATRIX_INVERTED = null;
    private final int colorFilter;
    private Boolean useHdr;

    static {
        FILTER_MATRIX_GRAYSCALE_SDR = new float[]{0.2126f, 0.2126f, 0.2126f, 0.0f, 0.7152f, 0.7152f, 0.7152f, 0.0f, 0.0722f, 0.0722f, 0.0722f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};
        FILTER_MATRIX_GRAYSCALE_HDR = new float[]{0.2627f, 0.2627f, 0.2627f, 0.0f, 0.678f, 0.678f, 0.678f, 0.0f, 0.0593f, 0.0593f, 0.0593f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};
        FILTER_MATRIX_INVERTED = new float[]{-1.0f, 0.0f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 1.0f, 1.0f, 1.0f, 1.0f};
    }

    private RgbFilter(int r3) {
        this.colorFilter = r3;
    }

    private void checkForConsistentHdrSetting(boolean r3) {
        Boolean r4 = this.useHdr;
        if (r4 != null) goto L7;
        this.useHdr = Boolean.valueOf(r3);
        return;
    L7:
        if (r4.booleanValue() != r3) goto L9;
        boolean r5 = true;
    L10:
        Preconditions.A(r5, "Changing HDR setting is not supported.");
        return;
    L9:
        r5 = false;
        goto L10
    }

    public static RgbFilter createGrayscaleFilter() {
        return new RgbFilter(1);
    }

    public static RgbFilter createInvertedFilter() {
        return new RgbFilter(2);
    }

    @Override // androidx.media3.effect.RgbMatrix
    public float[] getMatrix(long r3, boolean r4) {
        checkForConsistentHdrSetting(r4);
        int r5 = this.colorFilter;
        if (r5 != 1) goto L5;
        if (r4 == false) goto L14;
        return FILTER_MATRIX_GRAYSCALE_HDR;
    L14:
        return FILTER_MATRIX_GRAYSCALE_SDR;
    L5:
        if (r5 != 2) goto L9;
        return FILTER_MATRIX_INVERTED;
    L9:
        throw new IllegalStateException("Invalid color filter " + this.colorFilter);
    }

    @Override // androidx.media3.effect.RgbMatrix, androidx.media3.effect.GlEffect
    public /* bridge */ /* synthetic */ GlShaderProgram toGlShaderProgram(Context r3, boolean r4) throws VideoFrameProcessingException {
        return toGlShaderProgram(r3, r4);
    }

    @Override // androidx.media3.effect.RgbMatrix, androidx.media3.effect.GlEffect
    public BaseGlShaderProgram toGlShaderProgram(Context r3, boolean r4) throws VideoFrameProcessingException {
        checkForConsistentHdrSetting(r4);
        return super.toGlShaderProgram(r3, r4);
    }
}
