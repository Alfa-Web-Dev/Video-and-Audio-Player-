package com.airbnb.lottie.utils;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.os.Build;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseLottieAnimator extends ValueAnimator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f23233a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set f23234b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set f23235c;

    public BaseLottieAnimator() {
        this.f23233a = new CopyOnWriteArraySet();
        this.f23234b = new CopyOnWriteArraySet();
        this.f23235c = new CopyOnWriteArraySet();
    }

    @Override // android.animation.Animator
    public void addListener(Animator.AnimatorListener r3) {
        this.f23234b.add(r3);
    }

    @Override // android.animation.Animator
    public void addPauseListener(Animator.AnimatorPauseListener r3) {
        this.f23235c.add(r3);
    }

    @Override // android.animation.ValueAnimator
    public void addUpdateListener(ValueAnimator.AnimatorUpdateListener r3) {
        this.f23233a.add(r3);
    }

    void b() {
        Iterator r3 = this.f23234b.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        ((Animator.AnimatorListener) r3.next()).onAnimationCancel(this);
        goto L4
    }

    void c(boolean r5) {
        Iterator r3 = this.f23234b.iterator();
    L4:
        if (r3.hasNext() == false) goto L9;
        Animator.AnimatorListener r4 = (Animator.AnimatorListener) r3.next();
        if (Build.VERSION.SDK_INT >= 26) goto L7;
        r4.onAnimationEnd(this);
        goto L4
    L7:
        a.a(r4, this, r5);
        goto L4
    }

    void e() {
        Iterator r3 = this.f23235c.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        ((Animator.AnimatorPauseListener) r3.next()).onAnimationPause(this);
        goto L4
    }

    void f() {
        Iterator r3 = this.f23234b.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        ((Animator.AnimatorListener) r3.next()).onAnimationRepeat(this);
        goto L4
    }

    void g() {
        Iterator r3 = this.f23235c.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        ((Animator.AnimatorPauseListener) r3.next()).onAnimationResume(this);
        goto L4
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public long getStartDelay() {
        throw new UnsupportedOperationException("LottieAnimator does not support getStartDelay.");
    }

    void h(boolean r5) {
        Iterator r3 = this.f23234b.iterator();
    L4:
        if (r3.hasNext() == false) goto L9;
        Animator.AnimatorListener r4 = (Animator.AnimatorListener) r3.next();
        if (Build.VERSION.SDK_INT >= 26) goto L7;
        r4.onAnimationStart(this);
        goto L4
    L7:
        b.a(r4, this, r5);
        goto L4
    }

    void i() {
        Iterator r3 = this.f23233a.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        ((ValueAnimator.AnimatorUpdateListener) r3.next()).onAnimationUpdate(this);
        goto L4
    }

    @Override // android.animation.Animator
    public void removeAllListeners() {
        this.f23234b.clear();
    }

    @Override // android.animation.ValueAnimator
    public void removeAllUpdateListeners() {
        this.f23233a.clear();
    }

    @Override // android.animation.Animator
    public void removeListener(Animator.AnimatorListener r3) {
        this.f23234b.remove(r3);
    }

    @Override // android.animation.Animator
    public void removePauseListener(Animator.AnimatorPauseListener r3) {
        this.f23235c.remove(r3);
    }

    @Override // android.animation.ValueAnimator
    public void removeUpdateListener(ValueAnimator.AnimatorUpdateListener r3) {
        this.f23233a.remove(r3);
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public /* bridge */ /* synthetic */ Animator setDuration(long r3) {
        return setDuration(r3);
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public void setInterpolator(TimeInterpolator r3) {
        throw new UnsupportedOperationException("LottieAnimator does not support setInterpolator.");
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public void setStartDelay(long r3) {
        throw new UnsupportedOperationException("LottieAnimator does not support setStartDelay.");
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public ValueAnimator setDuration(long r3) {
        throw new UnsupportedOperationException("LottieAnimator does not support setDuration.");
    }
}
