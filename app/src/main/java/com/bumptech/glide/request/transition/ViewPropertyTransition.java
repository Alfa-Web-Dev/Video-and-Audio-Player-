package com.bumptech.glide.request.transition;

import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public class ViewPropertyTransition<R> implements Transition<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Animator f25560a;

    public interface Animator {
        void animate(View r3);
    }

    public ViewPropertyTransition(Animator r3) {
        this.f25560a = r3;
    }

    @Override // com.bumptech.glide.request.transition.Transition
    public boolean a(Object r3, Transition.ViewAdapter r4) {
        if (r4.getView() == null) goto L7;
        this.f25560a.animate(r4.getView());
        return false;
    L7:
        return false;
    }
}
