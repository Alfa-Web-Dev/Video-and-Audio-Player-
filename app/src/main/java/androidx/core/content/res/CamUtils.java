package androidx.core.content.res;

import android.graphics.Color;
import androidx.annotation.NonNull;
import androidx.core.graphics.ColorUtils;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes.dex */
final class CamUtils {
    static final float[][] CAM16RGB_TO_XYZ = null;
    static final float[][] SRGB_TO_XYZ = null;
    static final float[] WHITE_POINT_D65 = null;
    static final float[][] XYZ_TO_CAM16RGB = null;

    static {
        XYZ_TO_CAM16RGB = new float[][]{new float[]{0.401288f, 0.650173f, -0.051461f}, new float[]{-0.250268f, 1.204414f, 0.045854f}, new float[]{-0.002079f, 0.048952f, 0.953127f}};
        CAM16RGB_TO_XYZ = new float[][]{new float[]{1.8620678f, -1.0112547f, 0.14918678f}, new float[]{0.38752654f, 0.62144744f, -0.00897398f}, new float[]{-0.0158415f, -0.03412294f, 1.0499644f}};
        WHITE_POINT_D65 = new float[]{95.047f, 100.0f, 108.883f};
        SRGB_TO_XYZ = new float[][]{new float[]{0.41233894f, 0.35762063f, 0.18051042f}, new float[]{0.2126f, 0.7152f, 0.0722f}, new float[]{0.01932141f, 0.11916382f, 0.9503448f}};
    }

    private CamUtils() {
    }

    static int intFromLStar(float r15) {
        if (r15 >= 1.0f) goto L7;
        return ViewCompat.MEASURED_STATE_MASK;
    L7:
        if (r15 <= 99.0f) goto L10;
        return -1;
    L10:
        float r3 = (r15 + 16.0f) / 116.0f;
        if (r15 <= 8.0f) goto L13;
        float r16 = (r3 * r3) * r3;
    L14:
        float r4 = (r3 * r3) * r3;
        if (r4 <= 0.008856452f) goto L17;
        boolean r5 = true;
    L18:
        if (r5 == false) goto L20;
        float r8 = r4;
    L21:
        if (r5 == true) goto L24;
        r4 = ((r3 * 116.0f) - 16.0f) / 903.2963f;
    L24:
        float[] r6 = WHITE_POINT_D65;
        return ColorUtils.XYZToColor(r8 * r6[0], r16 * r6[1], r4 * r6[2]);
    L20:
        r8 = ((r3 * 116.0f) - 16.0f) / 903.2963f;
        goto L21
    L17:
        r5 = false;
        goto L18
    L13:
        r16 = r15 / 903.2963f;
        goto L14
    }

    static float lStarFromInt(int r3) {
        return lStarFromY(yFromInt(r3));
    }

    static float lStarFromY(float r3) {
        float r4 = r3 / 100.0f;
        if (r4 > 0.008856452f) goto L7;
        return r4 * 903.2963f;
    L7:
        return (((float) Math.cbrt(r4)) * 116.0f) - 16.0f;
    }

    static float lerp(float r3, float r4, float r5) {
        return r3 + ((r4 - r3) * r5);
    }

    static float linearized(int r6) {
        float r7 = r6 / 255.0f;
        if (r7 > 0.04045f) goto L7;
        float r8 = r7 / 12.92f;
    L6:
        return r8 * 100.0f;
    L7:
        r8 = (float) Math.pow((r7 + 0.055f) / 1.055f, 2.4000000953674316d);
        goto L6
    }

    static void xyzFromInt(int r9, @NonNull float[] r10) {
        float r3 = linearized(Color.red(r9));
        float r4 = linearized(Color.green(r9));
        float r11 = linearized(Color.blue(r9));
        float[][] r5 = SRGB_TO_XYZ;
        float[] r6 = r5[0];
        r10[0] = ((r6[0] * r3) + (r6[1] * r4)) + (r6[2] * r11);
        float[] r7 = r5[1];
        r10[1] = ((r7[0] * r3) + (r7[1] * r4)) + (r7[2] * r11);
        float[] r8 = r5[2];
        r10[2] = ((r3 * r8[0]) + (r4 * r8[1])) + (r11 * r8[2]);
    }

    static float yFromInt(int r5) {
        float r3 = linearized(Color.red(r5));
        float r4 = linearized(Color.green(r5));
        float r6 = linearized(Color.blue(r5));
        float[] r7 = SRGB_TO_XYZ[1];
        return ((r3 * r7[0]) + (r4 * r7[1])) + (r6 * r7[2]);
    }

    static float yFromLStar(float r6) {
        if (r6 <= 8.0f) goto L7;
        float r7 = (float) Math.pow((((double) r6) + 16.0d) / 116.0d, 3.0d);
    L6:
        return r7 * 100.0f;
    L7:
        r7 = r6 / 903.2963f;
        goto L6
    }
}
