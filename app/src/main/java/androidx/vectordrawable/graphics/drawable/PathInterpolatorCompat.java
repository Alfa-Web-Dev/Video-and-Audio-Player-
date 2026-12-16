package androidx.vectordrawable.graphics.drawable;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.util.AttributeSet;
import android.view.InflateException;
import android.view.animation.Interpolator;
import androidx.annotation.RestrictTo;
import androidx.core.content.res.TypedArrayUtils;
import androidx.core.graphics.PathParser;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public class PathInterpolatorCompat implements Interpolator {
    public static final double EPSILON = 1.0E-5d;
    public static final int MAX_NUM_POINTS = 3000;
    private static final float PRECISION = 0.002f;
    private float[] mX;
    private float[] mY;

    public PathInterpolatorCompat(Context r3, AttributeSet r4, XmlPullParser r5) {
        this(r3.getResources(), r3.getTheme(), r4, r5);
    }

    private void initCubic(float r8, float r9, float r10, float r11) {
        Path r3 = new Path();
        r3.moveTo(0.0f, 0.0f);
        r3.cubicTo(r8, r9, r10, r11, 1.0f, 1.0f);
        initPath(r3);
    }

    private void initPath(Path r11) {
        int r3 = 0;
        PathMeasure r4 = new PathMeasure(r11, false);
        float r12 = r4.getLength();
        int r5 = Math.min(3000, ((int) (r12 / 0.002f)) + 1);
        if (r5 <= 0) goto L30;
        this.mX = new float[r5];
        this.mY = new float[r5];
        float[] r6 = new float[2];
        int r7 = 0;
    L5:
        if (r7 >= r5) goto L8;
        r4.getPosTan((r7 * r12) / (r5 - 1), r6, null);
        this.mX[r7] = r6[0];
        this.mY[r7] = r6[1];
        r7 = r7 + 1;
        goto L5
    L8:
        if (Math.abs(this.mX[0]) <= 1.0E-5d) goto L10;
    L27:
        StringBuilder r8 = new StringBuilder();
        r8.append("The Path must start at (0,0) and end at (1,1) start: ");
        r8.append(this.mX[0]);
        r8.append(",");
        r8.append(this.mY[0]);
        r8.append(" end:");
        int r9 = r5 - 1;
        r8.append(this.mX[r9]);
        r8.append(",");
        r8.append(this.mY[r9]);
        throw new IllegalArgumentException(r8.toString());
    L10:
        if (Math.abs(this.mY[0]) > 1.0E-5d) goto L27;
        int r10 = r5 - 1;
        if (Math.abs(this.mX[r10] - 1.0f) > 1.0E-5d) goto L27;
        if (Math.abs(this.mY[r10] - 1.0f) > 1.0E-5d) goto L27;
        float r13 = 0.0f;
        int r14 = 0;
    L16:
        if (r3 >= r5) goto L23;
        float[] r15 = this.mX;
        int r16 = r14 + 1;
        float r17 = r15[r14];
        if (r17 < r13) goto L21;
        r15[r3] = r17;
        r3 = r3 + 1;
        r13 = r17;
        r14 = r16;
        goto L16
    L21:
        throw new IllegalArgumentException("The Path cannot loop back on itself, x :" + r17);
    L23:
        if (r4.nextContour() == true) goto L26;
        return;
    L26:
        throw new IllegalArgumentException("The Path should be continuous, can't have 2+ contours");
    L30:
        throw new IllegalArgumentException("The Path has a invalid length " + r12);
    }

    private void initQuad(float r3, float r4) {
        Path r5 = new Path();
        r5.moveTo(0.0f, 0.0f);
        r5.quadTo(r3, r4, 1.0f, 1.0f);
        initPath(r5);
    }

    private void parseInterpolatorFromTypeArray(TypedArray r8, XmlPullParser r9) {
        if (TypedArrayUtils.hasAttribute(r9, "pathData") == false) goto L11;
        String r10 = TypedArrayUtils.getNamedString(r8, r9, "pathData", 4);
        Path r11 = PathParser.createPathFromPathData(r10);
        if (r11 == null) goto L9;
        initPath(r11);
        return;
    L9:
        throw new InflateException("The path is null, which is created from " + r10);
    L11:
        if (TypedArrayUtils.hasAttribute(r9, "controlX1") == false) goto L26;
        if (TypedArrayUtils.hasAttribute(r9, "controlY1") == false) goto L24;
        float r3 = TypedArrayUtils.getNamedFloat(r8, r9, "controlX1", 0, 0.0f);
        float r4 = TypedArrayUtils.getNamedFloat(r8, r9, "controlY1", 1, 0.0f);
        boolean r5 = TypedArrayUtils.hasAttribute(r9, "controlX2");
        if (r5 != TypedArrayUtils.hasAttribute(r9, "controlY2")) goto L22;
        if (r5 == true) goto L19;
        initQuad(r3, r4);
        return;
    L19:
        initCubic(r3, r4, TypedArrayUtils.getNamedFloat(r8, r9, "controlX2", 2, 0.0f), TypedArrayUtils.getNamedFloat(r8, r9, "controlY2", 3, 0.0f));
        return;
    L22:
        throw new InflateException("pathInterpolator requires both controlX2 and controlY2 for cubic Beziers.");
    L24:
        throw new InflateException("pathInterpolator requires the controlY1 attribute");
    L26:
        throw new InflateException("pathInterpolator requires the controlX1 attribute");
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

    public PathInterpolatorCompat(Resources r3, Resources.Theme r4, AttributeSet r5, XmlPullParser r6) {
        TypedArray r7 = TypedArrayUtils.obtainAttributes(r3, r4, r5, AndroidResources.STYLEABLE_PATH_INTERPOLATOR);
        parseInterpolatorFromTypeArray(r7, r6);
        r7.recycle();
    }
}
