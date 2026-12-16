package com.google.android.material.animation;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public class MotionTiming {
    private long delay;
    private long duration;

    @Nullable
    private TimeInterpolator interpolator;
    private int repeatCount;
    private int repeatMode;

    public MotionTiming(long r3, long r4) {
        this.interpolator = null;
        this.repeatCount = 0;
        this.repeatMode = 1;
        this.delay = r3;
        this.duration = r4;
    }

    @NonNull
    static MotionTiming createFromAnimator(@NonNull ValueAnimator r6) {
        MotionTiming r3 = new MotionTiming(r6.getStartDelay(), r6.getDuration(), getInterpolatorCompat(r6));
        r3.repeatCount = r6.getRepeatCount();
        r3.repeatMode = r6.getRepeatMode();
        return r3;
    }

    private static TimeInterpolator getInterpolatorCompat(@NonNull ValueAnimator r3) {
        TimeInterpolator r4 = r3.getInterpolator();
        if ((r4 instanceof AccelerateDecelerateInterpolator) == true) goto L15;
        if (r4 == null) goto L15;
        if ((r4 instanceof AccelerateInterpolator) == false) goto L11;
        return AnimationUtils.FAST_OUT_LINEAR_IN_INTERPOLATOR;
    L11:
        if ((r4 instanceof DecelerateInterpolator) == true) goto L13;
        return r4;
    L13:
        return AnimationUtils.LINEAR_OUT_SLOW_IN_INTERPOLATOR;
    L15:
        return AnimationUtils.FAST_OUT_SLOW_IN_INTERPOLATOR;
    }

    public void apply(@NonNull Animator r3) {
        r3.setStartDelay(getDelay());
        r3.setDuration(getDuration());
        r3.setInterpolator(getInterpolator());
        if ((r3 instanceof ValueAnimator) == false) goto L6;
        ValueAnimator r4 = (ValueAnimator) r3;
        r4.setRepeatCount(getRepeatCount());
        r4.setRepeatMode(getRepeatMode());
        return;
    }

    public boolean equals(@Nullable Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if ((r7 instanceof MotionTiming) == true) goto L8;
        return false;
    L8:
        MotionTiming r8 = (MotionTiming) r7;
        if (getDelay() == r8.getDelay()) goto L12;
        return false;
    L12:
        if (getDuration() == r8.getDuration()) goto L15;
        return false;
    L15:
        if (getRepeatCount() == r8.getRepeatCount()) goto L18;
        return false;
    L18:
        if (getRepeatMode() == r8.getRepeatMode()) goto L21;
        return false;
    L21:
        return getInterpolator().getClass().equals(r8.getInterpolator().getClass());
    }

    public long getDelay() {
        return this.delay;
    }

    public long getDuration() {
        return this.duration;
    }

    @Nullable
    public TimeInterpolator getInterpolator() {
        TimeInterpolator r3 = this.interpolator;
        if (r3 == null) goto L6;
        return r3;
    L6:
        return AnimationUtils.FAST_OUT_SLOW_IN_INTERPOLATOR;
    }

    public int getRepeatCount() {
        return this.repeatCount;
    }

    public int getRepeatMode() {
        return this.repeatMode;
    }

    public int hashCode() {
        return (((((((((int) (getDelay() ^ (getDelay() >>> 32))) * 31) + ((int) (getDuration() ^ (getDuration() >>> 32)))) * 31) + getInterpolator().getClass().hashCode()) * 31) + getRepeatCount()) * 31) + getRepeatMode();
    }

    @NonNull
    public String toString() {
        return '\n' + getClass().getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " delay: " + getDelay() + " duration: " + getDuration() + " interpolator: " + getInterpolator().getClass() + " repeatCount: " + getRepeatCount() + " repeatMode: " + getRepeatMode() + "}\n";
    }

    public MotionTiming(long r3, long r4, @NonNull TimeInterpolator r6) {
        this.repeatCount = 0;
        this.repeatMode = 1;
        this.delay = r3;
        this.duration = r4;
        this.interpolator = r6;
    }
}
