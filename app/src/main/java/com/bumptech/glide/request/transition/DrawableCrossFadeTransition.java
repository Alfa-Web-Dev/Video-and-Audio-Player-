package com.bumptech.glide.request.transition;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;

/* JADX INFO: loaded from: classes2.dex */
public class DrawableCrossFadeTransition implements Transition<Drawable> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f25550a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f25551b;

    public DrawableCrossFadeTransition(int r3, boolean r4) {
        this.f25550a = r3;
        this.f25551b = r4;
    }

    @Override // com.bumptech.glide.request.transition.Transition
    public /* bridge */ /* synthetic */ boolean a(Object r3, Transition.ViewAdapter r4) {
        return b((Drawable) r3, r4);
    }

    public boolean b(Drawable r3, Transition.ViewAdapter r4) {
        Drawable r5 = r4.a();
        if (r5 != null) goto L5;
        r5 = new ColorDrawable(0);
    L5:
        TransitionDrawable r6 = new TransitionDrawable(new Drawable[]{r5, r3});
        r6.setCrossFadeEnabled(this.f25551b);
        r6.startTransition(this.f25550a);
        r4.f(r6);
        return true;
    }
}
