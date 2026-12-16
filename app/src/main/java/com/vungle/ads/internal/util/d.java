package com.vungle.ads.internal.util;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class d implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final d f81451f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f81452a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile int f81453b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile boolean f81454c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile c f81455d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final CopyOnWriteArraySet f81456e;

    static {
        f81451f = new d();
    }

    public d() {
        this.f81452a = new AtomicBoolean(false);
        this.f81456e = new CopyOnWriteArraySet();
    }

    public static final /* synthetic */ void a(d r3, c r4) {
        r3.f81455d = r4;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity r3, Bundle r4) {
        Intrinsics.h(r3, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity r3) {
        Intrinsics.h(r3, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity r3) {
        Intrinsics.h(r3, "activity");
        Iterator r4 = this.f81456e.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        ((b) r4.next()).a(r3);
        goto L4
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity r3) {
        Intrinsics.h(r3, "activity");
        Iterator r4 = this.f81456e.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        ((b) r4.next()).b(r3);
        goto L4
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity r3, Bundle r4) {
        Intrinsics.h(r3, "activity");
        Intrinsics.h(r4, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity r4) {
        Intrinsics.h(r4, "activity");
        this.f81453b++;
        if (this.f81454c == false) goto L5;
        return;
    L5:
        if (this.f81453b != 1) goto L18;
        this.f81454c = true;
        c r5 = this.f81455d;
        if (r5 == null) goto L12;
        Context r3 = (Context) r5.b().get();
        if (r3 == null) goto L11;
        Intrinsics.g(r3, "it");
        a.a(r3, r5.c(), r5.d(), r5.a());
    L11:
        this.f81455d = null;
    L12:
        Iterator r6 = this.f81456e.iterator();
    L14:
        if (r6.hasNext() == false) goto L19;
        ((b) r6.next()).b();
        goto L14
    L19:
        return;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity r3) {
        Intrinsics.h(r3, "activity");
        this.f81453b--;
        if (this.f81454c == true) goto L5;
        return;
    L5:
        if (this.f81453b != 0) goto L12;
        this.f81454c = false;
        Iterator r4 = this.f81456e.iterator();
    L8:
        if (r4.hasNext() == false) goto L13;
        ((b) r4.next()).a();
        goto L8
    L13:
        return;
    }

    public static final boolean a(d r3, Context r4, Intent r5, Intent r6, com.vungle.ads.internal.ui.m r7) {
        r3.getClass();
        if (r5 == null) goto L9;
        r4.startActivity(r5);     // Catch: Exception -> L7
        if (r7 == null) goto L23;
        r7.a(true);     // Catch: Exception -> L7
    L23:
    L21:
        return true;
    L9:
        if (r6 == null) goto L28;
        r4.startActivity(r6);     // Catch: Exception -> L7
        goto L23
    L28:
        return false;
    L7:
        e = move-exception;
        boolean r8 = v.f81488a;
        StringBuilder r9 = com.iab.omid.library.vungle.internal.l.a("Failed to start activity: ");
        r9.append(e.getClass().getSimpleName());
        u.b("ActivityManager", r9.toString());
        if (r5 == null) goto L16;
        if (r7 == null) goto L16;
        r7.a(false);     // Catch: Exception -> L22
    L31:
        return false;
    L16:
        if (r5 == null) goto L29;
        if (r6 == null) goto L30;
        r4.startActivity(r6);     // Catch: Exception -> L22
    L30:
        return false;
    L29:
        return false;
    }

    public static final void a(d r3, Context r4) {
        if (r3.f81452a.getAndSet(true) == true) goto L16;
        Result.Companion r5 = Result.f86128b;     // Catch: Throwable -> L7
        Context r6 = r4.getApplicationContext();     // Catch: Throwable -> L7
        Intrinsics.f(r6, "null cannot be cast to non-null type android.app.Application");     // Catch: Throwable -> L7
        ((Application) r6).registerActivityLifecycleCallbacks(r3);     // Catch: Throwable -> L7
        Object r7 = Result.b(Unit.f86163a);     // Catch: Throwable -> L7
    L9:
        Throwable r8 = Result.f(r7);
        if (r8 == null) goto L15;
        boolean r9 = v.f81488a;
        u.a("ActivityManager", "Error initializing ActivityManager", r8);
        r3.f81452a.set(false);
        return;
    L15:
        return;
    L7:
        th = move-exception;
        Result.Companion r10 = Result.f86128b;
        r7 = Result.b(ResultKt.a(th));
        goto L9
    }

    public static final boolean a(d r3) {
        if (r3.f81452a.get() == true) goto L5;
        return true;
    L5:
        if (r3.f81454c == true) goto L11;
        return false;
    L11:
        return true;
    }

    public static final void a(d r3, b r4) {
        r3.f81456e.add(r4);
    }

    public final void a(b r3) {
        Intrinsics.h(r3, "callback");
        this.f81456e.remove(r3);
    }
}
