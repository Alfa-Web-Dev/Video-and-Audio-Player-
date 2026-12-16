package com.vungle.ads.internal;

import android.view.View;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class y0 implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f81508a;

    public y0(c1 r3) {
        Intrinsics.h(r3, "tracker");
        this.f81508a = new WeakReference(r3);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View r3) {
        Intrinsics.h(r3, "v");
        c1 r4 = (c1) this.f81508a.get();
        if (r4 == null) goto L6;
        c1.a(r4, r3);
        return;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View r3) {
        Intrinsics.h(r3, "v");
        c1 r4 = (c1) this.f81508a.get();
        if (r4 == null) goto L6;
        c1.b(r4, r3);
        return;
    }
}
