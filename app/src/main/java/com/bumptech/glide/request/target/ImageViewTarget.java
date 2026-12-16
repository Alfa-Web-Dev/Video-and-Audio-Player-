package com.bumptech.glide.request.target;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.bumptech.glide.request.transition.Transition;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ImageViewTarget<Z> extends ViewTarget<ImageView, Z> implements Transition.ViewAdapter {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Animatable f25517i;

    public ImageViewTarget(ImageView r3) {
        super(r3);
    }

    private void q(Object r3) {
        if ((r3 instanceof Animatable) == false) goto L6;
        Animatable r4 = (Animatable) r3;
        this.f25517i = r4;
        r4.start();
        return;
    L6:
        this.f25517i = null;
    }

    private void s(Object r3) {
        r(r3);
        q(r3);
    }

    @Override // com.bumptech.glide.request.transition.Transition.ViewAdapter
    public Drawable a() {
        return ((ImageView) this.f25530b).getDrawable();
    }

    @Override // com.bumptech.glide.request.target.ViewTarget, com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
    public void d(Drawable r3) {
        super.d(r3);
        Animatable r4 = this.f25517i;
        if (r4 == null) goto L5;
        r4.stop();
    L5:
        s(null);
        f(r3);
    }

    @Override // com.bumptech.glide.request.target.Target
    public void e(Object r3, Transition r4) {
        if (r4 != null) goto L4;
    L8:
        s(r3);
        return;
    L4:
        if (r4.a(r3, this) == false) goto L8;
        q(r3);
    }

    @Override // com.bumptech.glide.request.transition.Transition.ViewAdapter
    public void f(Drawable r3) {
        ((ImageView) this.f25530b).setImageDrawable(r3);
    }

    @Override // com.bumptech.glide.request.target.ViewTarget, com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
    public void g(Drawable r3) {
        super.g(r3);
        s(null);
        f(r3);
    }

    @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
    public void i(Drawable r3) {
        super.i(r3);
        s(null);
        f(r3);
    }

    @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.manager.LifecycleListener
    public void onStart() {
        Animatable r3 = this.f25517i;
        if (r3 == null) goto L6;
        r3.start();
        return;
    }

    @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.manager.LifecycleListener
    public void onStop() {
        Animatable r3 = this.f25517i;
        if (r3 == null) goto L6;
        r3.stop();
        return;
    }

    protected abstract void r(Object r3);
}
