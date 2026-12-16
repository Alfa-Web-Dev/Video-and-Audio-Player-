package androidx.transition;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Path;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.core.content.res.TypedArrayUtils;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes2.dex */
public class ArcMotion extends PathMotion {
    private static final float DEFAULT_MAX_ANGLE_DEGREES = 70.0f;
    private static final float DEFAULT_MAX_TANGENT = 0.0f;
    private static final float DEFAULT_MIN_ANGLE_DEGREES = 0.0f;
    private float mMaximumAngle;
    private float mMaximumTangent;
    private float mMinimumHorizontalAngle;
    private float mMinimumHorizontalTangent;
    private float mMinimumVerticalAngle;
    private float mMinimumVerticalTangent;

    static {
        DEFAULT_MAX_TANGENT = (float) Math.tan(Math.toRadians(35.0d));
    }

    public ArcMotion() {
        this.mMinimumHorizontalAngle = 0.0f;
        this.mMinimumVerticalAngle = 0.0f;
        this.mMaximumAngle = DEFAULT_MAX_ANGLE_DEGREES;
        this.mMinimumHorizontalTangent = 0.0f;
        this.mMinimumVerticalTangent = 0.0f;
        this.mMaximumTangent = DEFAULT_MAX_TANGENT;
    }

    private static float toTangent(float r3) {
        if (r3 < 0.0f) goto L9;
        if (r3 > 90.0f) goto L9;
        return (float) Math.tan(Math.toRadians(r3 / 2.0f));
    L9:
        throw new IllegalArgumentException("Arc must be between 0 and 90 degrees");
    }

    public float getMaximumAngle() {
        return this.mMaximumAngle;
    }

    public float getMinimumHorizontalAngle() {
        return this.mMinimumHorizontalAngle;
    }

    public float getMinimumVerticalAngle() {
        return this.mMinimumVerticalAngle;
    }

    @Override // androidx.transition.PathMotion
    @NonNull
    public Path getPath(float r12, float r13, float r14, float r15) {
        Path r3 = new Path();
        r3.moveTo(r12, r13);
        float r4 = r14 - r12;
        float r5 = r15 - r13;
        float r6 = (r4 * r4) + (r5 * r5);
        float r7 = (r12 + r14) / 2.0f;
        float r8 = (r13 + r15) / 2.0f;
        float r9 = 0.25f * r6;
        if (r13 <= r15) goto L5;
        boolean r10 = true;
    L7:
        if (Math.abs(r4) >= Math.abs(r5)) goto L14;
        float r11 = Math.abs(r6 / (r5 * 2.0f));
        if (r10 == false) goto L11;
        float r16 = r11 + r15;
        float r17 = r14;
    L12:
        float r18 = this.mMinimumVerticalTangent;
    L13:
        float r19 = (r9 * r18) * r18;
        float r20 = r7 - r17;
        float r21 = r8 - r16;
        float r22 = (r20 * r20) + (r21 * r21);
        float r23 = this.mMaximumTangent;
        float r24 = (r9 * r23) * r23;
        if (r22 < r19) goto L27;
        if (r22 <= r24) goto L25;
        r19 = r24;
        goto L27
    L25:
        r19 = 0.0f;
    L27:
        if (r19 == 0.0f) goto L29;
        float r25 = (float) Math.sqrt(r19 / r22);
        r17 = ((r17 - r7) * r25) + r7;
        r16 = r8 + (r25 * (r16 - r8));
    L29:
        r3.cubicTo((r12 + r17) / 2.0f, (r13 + r16) / 2.0f, (r17 + r14) / 2.0f, (r16 + r15) / 2.0f, r14, r15);
        return r3;
    L11:
        r16 = r11 + r13;
        r17 = r12;
        goto L12
    L14:
        float r26 = r6 / (r4 * 2.0f);
        if (r10 == false) goto L17;
        r16 = r13;
        r17 = r26 + r12;
    L18:
        r18 = this.mMinimumHorizontalTangent;
        goto L13
    L17:
        r17 = r14 - r26;
        r16 = r15;
        goto L18
    L5:
        r10 = false;
        goto L7
    }

    public void setMaximumAngle(float r3) {
        this.mMaximumAngle = r3;
        this.mMaximumTangent = toTangent(r3);
    }

    public void setMinimumHorizontalAngle(float r3) {
        this.mMinimumHorizontalAngle = r3;
        this.mMinimumHorizontalTangent = toTangent(r3);
    }

    public void setMinimumVerticalAngle(float r3) {
        this.mMinimumVerticalAngle = r3;
        this.mMinimumVerticalTangent = toTangent(r3);
    }

    public ArcMotion(@NonNull Context r5, @NonNull AttributeSet r6) {
        super(r5, r6);
        this.mMinimumHorizontalAngle = 0.0f;
        this.mMinimumVerticalAngle = 0.0f;
        this.mMaximumAngle = DEFAULT_MAX_ANGLE_DEGREES;
        this.mMinimumHorizontalTangent = 0.0f;
        this.mMinimumVerticalTangent = 0.0f;
        this.mMaximumTangent = DEFAULT_MAX_TANGENT;
        TypedArray r7 = r5.obtainStyledAttributes(r6, Styleable.ARC_MOTION);
        XmlPullParser r8 = (XmlPullParser) r6;
        setMinimumVerticalAngle(TypedArrayUtils.getNamedFloat(r7, r8, "minimumVerticalAngle", 1, 0.0f));
        setMinimumHorizontalAngle(TypedArrayUtils.getNamedFloat(r7, r8, "minimumHorizontalAngle", 0, 0.0f));
        setMaximumAngle(TypedArrayUtils.getNamedFloat(r7, r8, "maximumAngle", 2, DEFAULT_MAX_ANGLE_DEGREES));
        r7.recycle();
    }
}
