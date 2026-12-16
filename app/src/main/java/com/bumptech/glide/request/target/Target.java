package com.bumptech.glide.request.target;

import android.graphics.drawable.Drawable;
import com.bumptech.glide.manager.LifecycleListener;
import com.bumptech.glide.request.Request;
import com.bumptech.glide.request.transition.Transition;

/* JADX INFO: loaded from: classes2.dex */
public interface Target<R> extends LifecycleListener {
    Request b();

    void c(SizeReadyCallback r3);

    void d(Drawable r3);

    void e(Object r3, Transition r4);

    void g(Drawable r3);

    void h(Request r3);

    void i(Drawable r3);

    void j(SizeReadyCallback r3);
}
