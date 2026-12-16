package com.bumptech.glide.request.transition;

import android.graphics.drawable.Drawable;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public interface Transition<R> {

    public interface ViewAdapter {
        Drawable a();

        void f(Drawable r3);

        View getView();
    }

    boolean a(Object r3, ViewAdapter r4);
}
