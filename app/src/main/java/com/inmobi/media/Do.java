package com.inmobi.media;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class Do implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f46460a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f46461b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ViewTreeObserver.OnWindowVisibilityChangeListener f46462c;

    public Do(ViewGroup r3, ViewGroup r4, ViewTreeObserver.OnWindowVisibilityChangeListener r5) {
        this.f46460a = r3;
        this.f46461b = r4;
        this.f46462c = r5;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View r3) {
        Intrinsics.h(r3, "view");
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View r3) {
        Intrinsics.h(r3, "view");
        this.f46460a.removeOnAttachStateChangeListener(this);
        i0.v.a(this.f46461b.getViewTreeObserver(), this.f46462c);
    }
}
