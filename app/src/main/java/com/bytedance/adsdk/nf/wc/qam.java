package com.bytedance.adsdk.nf.wc;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.os.Build;
import com.airbnb.lottie.utils.a;
import com.airbnb.lottie.utils.b;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes2.dex */
public abstract class qam extends ValueAnimator {
    private final Set<Animator.AnimatorPauseListener> lej;
    private final Set<Animator.AnimatorListener> nf;
    private final Set<ValueAnimator.AnimatorUpdateListener> qam;

    public qam() {
        this.qam = new CopyOnWriteArraySet();
        this.nf = new CopyOnWriteArraySet();
        this.lej = new CopyOnWriteArraySet();
    }

    @Override // android.animation.Animator
    public void addListener(Animator.AnimatorListener r3) {
        this.nf.add(r3);
    }

    @Override // android.animation.Animator
    public void addPauseListener(Animator.AnimatorPauseListener r3) {
        this.lej.add(r3);
    }

    @Override // android.animation.ValueAnimator
    public void addUpdateListener(ValueAnimator.AnimatorUpdateListener r3) {
        this.qam.add(r3);
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public long getStartDelay() {
        throw new UnsupportedOperationException("LottieAnimator does not support getStartDelay.");
    }

    void jdl() {
        Iterator<Animator.AnimatorPauseListener> r3 = this.lej.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        r3.next().onAnimationResume(this);
        goto L4
    }

    void lej() {
        Iterator<ValueAnimator.AnimatorUpdateListener> r3 = this.qam.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        r3.next().onAnimationUpdate(this);
        goto L4
    }

    void nf(boolean r5) {
        Iterator<Animator.AnimatorListener> r3 = this.nf.iterator();
    L4:
        if (r3.hasNext() == false) goto L9;
        Animator.AnimatorListener r4 = r3.next();
        if (Build.VERSION.SDK_INT >= 26) goto L7;
        r4.onAnimationEnd(this);
        goto L4
    L7:
        a.a(r4, this, r5);
        goto L4
    }

    void qam(boolean r5) {
        Iterator<Animator.AnimatorListener> r3 = this.nf.iterator();
    L4:
        if (r3.hasNext() == false) goto L9;
        Animator.AnimatorListener r4 = r3.next();
        if (Build.VERSION.SDK_INT >= 26) goto L7;
        r4.onAnimationStart(this);
        goto L4
    L7:
        b.a(r4, this, r5);
        goto L4
    }

    @Override // android.animation.Animator
    public void removeAllListeners() {
        this.nf.clear();
    }

    @Override // android.animation.ValueAnimator
    public void removeAllUpdateListeners() {
        this.qam.clear();
    }

    @Override // android.animation.Animator
    public void removeListener(Animator.AnimatorListener r3) {
        this.nf.remove(r3);
    }

    @Override // android.animation.Animator
    public void removePauseListener(Animator.AnimatorPauseListener r3) {
        this.lej.remove(r3);
    }

    @Override // android.animation.ValueAnimator
    public void removeUpdateListener(ValueAnimator.AnimatorUpdateListener r3) {
        this.qam.remove(r3);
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

    void sh() {
        Iterator<Animator.AnimatorPauseListener> r3 = this.lej.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        r3.next().onAnimationPause(this);
        goto L4
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public ValueAnimator setDuration(long r3) {
        throw new UnsupportedOperationException("LottieAnimator does not support setDuration.");
    }

    void nf() {
        Iterator<Animator.AnimatorListener> r3 = this.nf.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        r3.next().onAnimationCancel(this);
        goto L4
    }

    void qam() {
        Iterator<Animator.AnimatorListener> r3 = this.nf.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        r3.next().onAnimationRepeat(this);
        goto L4
    }
}
