package com.bumptech.glide.request.transition;

import android.content.Context;
import android.view.View;
import android.view.animation.Animation;

/* JADX INFO: loaded from: classes2.dex */
public class ViewTransition<R> implements Transition<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ViewTransitionAnimationFactory f25561a;

    interface ViewTransitionAnimationFactory {
        Animation a(Context r3);
    }

    ViewTransition(ViewTransitionAnimationFactory r3) {
        this.f25561a = r3;
    }

    @Override // com.bumptech.glide.request.transition.Transition
    public boolean a(Object r3, Transition.ViewAdapter r4) {
        View r5 = r4.getView();
        if (r5 == null) goto L7;
        r5.clearAnimation();
        r5.startAnimation(this.f25561a.a(r5.getContext()));
        return false;
    L7:
        return false;
    }
}
