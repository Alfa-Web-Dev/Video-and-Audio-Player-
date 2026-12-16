package me.zhanghai.android.materialprogressbar.internal;

import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.util.Property;
import androidx.annotation.Size;

/* JADX INFO: loaded from: classes7.dex */
class ObjectAnimatorCompatBase {
    private static final int NUM_POINTS = 201;

    private ObjectAnimatorCompatBase() {
    }

    private static void calculateXYValues(Path r6, @Size(201) float[] r7, @Size(201) float[] r8) {
        PathMeasure r3 = new PathMeasure(r6, false);
        float r9 = r3.getLength();
        float[] r4 = new float[2];
        int r5 = 0;
    L4:
        if (r5 >= 201) goto L6;
        r3.getPosTan((r5 * r9) / 200.0f, r4, null);
        r7[r5] = r4[0];
        r8[r5] = r4[1];
        r5 = r5 + 1;
        goto L4
    }

    public static ObjectAnimator ofArgb(Object r3, String r4, int... r5) {
        ObjectAnimator r6 = ObjectAnimator.ofInt(r3, r4, r5);
        r6.setEvaluator(new ArgbEvaluator());
        return r6;
    }

    public static ObjectAnimator ofFloat(Object r3, String r4, String r5, Path r6) {
        float[] r7 = new float[201];
        float[] r8 = new float[201];
        calculateXYValues(r6, r7, r8);
        return ObjectAnimator.ofPropertyValuesHolder(r3, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(r4, r7), PropertyValuesHolder.ofFloat(r5, r8)});
    }

    public static ObjectAnimator ofInt(Object r3, String r4, String r5, Path r6) {
        int[] r7 = new int[201];
        int[] r8 = new int[201];
        calculateXYValues(r6, r7, r8);
        return ObjectAnimator.ofPropertyValuesHolder(r3, new PropertyValuesHolder[]{PropertyValuesHolder.ofInt(r4, r7), PropertyValuesHolder.ofInt(r5, r8)});
    }

    public static <T> ObjectAnimator ofArgb(T r3, Property<T, Integer> r4, int... r5) {
        ObjectAnimator r6 = ObjectAnimator.ofInt(r3, r4, r5);
        r6.setEvaluator(new ArgbEvaluator());
        return r6;
    }

    private static void calculateXYValues(Path r6, @Size(201) int[] r7, @Size(201) int[] r8) {
        PathMeasure r3 = new PathMeasure(r6, false);
        float r9 = r3.getLength();
        float[] r4 = new float[2];
        int r5 = 0;
    L4:
        if (r5 >= 201) goto L6;
        r3.getPosTan((r5 * r9) / 200.0f, r4, null);
        r7[r5] = Math.round(r4[0]);
        r8[r5] = Math.round(r4[1]);
        r5 = r5 + 1;
        goto L4
    }

    public static <T> ObjectAnimator ofFloat(T r3, Property<T, Float> r4, Property<T, Float> r5, Path r6) {
        float[] r7 = new float[201];
        float[] r8 = new float[201];
        calculateXYValues(r6, r7, r8);
        return ObjectAnimator.ofPropertyValuesHolder(r3, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(r4, r7), PropertyValuesHolder.ofFloat(r5, r8)});
    }

    public static <T> ObjectAnimator ofInt(T r3, Property<T, Integer> r4, Property<T, Integer> r5, Path r6) {
        int[] r7 = new int[201];
        int[] r8 = new int[201];
        calculateXYValues(r6, r7, r8);
        return ObjectAnimator.ofPropertyValuesHolder(r3, new PropertyValuesHolder[]{PropertyValuesHolder.ofInt(r4, r7), PropertyValuesHolder.ofInt(r5, r8)});
    }
}
