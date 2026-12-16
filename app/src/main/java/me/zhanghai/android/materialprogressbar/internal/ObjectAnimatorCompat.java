package me.zhanghai.android.materialprogressbar.internal;

import android.animation.ObjectAnimator;
import android.graphics.Path;
import android.util.Property;

/* JADX INFO: loaded from: classes7.dex */
public class ObjectAnimatorCompat {
    private ObjectAnimatorCompat() {
    }

    public static ObjectAnimator ofArgb(Object r3, String r4, int... r5) {
        return ObjectAnimatorCompatLollipop.ofArgb(r3, r4, r5);
    }

    public static ObjectAnimator ofFloat(Object r3, String r4, String r5, Path r6) {
        return ObjectAnimatorCompatLollipop.ofFloat(r3, r4, r5, r6);
    }

    public static ObjectAnimator ofInt(Object r3, String r4, String r5, Path r6) {
        return ObjectAnimatorCompatLollipop.ofInt(r3, r4, r5, r6);
    }

    public static <T> ObjectAnimator ofArgb(T r3, Property<T, Integer> r4, int... r5) {
        return ObjectAnimatorCompatLollipop.ofArgb(r3, r4, r5);
    }

    public static <T> ObjectAnimator ofFloat(T r3, Property<T, Float> r4, Property<T, Float> r5, Path r6) {
        return ObjectAnimatorCompatLollipop.ofFloat(r3, r4, r5, r6);
    }

    public static <T> ObjectAnimator ofInt(T r3, Property<T, Integer> r4, Property<T, Integer> r5, Path r6) {
        return ObjectAnimatorCompatLollipop.ofInt(r3, r4, r5, r6);
    }
}
