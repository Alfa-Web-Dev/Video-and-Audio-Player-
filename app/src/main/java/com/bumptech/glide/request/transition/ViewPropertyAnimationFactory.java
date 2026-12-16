package com.bumptech.glide.request.transition;

import com.bumptech.glide.load.DataSource;

/* JADX INFO: loaded from: classes2.dex */
public class ViewPropertyAnimationFactory<R> implements TransitionFactory<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ViewPropertyTransition.Animator f25558a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ViewPropertyTransition f25559b;

    public ViewPropertyAnimationFactory(ViewPropertyTransition.Animator r3) {
        this.f25558a = r3;
    }

    @Override // com.bumptech.glide.request.transition.TransitionFactory
    public Transition a(DataSource r3, boolean r4) {
        if (r3 == DataSource.f24539e) goto L12;
        if (r4 == false) goto L12;
        if (this.f25559b != null) goto L10;
        this.f25559b = new ViewPropertyTransition(this.f25558a);
    L10:
        return this.f25559b;
    L12:
        return NoTransition.b();
    }
}
