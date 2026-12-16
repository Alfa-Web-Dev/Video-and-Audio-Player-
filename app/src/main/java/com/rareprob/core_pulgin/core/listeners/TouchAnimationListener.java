package com.rareprob.core_pulgin.core.listeners;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewPropertyAnimator;

/* JADX INFO: loaded from: classes5.dex */
public abstract class TouchAnimationListener implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f58919a;

    public TouchAnimationListener() {
        this.f58919a = true;
    }

    static /* bridge */ /* synthetic */ void a(TouchAnimationListener r3, View r4) {
        r3.c(r4);
    }

    static /* bridge */ /* synthetic */ ViewPropertyAnimator b(TouchAnimationListener r3, View r4) {
        return r3.f(r4);
    }

    private void c(final View r4) {
        if (this.f58919a == true) goto L5;
        return;
    L5:
        r4.setEnabled(false);
        r4.setFocusable(false);
        r4.setFocusableInTouchMode(false);
        r4.postDelayed(new AnonymousClass2(this, r4), 750);
    }

    private ViewPropertyAnimator e(View r3) {
        return r3.animate().scaleX(0.95f).scaleY(0.95f).setDuration(50);
    }

    private ViewPropertyAnimator f(View r3) {
        return r3.animate().scaleX(1.0f).scaleY(1.0f).setDuration(50).withEndAction(new AnonymousClass3(this));
    }

    public abstract void d();

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(final View r3, MotionEvent r4) {
        if (r4.getAction() != 1) goto L6;
        e(r3).withEndAction(new AnonymousClass1(this, r3));
    L6:
        return true;
    }
}
