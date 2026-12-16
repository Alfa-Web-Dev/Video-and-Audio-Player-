package com.vungle.ads.internal;

import android.view.View;
import android.view.ViewTreeObserver;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View.OnAttachStateChangeListener f80394a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f80395b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public z0 f80396c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ViewTreeObserver f80397d;

    public a1(y0 r3) {
        Intrinsics.h(r3, "attachListener");
        this.f80394a = r3;
    }

    public final View.OnAttachStateChangeListener a() {
        return this.f80394a;
    }

    public final z0 b() {
        return this.f80396c;
    }

    public final int c() {
        return this.f80395b;
    }

    public final ViewTreeObserver d() {
        return this.f80397d;
    }

    public final void e() {
        this.f80395b = 1;
    }

    public final void a(z0 r3) {
        this.f80396c = r3;
    }

    public final void a(ViewTreeObserver r3) {
        this.f80397d = r3;
    }
}
