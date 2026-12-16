package com.bumptech.glide.request.target;

import android.graphics.drawable.Drawable;
import com.bumptech.glide.request.Request;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public abstract class BaseTarget<Z> implements Target<Z> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Request f25491a;

    public BaseTarget() {
    }

    @Override // com.bumptech.glide.request.target.Target
    public Request b() {
        return this.f25491a;
    }

    @Override // com.bumptech.glide.request.target.Target
    public void d(Drawable r3) {
    }

    @Override // com.bumptech.glide.request.target.Target
    public void g(Drawable r3) {
    }

    @Override // com.bumptech.glide.request.target.Target
    public void h(Request r3) {
        this.f25491a = r3;
    }

    @Override // com.bumptech.glide.request.target.Target
    public void i(Drawable r3) {
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    public void onDestroy() {
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    public void onStart() {
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    public void onStop() {
    }
}
