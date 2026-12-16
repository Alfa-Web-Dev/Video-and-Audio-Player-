package com.bumptech.glide.request.target;

import android.graphics.drawable.Drawable;
import com.bumptech.glide.request.Request;
import com.bumptech.glide.util.Util;

/* JADX INFO: loaded from: classes2.dex */
public abstract class CustomTarget<T> implements Target<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f25492a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f25493b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Request f25494c;

    public CustomTarget() {
        this(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    @Override // com.bumptech.glide.request.target.Target
    public final Request b() {
        return this.f25494c;
    }

    @Override // com.bumptech.glide.request.target.Target
    public final void c(SizeReadyCallback r3) {
    }

    @Override // com.bumptech.glide.request.target.Target
    public void g(Drawable r3) {
    }

    @Override // com.bumptech.glide.request.target.Target
    public final void h(Request r3) {
        this.f25494c = r3;
    }

    @Override // com.bumptech.glide.request.target.Target
    public void i(Drawable r3) {
    }

    @Override // com.bumptech.glide.request.target.Target
    public final void j(SizeReadyCallback r3) {
        r3.d(this.f25492a, this.f25493b);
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

    public CustomTarget(int r4, int r5) {
        if (Util.v(r4, r5) == false) goto L7;
        this.f25492a = r4;
        this.f25493b = r5;
        return;
    L7:
        throw new IllegalArgumentException("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: " + r4 + " and height: " + r5);
    }
}
