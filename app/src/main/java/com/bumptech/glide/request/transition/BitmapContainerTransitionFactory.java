package com.bumptech.glide.request.transition;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import com.bumptech.glide.load.DataSource;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BitmapContainerTransitionFactory<R> implements TransitionFactory<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TransitionFactory f25542a;

    private final class BitmapGlideAnimation implements Transition<R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Transition f25543a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ BitmapContainerTransitionFactory f25544b;

        BitmapGlideAnimation(BitmapContainerTransitionFactory r3, Transition r4) {
            this.f25544b = r3;
            this.f25543a = r4;
        }

        @Override // com.bumptech.glide.request.transition.Transition
        public boolean a(Object r4, Transition.ViewAdapter r5) {
            BitmapDrawable r3 = new BitmapDrawable(r5.getView().getResources(), this.f25544b.b(r4));
            return this.f25543a.a(r3, r5);
        }
    }

    @Override // com.bumptech.glide.request.transition.TransitionFactory
    public Transition a(DataSource r3, boolean r4) {
        return new BitmapGlideAnimation(this, this.f25542a.a(r3, r4));
    }

    protected abstract Bitmap b(Object r3);
}
