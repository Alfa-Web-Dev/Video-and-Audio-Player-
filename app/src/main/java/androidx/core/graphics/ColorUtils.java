package androidx.core.graphics;

import android.graphics.Color;
import androidx.annotation.ColorInt;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.Size;
import androidx.annotation.VisibleForTesting;
import androidx.core.content.res.CamColor;
import androidx.core.view.ViewCompat;
import com.google.android.gms.cast.MediaQueueItem;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class ColorUtils {
    private static final int MIN_ALPHA_SEARCH_MAX_ITERATIONS = 10;
    private static final int MIN_ALPHA_SEARCH_PRECISION = 1;
    private static final ThreadLocal<double[]> TEMP_ARRAY = null;
    private static final double XYZ_EPSILON = 0.008856d;
    private static final double XYZ_KAPPA = 903.3d;
    private static final double XYZ_WHITE_REFERENCE_X = 95.047d;
    private static final double XYZ_WHITE_REFERENCE_Y = 100.0d;
    private static final double XYZ_WHITE_REFERENCE_Z = 108.883d;

    @RequiresApi(26)
    static class Api26Impl {
        private Api26Impl() {
        }

        static Color compositeColors(Color r7, Color r8) {
            if (Objects.equals(r7.getModel(), r8.getModel()) == false) goto L17;
            if (Objects.equals(r8.getColorSpace(), r7.getColorSpace()) == true) goto L8;
            r7 = r7.convert(r8.getColorSpace());
        L8:
            float[] r3 = r7.getComponents();
            float[] r4 = r8.getComponents();
            float r9 = r7.alpha();
            float r5 = r8.alpha() * (1.0f - r9);
            int r6 = r8.getComponentCount() - 1;
            float r10 = r9 + r5;
            r4[r6] = r10;
            if (r10 <= 0.0f) goto L11;
            r9 = r9 / r10;
            r5 = r5 / r10;
        L11:
            int r11 = 0;
        L12:
            if (r11 >= r6) goto L15;
            r4[r11] = (r3[r11] * r9) + (r4[r11] * r5);
            r11 = r11 + 1;
            goto L12
        L15:
            return Color.valueOf(r4, r8.getColorSpace());
        L17:
            throw new IllegalArgumentException("Color models must match (" + r7.getModel() + " vs. " + r8.getModel() + ")");
        }
    }

    static {
        TEMP_ARRAY = new ThreadLocal();
    }

    private ColorUtils() {
    }

    @ColorInt
    public static int HSLToColor(@NonNull float[] r6) {
        float r3 = r6[0];
        float r4 = r6[1];
        float r7 = r6[2];
        float r5 = (1.0f - Math.abs((r7 * 2.0f) - 1.0f)) * r4;
        float r8 = r7 - (0.5f * r5);
        float r9 = (1.0f - Math.abs(((r3 / 60.0f) % 2.0f) - 1.0f)) * r5;
        switch((((int) r3) / 60)) {
            case 0: goto L10;
            case 1: goto L9;
            case 2: goto L8;
            case 3: goto L7;
            case 4: goto L6;
            case 5: goto L5;
            case 6: goto L5;
            default: goto L4;
        };
    L4:
        int r10 = 0;
        int r11 = 0;
        int r12 = 0;
    L12:
        return Color.rgb(constrain(r11, 0, 255), constrain(r12, 0, 255), constrain(r10, 0, 255));
    L5:
        r11 = Math.round((r5 + r8) * 255.0f);
        r12 = Math.round(r8 * 255.0f);
        r10 = Math.round((r9 + r8) * 255.0f);
        goto L12
    L6:
        r11 = Math.round((r9 + r8) * 255.0f);
        r12 = Math.round(r8 * 255.0f);
        r10 = Math.round((r5 + r8) * 255.0f);
        goto L12
    L7:
        r11 = Math.round(r8 * 255.0f);
        r12 = Math.round((r9 + r8) * 255.0f);
        r10 = Math.round((r5 + r8) * 255.0f);
        goto L12
    L8:
        r11 = Math.round(r8 * 255.0f);
        r12 = Math.round((r5 + r8) * 255.0f);
        r10 = Math.round((r9 + r8) * 255.0f);
        goto L12
    L9:
        r11 = Math.round((r9 + r8) * 255.0f);
        r12 = Math.round((r5 + r8) * 255.0f);
        r10 = Math.round(r8 * 255.0f);
        goto L12
    L10:
        r11 = Math.round((r5 + r8) * 255.0f);
        r12 = Math.round((r9 + r8) * 255.0f);
        r10 = Math.round(r8 * 255.0f);
        goto L12
    }

    @ColorInt
    public static int LABToColor(@FloatRange(from = 0.0d, to = XYZ_WHITE_REFERENCE_Y) double r7, @FloatRange(from = -128.0d, to = 127.0d) double r9, @FloatRange(from = -128.0d, to = 127.0d) double r11) {
        double[] r6 = getTempDouble3Array();
        LABToXYZ(r7, r9, r11, r6);
        return XYZToColor(r6[0], r6[1], r6[2]);
    }

    public static void LABToXYZ(@FloatRange(from = 0.0d, to = XYZ_WHITE_REFERENCE_Y) double r19, @FloatRange(from = -128.0d, to = 127.0d) double r21, @FloatRange(from = -128.0d, to = 127.0d) double r23, @NonNull double[] r25) {
        double r3 = (r19 + 16.0d) / 116.0d;
        double r6 = (r21 / 500.0d) + r3;
        double r8 = r3 - (r23 / 200.0d);
        double r12 = Math.pow(r6, 3.0d);
        if (r12 > XYZ_EPSILON) goto L7;
        r12 = ((r6 * 116.0d) - 16.0d) / XYZ_KAPPA;
    L7:
        if (r19 <= 7.9996247999999985d) goto L9;
        double r4 = Math.pow(r3, 3.0d);
    L10:
        double r7 = Math.pow(r8, 3.0d);
        if (r7 > XYZ_EPSILON) goto L14;
        r7 = ((r8 * 116.0d) - 16.0d) / XYZ_KAPPA;
    L14:
        r25[0] = r12 * XYZ_WHITE_REFERENCE_X;
        r25[1] = r4 * XYZ_WHITE_REFERENCE_Y;
        r25[2] = r7 * XYZ_WHITE_REFERENCE_Z;
        return;
    L9:
        r4 = r19 / XYZ_KAPPA;
        goto L10
    }

    @ColorInt
    public static int M3HCTToColor(@FloatRange(from = 0.0d, to = 360.0d, toInclusive = false) float r3, @FloatRange(from = 0.0d, to = MediaQueueItem.DEFAULT_PLAYBACK_DURATION, toInclusive = false) float r4, @FloatRange(from = 0.0d, to = XYZ_WHITE_REFERENCE_Y) float r5) {
        return CamColor.toColor(r3, r4, r5);
    }

    public static void RGBToHSL(@IntRange(from = 0, to = 255) int r7, @IntRange(from = 0, to = 255) int r8, @IntRange(from = 0, to = 255) int r9, @NonNull float[] r10) {
        float r11 = r7 / 255.0f;
        float r12 = r8 / 255.0f;
        float r13 = r9 / 255.0f;
        float r3 = Math.max(r11, Math.max(r12, r13));
        float r4 = Math.min(r11, Math.min(r12, r13));
        float r5 = r3 - r4;
        float r6 = (r3 + r4) / 2.0f;
        if (r3 != r4) goto L6;
        float r14 = 0.0f;
        float r15 = 0.0f;
    L13:
        float r16 = (r14 * 60.0f) % 360.0f;
        if (r16 >= 0.0f) goto L16;
        r16 = r16 + 360.0f;
    L16:
        r10[0] = constrain(r16, 0.0f, 360.0f);
        r10[1] = constrain(r15, 0.0f, 1.0f);
        r10[2] = constrain(r6, 0.0f, 1.0f);
        return;
    L6:
        if (r3 != r11) goto L9;
        r14 = ((r12 - r13) / r5) % 6.0f;
    L12:
        r15 = r5 / (1.0f - Math.abs((2.0f * r6) - 1.0f));
        goto L13
    L9:
        if (r3 != r12) goto L11;
        r14 = ((r13 - r11) / r5) + 2.0f;
        goto L12
    L11:
        r14 = 4.0f + ((r11 - r12) / r5);
        goto L12
    }

    public static void RGBToLAB(@IntRange(from = 0, to = 255) int r7, @IntRange(from = 0, to = 255) int r8, @IntRange(from = 0, to = 255) int r9, @NonNull double[] r10) {
        RGBToXYZ(r7, r8, r9, r10);
        XYZToLAB(r10[0], r10[1], r10[2], r10);
    }

    public static void RGBToXYZ(@IntRange(from = 0, to = 255) int r20, @IntRange(from = 0, to = 255) int r21, @IntRange(from = 0, to = 255) int r22, @NonNull double[] r23) {
        if (r23.length != 3) goto L21;
        double r3 = ((double) r20) / 255.0d;
        if (r3 >= 0.04045d) goto L8;
        double r4 = r3 / 12.92d;
    L9:
        double r5 = ((double) r21) / 255.0d;
        if (r5 >= 0.04045d) goto L13;
        double r6 = r5 / 12.92d;
    L14:
        double r7 = ((double) r22) / 255.0d;
        if (r7 >= 0.04045d) goto L17;
        double r8 = r7 / 12.92d;
    L18:
        r23[0] = (((0.4124d * r4) + (0.3576d * r6)) + (0.1805d * r8)) * XYZ_WHITE_REFERENCE_Y;
        r23[1] = (((0.2126d * r4) + (0.7152d * r6)) + (0.0722d * r8)) * XYZ_WHITE_REFERENCE_Y;
        r23[2] = (((r4 * 0.0193d) + (r6 * 0.1192d)) + (r8 * 0.9505d)) * XYZ_WHITE_REFERENCE_Y;
        return;
    L17:
        r8 = Math.pow((r7 + 0.055d) / 1.055d, 2.4d);
        goto L18
    L13:
        r6 = Math.pow((r5 + 0.055d) / 1.055d, 2.4d);
        goto L14
    L8:
        r4 = Math.pow((r3 + 0.055d) / 1.055d, 2.4d);
        goto L9
    L21:
        throw new IllegalArgumentException("outXyz must have a length of 3.");
    }

    @ColorInt
    public static int XYZToColor(@FloatRange(from = 0.0d, to = XYZ_WHITE_REFERENCE_X) double r17, @FloatRange(from = 0.0d, to = XYZ_WHITE_REFERENCE_Y) double r19, @FloatRange(from = 0.0d, to = XYZ_WHITE_REFERENCE_Z) double r21) {
        double r3 = (((3.2406d * r17) + ((-1.5372d) * r19)) + ((-0.4986d) * r21)) / XYZ_WHITE_REFERENCE_Y;
        double r4 = ((((-0.9689d) * r17) + (1.8758d * r19)) + (0.0415d * r21)) / XYZ_WHITE_REFERENCE_Y;
        double r6 = (((0.0557d * r17) + ((-0.204d) * r19)) + (1.057d * r21)) / XYZ_WHITE_REFERENCE_Y;
        if (r3 <= 0.0031308d) goto L5;
        double r5 = (Math.pow(r3, 0.4166666666666667d) * 1.055d) - 0.055d;
    L7:
        if (r4 <= 0.0031308d) goto L9;
        double r7 = (Math.pow(r4, 0.4166666666666667d) * 1.055d) - 0.055d;
    L11:
        if (r6 <= 0.0031308d) goto L13;
        double r8 = (Math.pow(r6, 0.4166666666666667d) * 1.055d) - 0.055d;
    L15:
        return Color.rgb(constrain((int) Math.round(r5 * 255.0d), 0, 255), constrain((int) Math.round(r7 * 255.0d), 0, 255), constrain((int) Math.round(r8 * 255.0d), 0, 255));
    L13:
        r8 = r6 * 12.92d;
        goto L15
    L9:
        r7 = r4 * 12.92d;
        goto L11
    L5:
        r5 = r3 * 12.92d;
        goto L7
    }

    public static void XYZToLAB(@FloatRange(from = 0.0d, to = XYZ_WHITE_REFERENCE_X) double r4, @FloatRange(from = 0.0d, to = XYZ_WHITE_REFERENCE_Y) double r6, @FloatRange(from = 0.0d, to = XYZ_WHITE_REFERENCE_Z) double r8, @NonNull double[] r10) {
        if (r10.length != 3) goto L7;
        double r5 = pivotXyzComponent(r4 / XYZ_WHITE_REFERENCE_X);
        double r7 = pivotXyzComponent(r6 / XYZ_WHITE_REFERENCE_Y);
        double r9 = pivotXyzComponent(r8 / XYZ_WHITE_REFERENCE_Z);
        r10[0] = Math.max(0.0d, (116.0d * r7) - 16.0d);
        r10[1] = (r5 - r7) * 500.0d;
        r10[2] = (r7 - r9) * 200.0d;
        return;
    L7:
        throw new IllegalArgumentException("outLab must have a length of 3.");
    }

    @ColorInt
    public static int blendARGB(@ColorInt int r5, @ColorInt int r6, @FloatRange(from = 0.0d, to = 1.0d) float r7) {
        float r3 = 1.0f - r7;
        return Color.argb((int) ((Color.alpha(r5) * r3) + (Color.alpha(r6) * r7)), (int) ((Color.red(r5) * r3) + (Color.red(r6) * r7)), (int) ((Color.green(r5) * r3) + (Color.green(r6) * r7)), (int) ((Color.blue(r5) * r3) + (Color.blue(r6) * r7)));
    }

    public static void blendHSL(@NonNull float[] r4, @NonNull float[] r5, @FloatRange(from = 0.0d, to = 1.0d) float r6, @NonNull float[] r7) {
        if (r7.length != 3) goto L7;
        float r3 = 1.0f - r6;
        r7[0] = circularInterpolate(r4[0], r5[0], r6);
        r7[1] = (r4[1] * r3) + (r5[1] * r6);
        r7[2] = (r4[2] * r3) + (r5[2] * r6);
        return;
    L7:
        throw new IllegalArgumentException("result must have a length of 3.");
    }

    public static void blendLAB(@NonNull double[] r7, @NonNull double[] r8, @FloatRange(from = 0.0d, to = 1.0d) double r9, @NonNull double[] r11) {
        if (r11.length != 3) goto L7;
        double r3 = 1.0d - r9;
        r11[0] = (r7[0] * r3) + (r8[0] * r9);
        r11[1] = (r7[1] * r3) + (r8[1] * r9);
        r11[2] = (r7[2] * r3) + (r8[2] * r9);
        return;
    L7:
        throw new IllegalArgumentException("outResult must have a length of 3.");
    }

    public static double calculateContrast(@ColorInt int r4, @ColorInt int r5) {
        if (Color.alpha(r5) != 255) goto L10;
        if (Color.alpha(r4) >= 255) goto L7;
        r4 = compositeColors(r4, r5);
    L7:
        double r3 = calculateLuminance(r4) + 0.05d;
        double r6 = calculateLuminance(r5) + 0.05d;
        return Math.max(r3, r6) / Math.min(r3, r6);
    L10:
        throw new IllegalArgumentException("background can not be translucent: #" + Integer.toHexString(r5));
    }

    @FloatRange(from = 0.0d, to = 1.0d)
    public static double calculateLuminance(@ColorInt int r5) {
        double[] r3 = getTempDouble3Array();
        colorToXYZ(r5, r3);
        return r3[1] / XYZ_WHITE_REFERENCE_Y;
    }

    public static int calculateMinimumAlpha(@ColorInt int r8, @ColorInt int r9, float r10) {
        int r3 = 255;
        if (Color.alpha(r9) != 255) goto L20;
        double r4 = r10;
        if (calculateContrast(setAlphaComponent(r8, 255), r9) >= r4) goto L8;
        return -1;
    L8:
        int r11 = 0;
        int r5 = 0;
    L10:
        if (r11 > 10) goto L18;
        if ((r3 - r5) <= 1) goto L18;
        int r6 = (r5 + r3) / 2;
        if (calculateContrast(setAlphaComponent(r8, r6), r9) >= r4) goto L16;
        r5 = r6;
    L17:
        r11 = r11 + 1;
        goto L10
    L16:
        r3 = r6;
    L18:
        return r3;
    L20:
        throw new IllegalArgumentException("background can not be translucent: #" + Integer.toHexString(r9));
    }

    @VisibleForTesting
    static float circularInterpolate(float r3, float r4, float r5) {
        if (Math.abs(r4 - r3) <= 180.0f) goto L9;
        if (r4 <= r3) goto L7;
        r3 = r3 + 360.0f;
        goto L9
    L7:
        r4 = r4 + 360.0f;
    L9:
        return (r3 + ((r4 - r3) * r5)) % 360.0f;
    }

    public static void colorToHSL(@ColorInt int r3, @NonNull float[] r4) {
        RGBToHSL(Color.red(r3), Color.green(r3), Color.blue(r3), r4);
    }

    public static void colorToLAB(@ColorInt int r3, @NonNull double[] r4) {
        RGBToLAB(Color.red(r3), Color.green(r3), Color.blue(r3), r4);
    }

    public static void colorToM3HCT(@ColorInt int r3, @NonNull @Size(3) float[] r4) {
        CamColor.getM3HCTfromColor(r3, r4);
    }

    public static void colorToXYZ(@ColorInt int r3, @NonNull double[] r4) {
        RGBToXYZ(Color.red(r3), Color.green(r3), Color.blue(r3), r4);
    }

    private static int compositeAlpha(int r3, int r4) {
        return 255 - (((255 - r4) * (255 - r3)) / 255);
    }

    public static int compositeColors(@ColorInt int r6, @ColorInt int r7) {
        int r3 = Color.alpha(r7);
        int r4 = Color.alpha(r6);
        int r5 = compositeAlpha(r4, r3);
        return Color.argb(r5, compositeComponent(Color.red(r6), r4, Color.red(r7), r3, r5), compositeComponent(Color.green(r6), r4, Color.green(r7), r3, r5), compositeComponent(Color.blue(r6), r4, Color.blue(r7), r3, r5));
    }

    private static int compositeComponent(int r3, int r4, int r5, int r6, int r7) {
        if (r7 != 0) goto L6;
        return 0;
    L6:
        return (((r3 * 255) * r4) + ((r5 * r6) * (255 - r4))) / (r7 * 255);
    }

    private static float constrain(float r3, float r4, float r5) {
        if (r3 >= r4) goto L6;
        return r4;
    L6:
        return Math.min(r3, r5);
    }

    public static double distanceEuclidean(@NonNull double[] r9, @NonNull double[] r10) {
        return Math.sqrt((Math.pow(r9[0] - r10[0], 2.0d) + Math.pow(r9[1] - r10[1], 2.0d)) + Math.pow(r9[2] - r10[2], 2.0d));
    }

    private static double[] getTempDouble3Array() {
        ThreadLocal<double[]> r3 = TEMP_ARRAY;
        double[] r4 = r3.get();
        if (r4 != null) goto L6;
        double[] r5 = new double[3];
        r3.set(r5);
        return r5;
    L6:
        return r4;
    }

    private static double pivotXyzComponent(double r3) {
        if (r3 <= XYZ_EPSILON) goto L7;
        return Math.pow(r3, 0.3333333333333333d);
    L7:
        return ((r3 * XYZ_KAPPA) + 16.0d) / 116.0d;
    }

    @ColorInt
    public static int setAlphaComponent(@ColorInt int r3, @IntRange(from = 0, to = 255) int r4) {
        if (r4 < 0) goto L8;
        if (r4 > 255) goto L8;
        return (r3 & ViewCompat.MEASURED_SIZE_MASK) | (r4 << 24);
    L8:
        throw new IllegalArgumentException("alpha must be between 0 and 255.");
    }

    private static int constrain(int r3, int r4, int r5) {
        if (r3 >= r4) goto L5;
        return r4;
    L5:
        return Math.min(r3, r5);
    }

    @NonNull
    @RequiresApi(26)
    public static Color compositeColors(@NonNull Color r3, @NonNull Color r4) {
        return Api26Impl.compositeColors(r3, r4);
    }
}
