package androidx.core.view.animation;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes.dex */
class PathInterpolatorApi14 implements Interpolator {
    private static final float PRECISION = 0.002f;
    private final float[] mX;
    private final float[] mY;

    PathInterpolatorApi14(Path r9) {
        PathMeasure r3 = new PathMeasure(r9, false);
        float r10 = r3.getLength();
        int r4 = (int) (r10 / 0.002f);
        int r5 = r4 + 1;
        this.mX = new float[r5];
        this.mY = new float[r5];
        float[] r6 = new float[2];
        int r7 = 0;
    L3:
        if (r7 >= r5) goto L5;
        r3.getPosTan((r7 * r10) / r4, r6, null);
        this.mX[r7] = r6[0];
        this.mY[r7] = r6[1];
        r7 = r7 + 1;
        goto L3
    }

    private static Path createCubic(float r7, float r8, float r9, float r10) {
        Path r3 = new Path();
        r3.moveTo(0.0f, 0.0f);
        r3.cubicTo(r7, r8, r9, r10, 1.0f, 1.0f);
        return r3;
    }

    private static Path createQuad(float r3, float r4) {
        Path r5 = new Path();
        r5.moveTo(0.0f, 0.0f);
        r5.quadTo(r3, r4, 1.0f, 1.0f);
        return r5;
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float r7) {
        if (r7 > 0.0f) goto L6;
        return 0.0f;
    L6:
        if (r7 < 1.0f) goto L8;
        return 1.0f;
    L8:
        int r3 = this.mX.length - 1;
        int r4 = 0;
    L10:
        if ((r3 - r4) <= 1) goto L15;
        int r5 = (r4 + r3) / 2;
        if (r7 < this.mX[r5]) goto L13;
        r4 = r5;
        goto L10
    L13:
        r3 = r5;
        goto L10
    L15:
        float[] r6 = this.mX;
        float r8 = r6[r3];
        float r9 = r6[r4];
        float r10 = r8 - r9;
        if (r10 == 0.0f) goto L18;
        float r11 = (r7 - r9) / r10;
        float[] r12 = this.mY;
        float r13 = r12[r4];
        return r13 + (r11 * (r12[r3] - r13));
    L18:
        return this.mY[r4];
    }

    PathInterpolatorApi14(float r3, float r4) {
        this(createQuad(r3, r4));
    }

    PathInterpolatorApi14(float r3, float r4, float r5, float r6) {
        this(createCubic(r3, r4, r5, r6));
    }
}
