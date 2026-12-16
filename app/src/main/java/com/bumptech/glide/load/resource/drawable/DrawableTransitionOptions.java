package com.bumptech.glide.load.resource.drawable;

import android.graphics.drawable.Drawable;
import com.bumptech.glide.TransitionOptions;
import com.bumptech.glide.request.transition.DrawableCrossFadeFactory;

/* JADX INFO: loaded from: classes2.dex */
public final class DrawableTransitionOptions extends TransitionOptions<DrawableTransitionOptions, Drawable> {
    public DrawableTransitionOptions() {
    }

    public static DrawableTransitionOptions m() {
        return new DrawableTransitionOptions().i();
    }

    public static DrawableTransitionOptions n(DrawableCrossFadeFactory r3) {
        return new DrawableTransitionOptions().l(r3);
    }

    @Override // com.bumptech.glide.TransitionOptions
    public boolean equals(Object r3) {
        if ((r3 instanceof DrawableTransitionOptions) == true) goto L5;
        return false;
    L5:
        if (super.equals(r3) == false) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // com.bumptech.glide.TransitionOptions
    public int hashCode() {
        return super.hashCode();
    }

    public DrawableTransitionOptions i() {
        return j(new DrawableCrossFadeFactory.Builder());
    }

    public DrawableTransitionOptions j(DrawableCrossFadeFactory.Builder r3) {
        return l(r3.a());
    }

    public DrawableTransitionOptions l(DrawableCrossFadeFactory r3) {
        return (DrawableTransitionOptions) g(r3);
    }
}
