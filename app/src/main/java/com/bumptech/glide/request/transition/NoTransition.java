package com.bumptech.glide.request.transition;

import com.bumptech.glide.load.DataSource;

/* JADX INFO: loaded from: classes2.dex */
public class NoTransition<R> implements Transition<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final NoTransition f25552a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final TransitionFactory f25553b = null;

    public static class NoAnimationFactory<R> implements TransitionFactory<R> {
        public NoAnimationFactory() {
        }

        @Override // com.bumptech.glide.request.transition.TransitionFactory
        public Transition a(DataSource r3, boolean r4) {
            return NoTransition.f25552a;
        }
    }

    static {
        f25552a = new NoTransition();
        f25553b = new NoAnimationFactory();
    }

    public NoTransition() {
    }

    public static Transition b() {
        return f25552a;
    }

    public static TransitionFactory c() {
        return f25553b;
    }

    @Override // com.bumptech.glide.request.transition.Transition
    public boolean a(Object r3, Transition.ViewAdapter r4) {
        return false;
    }
}
