package com.bumptech.glide;

import com.bumptech.glide.TransitionOptions;
import com.bumptech.glide.request.transition.NoTransition;
import com.bumptech.glide.request.transition.TransitionFactory;
import com.bumptech.glide.request.transition.ViewAnimationFactory;
import com.bumptech.glide.request.transition.ViewPropertyAnimationFactory;
import com.bumptech.glide.request.transition.ViewPropertyTransition;
import com.bumptech.glide.util.Preconditions;
import com.bumptech.glide.util.Util;

/* JADX INFO: loaded from: classes2.dex */
public abstract class TransitionOptions<CHILD extends TransitionOptions<CHILD, TranscodeType>, TranscodeType> implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TransitionFactory f24445a;

    public TransitionOptions() {
        this.f24445a = NoTransition.c();
    }

    private TransitionOptions e() {
        return this;
    }

    public final TransitionOptions b() {
        return (TransitionOptions) super.clone();
    L4:
        e = move-exception;
        throw new RuntimeException(e);
    }

    final TransitionFactory c() {
        return this.f24445a;
    }

    public /* bridge */ /* synthetic */ Object clone() {
        return b();
    }

    public boolean equals(Object r3) {
        if ((r3 instanceof TransitionOptions) == true) goto L5;
        return false;
    L5:
        return Util.e(this.f24445a, ((TransitionOptions) r3).f24445a);
    }

    public final TransitionOptions f(int r3) {
        return g(new ViewAnimationFactory(r3));
    }

    public final TransitionOptions g(TransitionFactory r3) {
        this.f24445a = (TransitionFactory) Preconditions.d(r3);
        return e();
    }

    public final TransitionOptions h(ViewPropertyTransition.Animator r3) {
        return g(new ViewPropertyAnimationFactory(r3));
    }

    public int hashCode() {
        TransitionFactory r3 = this.f24445a;
        if (r3 != null) goto L5;
        return 0;
    L5:
        return r3.hashCode();
    }
}
