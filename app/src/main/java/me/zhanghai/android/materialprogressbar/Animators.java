package me.zhanghai.android.materialprogressbar;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Path;
import androidx.constraintlayout.motion.widget.Key;
import me.zhanghai.android.materialprogressbar.internal.ObjectAnimatorCompat;

/* JADX INFO: loaded from: classes7.dex */
class Animators {
    private static final Path PATH_INDETERMINATE_HORIZONTAL_RECT1_SCALE_X = null;
    private static final Path PATH_INDETERMINATE_HORIZONTAL_RECT1_TRANSLATE_X = null;
    private static final Path PATH_INDETERMINATE_HORIZONTAL_RECT2_SCALE_X = null;
    private static final Path PATH_INDETERMINATE_HORIZONTAL_RECT2_TRANSLATE_X = null;

    static {
        Path r3 = new Path();
        PATH_INDETERMINATE_HORIZONTAL_RECT1_TRANSLATE_X = r3;
        r3.moveTo(-522.6f, 0.0f);
        r3.rCubicTo(48.89972f, 0.0f, 166.02657f, 0.0f, 301.2173f, 0.0f);
        r3.rCubicTo(197.58128f, 0.0f, 420.9827f, 0.0f, 420.9827f, 0.0f);
        Path r4 = new Path();
        PATH_INDETERMINATE_HORIZONTAL_RECT1_SCALE_X = r4;
        r4.moveTo(0.0f, 0.1f);
        r4.lineTo(1.0f, 0.8268492f);
        r4.lineTo(2.0f, 0.1f);
        Path r8 = new Path();
        PATH_INDETERMINATE_HORIZONTAL_RECT2_TRANSLATE_X = r8;
        r8.moveTo(-197.6f, 0.0f);
        r8.rCubicTo(14.28182f, 0.0f, 85.07782f, 0.0f, 135.54689f, 0.0f);
        r8.rCubicTo(54.26191f, 0.0f, 90.42461f, 0.0f, 168.24332f, 0.0f);
        r8.rCubicTo(144.72154f, 0.0f, 316.40982f, 0.0f, 316.40982f, 0.0f);
        Path r5 = new Path();
        PATH_INDETERMINATE_HORIZONTAL_RECT2_SCALE_X = r5;
        r5.moveTo(0.0f, 0.1f);
        r5.lineTo(1.0f, 0.5713795f);
        r5.lineTo(2.0f, 0.90995026f);
        r5.lineTo(3.0f, 0.1f);
    }

    private Animators() {
    }

    public static Animator createIndeterminate(Object r8) {
        ObjectAnimator r3 = ObjectAnimator.ofFloat(r8, "trimPathStart", new float[]{0.0f, 0.75f});
        r3.setDuration(1333);
        r3.setInterpolator(Interpolators.TRIM_PATH_START.INSTANCE);
        r3.setRepeatCount(-1);
        ObjectAnimator r5 = ObjectAnimator.ofFloat(r8, "trimPathEnd", new float[]{0.0f, 0.75f});
        r5.setDuration(1333);
        r5.setInterpolator(Interpolators.TRIM_PATH_END.INSTANCE);
        r5.setRepeatCount(-1);
        ObjectAnimator r9 = ObjectAnimator.ofFloat(r8, "trimPathOffset", new float[]{0.0f, 0.25f});
        r9.setDuration(1333);
        r9.setInterpolator(Interpolators.LINEAR.INSTANCE);
        r9.setRepeatCount(-1);
        AnimatorSet r4 = new AnimatorSet();
        r4.playTogether(new Animator[]{r3, r5, r9});
        return r4;
    }

    public static Animator createIndeterminateHorizontalRect1(Object r7) {
        ObjectAnimator r3 = ObjectAnimatorCompat.ofFloat(r7, "translateX", null, PATH_INDETERMINATE_HORIZONTAL_RECT1_TRANSLATE_X);
        r3.setDuration(2000);
        r3.setInterpolator(Interpolators.INDETERMINATE_HORIZONTAL_RECT1_TRANSLATE_X.INSTANCE);
        r3.setRepeatCount(-1);
        ObjectAnimator r8 = ObjectAnimatorCompat.ofFloat(r7, null, "scaleX", PATH_INDETERMINATE_HORIZONTAL_RECT1_SCALE_X);
        r8.setDuration(2000);
        r8.setInterpolator(Interpolators.INDETERMINATE_HORIZONTAL_RECT1_SCALE_X.INSTANCE);
        r8.setRepeatCount(-1);
        AnimatorSet r4 = new AnimatorSet();
        r4.playTogether(new Animator[]{r3, r8});
        return r4;
    }

    public static Animator createIndeterminateHorizontalRect2(Object r7) {
        ObjectAnimator r3 = ObjectAnimatorCompat.ofFloat(r7, "translateX", null, PATH_INDETERMINATE_HORIZONTAL_RECT2_TRANSLATE_X);
        r3.setDuration(2000);
        r3.setInterpolator(Interpolators.INDETERMINATE_HORIZONTAL_RECT2_TRANSLATE_X.INSTANCE);
        r3.setRepeatCount(-1);
        ObjectAnimator r8 = ObjectAnimatorCompat.ofFloat(r7, null, "scaleX", PATH_INDETERMINATE_HORIZONTAL_RECT2_SCALE_X);
        r8.setDuration(2000);
        r8.setInterpolator(Interpolators.INDETERMINATE_HORIZONTAL_RECT2_SCALE_X.INSTANCE);
        r8.setRepeatCount(-1);
        AnimatorSet r4 = new AnimatorSet();
        r4.playTogether(new Animator[]{r3, r8});
        return r4;
    }

    public static Animator createIndeterminateRotation(Object r3) {
        ObjectAnimator r4 = ObjectAnimator.ofFloat(r3, Key.ROTATION, new float[]{0.0f, 720.0f});
        r4.setDuration(6665);
        r4.setInterpolator(Interpolators.LINEAR.INSTANCE);
        r4.setRepeatCount(-1);
        return r4;
    }
}
