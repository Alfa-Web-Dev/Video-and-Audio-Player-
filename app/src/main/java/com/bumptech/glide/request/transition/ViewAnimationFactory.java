package com.bumptech.glide.request.transition;

import android.content.Context;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import com.bumptech.glide.load.DataSource;

/* JADX INFO: loaded from: classes2.dex */
public class ViewAnimationFactory<R> implements TransitionFactory<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ViewTransition.ViewTransitionAnimationFactory f25554a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Transition f25555b;

    private static class ConcreteViewTransitionAnimationFactory implements ViewTransition.ViewTransitionAnimationFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Animation f25556a;

        @Override // com.bumptech.glide.request.transition.ViewTransition.ViewTransitionAnimationFactory
        public Animation a(Context r3) {
            return this.f25556a;
        }
    }

    private static class ResourceViewTransitionAnimationFactory implements ViewTransition.ViewTransitionAnimationFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f25557a;

        ResourceViewTransitionAnimationFactory(int r3) {
            this.f25557a = r3;
        }

        @Override // com.bumptech.glide.request.transition.ViewTransition.ViewTransitionAnimationFactory
        public Animation a(Context r3) {
            return AnimationUtils.loadAnimation(r3, this.f25557a);
        }
    }

    public ViewAnimationFactory(int r3) {
        this(new ResourceViewTransitionAnimationFactory(r3));
    }

    @Override // com.bumptech.glide.request.transition.TransitionFactory
    public Transition a(DataSource r3, boolean r4) {
        if (r3 == DataSource.f24539e) goto L12;
        if (r4 == false) goto L12;
        if (this.f25555b != null) goto L10;
        this.f25555b = new ViewTransition(this.f25554a);
    L10:
        return this.f25555b;
    L12:
        return NoTransition.b();
    }

    ViewAnimationFactory(ViewTransition.ViewTransitionAnimationFactory r3) {
        this.f25554a = r3;
    }
}
