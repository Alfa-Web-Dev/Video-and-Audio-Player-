package com.inmobi.media;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class Bo implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f46349a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f46350b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ViewTreeObserver.OnWindowFocusChangeListener f46351c;

    public Bo(ViewGroup r3, ViewGroup r4, ViewTreeObserver.OnWindowFocusChangeListener r5) {
        this.f46349a = r3;
        this.f46350b = r4;
        this.f46351c = r5;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View r3) {
        Intrinsics.h(r3, "view");
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View r3) {
        Intrinsics.h(r3, "view");
        this.f46349a.removeOnAttachStateChangeListener(this);
        this.f46350b.getViewTreeObserver().removeOnWindowFocusChangeListener(this.f46351c);
    }
}
