package androidx.media3.effect;

import android.graphics.Matrix;
import androidx.media3.common.util.Size;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class MatrixUtils {
    private static final float[][] NDC_CUBE = null;

    static {
        NDC_CUBE = new float[][]{new float[]{1.0f, 0.0f, 0.0f, 1.0f}, new float[]{-1.0f, 0.0f, 0.0f, 1.0f}, new float[]{0.0f, 1.0f, 0.0f, 1.0f}, new float[]{0.0f, -1.0f, 0.0f, 1.0f}, new float[]{0.0f, 0.0f, 1.0f, 1.0f}, new float[]{0.0f, 0.0f, -1.0f, 1.0f}};
    }

    private MatrixUtils() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ImmutableList<float[]> clipConvexPolygonToNdcRange(ImmutableList<float[]> r11) {
        if (r11.size() < 3) goto L5;
        boolean r3 = true;
    L6:
        Preconditions.e(r3, "A polygon must have at least 3 vertices.");
        ImmutableList.Builder r12 = new ImmutableList.Builder().k(r11);
        float[][] r4 = NDC_CUBE;
        int r5 = r4.length;
        int r6 = 0;
        ImmutableList.Builder r13 = r12;
    L7:
        if (r6 >= r5) goto L27;
        float[] r7 = r4[r6];
        ImmutableList r14 = r13.m();
        ImmutableList.Builder r8 = new ImmutableList.Builder();
        int r9 = 0;
    L10:
        if (r9 >= r14.size()) goto L25;
        float[] r10 = (float[]) r14.get(r9);
        float[] r15 = (float[]) r14.get(((r14.size() + r9) - 1) % r14.size());
        if (isInsideClippingHalfSpace(r10, r7) == false) goto L20;
        if (isInsideClippingHalfSpace(r15, r7) == true) goto L18;
        float[] r16 = computeIntersectionPoint(r7, r7, r15, r10);
        if (Arrays.equals(r10, r16) == true) goto L18;
        r8.i(r16);
    L18:
        r8.i(r10);
    L24:
        r9 = r9 + 1;
        goto L10
    L20:
        if (isInsideClippingHalfSpace(r15, r7) == false) goto L24;
        float[] r17 = computeIntersectionPoint(r7, r7, r15, r10);
        if (Arrays.equals(r15, r17) == true) goto L24;
        r8.i(r17);
        goto L24
    L25:
        r6 = r6 + 1;
        r13 = r8;
        goto L7
    L27:
        return r13.m();
    L5:
        r3 = false;
        goto L6
    }

    private static float[] computeIntersectionPoint(float[] r11, float[] r12, float[] r13, float[] r14) {
        if (r12.length != 4) goto L5;
        boolean r3 = true;
    L6:
        Preconditions.e(r3, "Expecting 4 plane parameters");
        float r4 = r11[0];
        float r5 = r13[0];
        float r6 = r12[0];
        float r7 = r11[1];
        float r8 = r13[1];
        float r9 = r12[1];
        float r15 = r11[2];
        float r16 = r13[2];
        float r17 = r12[2];
        float r10 = (((r4 - r5) * r6) + ((r7 - r8) * r9)) + ((r15 - r16) * r17);
        float r18 = r14[0];
        float r19 = (r18 - r5) * r6;
        float r20 = r14[1];
        float r110 = r14[2];
        float r21 = r10 / ((r19 + ((r20 - r8) * r9)) + ((r110 - r16) * r17));
        return new float[]{r5 + ((r18 - r5) * r21), r8 + ((r20 - r8) * r21), r16 + ((r110 - r16) * r21), 1.0f};
    L5:
        r3 = false;
        goto L6
    }

    public static Size configureAndGetOutputSize(int r4, int r5, List<GlMatrixTransformation> r6) {
        int r3 = 0;
        boolean r7 = true;
        if (r4 <= 0) goto L5;
        boolean r8 = true;
    L6:
        Preconditions.e(r8, "inputWidth must be positive");
        if (r5 > 0) goto L10;
        r7 = false;
    L10:
        Preconditions.e(r7, "inputHeight must be positive");
        Size r9 = new Size(r4, r5);
    L12:
        if (r3 >= r6.size()) goto L14;
        r9 = r6.get(r3).configure(r9.getWidth(), r9.getHeight());
        r3 = r3 + 1;
        goto L12
    L14:
        return r9;
    L5:
        r8 = false;
        goto L6
    }

    public static float[] getGlMatrixArray(Matrix r3) {
        float[] r4 = new float[9];
        r3.getValues(r4);
        float[] r5 = getMatrix4x4Array(r4);
        float[] r6 = new float[16];
        android.opengl.Matrix.transposeM(r6, 0, r5, 0);
        return r6;
    }

    private static float[] getMatrix4x4Array(float[] r7) {
        float[] r3 = new float[16];
        r3[10] = 1.0f;
        int r4 = 0;
    L4:
        if (r4 >= 3) goto L16;
        int r5 = 0;
    L6:
        if (r5 >= 3) goto L15;
        if (r4 != 2) goto L10;
        int r6 = 3;
    L11:
        if (r5 != 2) goto L13;
        int r8 = 3;
    L14:
        r3[(r6 * 4) + r8] = r7[(r4 * 3) + r5];
        r5 = r5 + 1;
        goto L6
    L13:
        r8 = r5;
        goto L14
    L10:
        r6 = r4;
        goto L11
    L15:
        r4 = r4 + 1;
        goto L4
    L16:
        return r3;
    }

    private static boolean isInsideClippingHalfSpace(float[] r5, float[] r6) {
        if (r6.length != 4) goto L5;
        boolean r3 = true;
    L6:
        Preconditions.e(r3, "Expecting 4 plane parameters");
        if ((((r6[0] * r5[0]) + (r6[1] * r5[1])) + (r6[2] * r5[2])) > r6[3]) goto L9;
        return true;
    L9:
        return false;
    L5:
        r3 = false;
        goto L6
    }

    public static ImmutableList<float[]> transformPoints(float[] r10, ImmutableList<float[]> r11) {
        ImmutableList.Builder r3 = new ImmutableList.Builder();
        int r4 = 0;
    L4:
        if (r4 >= r11.size()) goto L7;
        float[] r5 = new float[4];
        float[] r6 = r10;
        android.opengl.Matrix.multiplyMV(r5, 0, r6, 0, r11.get(r4), 0);
        float r12 = r5[0];
        float r7 = r5[3];
        r5[0] = r12 / r7;
        r5[1] = r5[1] / r7;
        r5[2] = r5[2] / r7;
        r5[3] = 1.0f;
        r3.i(r5);
        r4 = r4 + 1;
        r10 = r6;
        goto L4
    L7:
        return r3.m();
    }
}
